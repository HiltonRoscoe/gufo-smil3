# gUFO-SMIL 3.0

gUFO specification ontology of Synchronized Multimedia Integration Language (SMIL) 3.0, W3C Recommendation, 1 December 2008.

The namespace is `https://hiltonroscoe.com/ns/gufo/smil#`. The spine imports gUFO and the markup middle ontology only. Domain classes live in the clause modules. Citation records live in `ontology/references.ttl` and are not imported by the spine.

`xml:id` is the class from `https://hiltonroscoe.com/ns/gufo/xmlid#processing`. A media locator is `iri:IRI`. XML 1.0 (16 August 2006) and XML 1.1 (16 August 2006) are alignments, not imports and not subclasses. The clause map is `docs/clause-map.md`.

Behavioral sentences are Camille text under `eventb/`. The registry imports the Event-B coverage vocabulary and is not imported by a reasoned module. Rodin saves are produced in CI and are not committed.

```bash
./mvnw test
```
