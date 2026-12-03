# SMIL 3.0 clause map

Edition: Synchronized Multimedia Integration Language (SMIL) 3.0, W3C Recommendation, 1 December 2008.

Pinned text: `references/REC-SMIL3-20081201.html`, the single-file packaging of that Recommendation. The status of the Recommendation calls that packaging non-normative. The text is the 1 December 2008 Recommendation. The multi-page module set is not pinned, because it would repeat the same sections.

Errata: `references/REC-smil30-errata.html`. The errata document amends the recommendation. It is `markup:Erratum`, not a second publication kind.

Namespace: `https://hiltonroscoe.com/ns/gufo/smil#`. No `w3id.org` IRI is minted.

This claim encodes the language model: document, element, profile, identity, timing, media, animation, layout, linking, content control, transitions, state, playback speed, smilText, and metadata. It records grammars, the active-duration algorithm, the animation effect function, the CSS cascade, DOM IDL, DTD expansion, the transition taxonomy, and expression evaluation. Attribute tables, profile integration tables, and the DTD listings are not leaves.

## Reference rows

These rows were fixed before the domain axioms. gUFO and markup are the spine imports and are not rows.

| Cited | Verdict | Import |
| --- | --- | --- |
| XML 1.0, 16 August 2006 | T2. Modeled document is XML 1.0 (Fifth Edition, 26 November 2008). A document type is not required. | No. `markup:alignsWith` only. |
| XML 1.1, 16 August 2006 | Related, different identity. The modeled character rules, including NEL, are false of a document that also conforms as XML 1.0. | No. `markup:alignsWith` only. |
| Namespaces in XML 1.1, 4 February 2004 | T2. Modeled document is the Second Edition, 16 August 2006. | No. |
| XML Base, 27 June 2001 | T2. Modeled document is the Second Edition, 28 January 2009. | No. Alignment of the base-URI quality, not a subclass. |
| xml:id Version 1.0, 9 September 2005 | T5. Same construct. | `https://hiltonroscoe.com/ns/gufo/xmlid#processing`. |
| RFC 3987, January 2005 | T5. Same construct. | `https://hiltonroscoe.com/ns/gufo/iri#` from the media module. |
| URI syntax, August 1998 | T2. Modeled document is RFC 3986, STD 66, January 2005. | No direct import. The IRI ontology imports the URI spine. |
| CSS2, 12 May 1998 | T4. `gufo-css-core` is wave 10 and models a later edition. | No. |
| HTML 4.01, 24 December 1999 | T4. `gufo-html` is wave 10. | No. |
| XSL 1.1, 5 December 2006 | T4. No ontology. | No. |
| SMIL 1.0, SMIL 2.0 Second Edition, SMIL 2.1 | T4. Earlier editions. Module entries of SMIL 2.1 are one recommendation. | No. |
| RFC 959, RFC 2068, RFC 2326, RFC 2119, Authoritative Metadata | T4. | No. |
| XPath 1.0, XForms 1.0, XSLT, DISelect | Informative section 13.3. XForms is wave 10. | No. |
| XHTML Modularization | Informative section 2.7. Wave 10. | No. |
| XLink, XPointer | Informative section 9.4. A SMIL hyperlink is a relator. | No. |
| DOM | `gufo-dom` is wave 10. | No. |

## Leaves

Encoded leaves name a class or individual in the loaded graph. Recorded leaves name the expressivity limit.

| Clause | Status | Term |
| --- | --- | --- |
| 1.6 | recorded | RFC 2119 keyword meanings stay in markup |
| 2.5.1 | recorded | MIME type registry |
| 2.5.2 | recorded | module-identifier registry |
| 2.6 | recorded | points at the scalability framework |
| 2.7 | recorded | DTD parameter-entity expansion |
| 3.3 | encoded | `smil:SmilElement` |
| 3.5 | encoded | `xmlid:XmlIdAttribute` |
| 4.4 | encoded | `smil:MediaObject` |
| 4.8 | recorded | clipBegin and clipEnd grammars |
| 4.10 | encoded | `smil:BrushElement` |
| 5.4.3 | encoded | `smil:TimeValue` |
| 5.4.4 | encoded | `smil:TimeContainer` |
| 5.4.5 | encoded | `smil:Presentation` |
| 5.4.5-active | recorded | active-duration algorithm |
| 5.6 | recorded | timing IDL |
| 6.3 | encoded | `smil:SwitchElement` |
| 7.4 | encoded | `smil:RegionElement` |
| 8.3 | encoded | `smil:SmilTextElement` |
| 8.5 | recorded | text motion |
| 9.4 | encoded | `smil:BaseUri` |
| 9.4-xlink | recorded | XLink is not this relator |
| 9.7 | encoded | `smil:Hyperlink` |
| 10.3 | encoded | `smil:MetaElement` |
| 11.4 | encoded | `smil:TransitionRun` |
| 11.10 | recorded | transition taxonomy tables |
| 12.4 | encoded | `smil:AnimationRun` |
| 12.4-function | recorded | effect function F(t,u) |
| 12.7 | encoded | `smil:AnimationElement` |
| 13.3 | recorded | informative borrowings |
| 13.5 | encoded | `smil:ExprAttribute` |
| 13.5-eval | recorded | runtime evaluation |
| 13.6 | encoded | `smil:UserState` |
| 14.3 | encoded | `smil:PlaybackSpeed` |
| 15.3 | recorded | SMIL DOM IDL |
| 16.4 | encoded | `smil:DocumentConformance` |
| 16.4-css | recorded | CSS2 cascade |
| 17.4 | encoded | `smil:LanguageProfile` |
| 18.4 | encoded | `smil:UnifiedMobileProfile` |
| 19.4 | encoded | `smil:DaisyProfile` |
| 20.4 | encoded | `smil:TinyProfile` |
| 21.4 | encoded | `smil:SmilTextProfile` |
| A | recorded | DTD appendix |
| errata | encoded | `smil:smil30Errata` |
