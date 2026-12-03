package com.hiltonroscoe.gufo.smil3;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The spine declares no domain class. Domain classes live in the clause modules.
 * XML 1.0 and XML 1.1 are alignments. xml:id and IRI are the same-construct imports.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/smil#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String IRI = "https://hiltonroscoe.com/ns/gufo/iri#";
    private static final String URI = "https://hiltonroscoe.com/ns/gufo/uri#";
    private static final String XMLID = "https://hiltonroscoe.com/ns/gufo/xmlid#";
    private static final String XMLID_PROCESSING = "https://hiltonroscoe.com/ns/gufo/xmlid#processing";
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final List<String> FORBIDDEN_IMPORTS = List.of(
            "https://hiltonroscoe.com/ns/gufo/xml#",
            "https://hiltonroscoe.com/ns/gufo/xml11#",
            "https://hiltonroscoe.com/ns/gufo/xmlns#",
            "https://hiltonroscoe.com/ns/gufo/xmlns11#",
            "https://hiltonroscoe.com/ns/gufo/xmlbase#",
            "https://hiltonroscoe.com/ns/gufo/uri#",
            "https://hiltonroscoe.com/ns/gufo/xsddt#",
            "https://hiltonroscoe.com/ns/gufo/xdm#",
            "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
            "https://hiltonroscoe.com/ns/gufo/serialization#",
            "https://hiltonroscoe.com/ns/gufo/grove#");

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", ontologyFiles()));
        assertEquals(0, domainClassCount(spine));
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));
        assertSpineImportsOnlyGufoAndMarkup();
        assertNoForbiddenImport();

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var cqs = new ArrayList<CqSpec>();
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/foundational-cq.ttl")));
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/core-cq.ttl")));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, ontologyFiles(), support(), List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static List<Path> ontologyFiles() {
        return List.of(
                ROOT.resolve("ontology/load.ttl"),
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/language.ttl"),
                ROOT.resolve("ontology/structure.ttl"),
                ROOT.resolve("ontology/timing.ttl"),
                ROOT.resolve("ontology/media.ttl"),
                ROOT.resolve("ontology/animation.ttl"),
                ROOT.resolve("ontology/layout.ttl"),
                ROOT.resolve("ontology/linking.ttl"),
                ROOT.resolve("ontology/modules.ttl"),
                ROOT.resolve("ontology/alignment.ttl"),
                ROOT.resolve("ontology/references.ttl"));
    }

    private static List<SupportOntology> support() {
        return List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, sibling("gufo-markup", "ontology/foundational.ttl")),
                new SupportOntology(CITATION, sibling("gufo-citation", "ontology/gufo-citation.ttl")),
                new SupportOntology(IRI, sibling("gufo-rfc3987-iri", "ontology/foundational.ttl")),
                new SupportOntology(URI, sibling("gufo-rfc3986-uri", "ontology/foundational.ttl")),
                new SupportOntology(XMLID, sibling("gufo-xmlid", "ontology/foundational.ttl")),
                new SupportOntology(XMLID_PROCESSING, sibling("gufo-xmlid", "ontology/processing.ttl")),
                new SupportOntology(NS, ROOT.resolve("ontology/foundational.ttl")));
    }

    private static Path sibling(String repo, String relative) {
        String configured = System.getenv("GUFO_SIBLINGS");
        Path base = configured == null || configured.isBlank()
                ? ROOT.resolve("..")
                : Path.of(configured);
        Path file = base.resolve(repo).resolve(relative).normalize();
        assertTrue(Files.isRegularFile(file), "sibling ontology is required and was not found: " + file);
        return file;
    }

    private static void assertSpineImportsOnlyGufoAndMarkup() throws Exception {
        Model model = ModelFactory.createDefaultModel();
        model.read(ROOT.resolve("ontology/foundational.ttl").toUri().toString(), "TTL");
        var imports = new ArrayList<String>();
        var it = model.listObjectsOfProperty(OWL.imports);
        while (it.hasNext()) {
            imports.add(it.next().asResource().getURI());
        }
        imports.sort(String::compareTo);
        assertEquals(List.of(
                "http://purl.org/nemo/gufo#",
                "https://hiltonroscoe.com/ns/gufo/markup#"), imports);
    }

    private static void assertNoForbiddenImport() throws Exception {
        try (var walk = Files.walk(ROOT.resolve("ontology"))) {
            var files = walk.filter(path -> path.toString().endsWith(".ttl")).toList();
            for (Path file : files) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                for (String forbidden : FORBIDDEN_IMPORTS) {
                    assertFalse(text.contains("owl:imports <" + forbidden + ">"),
                            file.getFileName() + " imports " + forbidden);
                    assertFalse(text.contains("rdfs:subClassOf <" + forbidden),
                            file.getFileName() + " subclasses " + forbidden);
                }
            }
        }
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var extracted = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : extracted.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : extracted.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(extracted));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, ProvisionExtractor.Conformance.RFC_2119);
        }
        return ProvisionExtractor.extractHtml(text, ProvisionExtractor.Conformance.RFC_2119);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
