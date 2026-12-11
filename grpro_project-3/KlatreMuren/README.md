# KlatreMuren
Dette er her hvor KlatreTøserne kaltre over alle de mure den står dem i vejen. 

## Kravliste

> **Status:** `Virker` | `Delvist` | `Mangler`

| Status | Antal | Andel |
|:---:|---:|---:|
| **Virker** | **30** | **69.8 %** |
| **Delvist** | **1** | **2.3 %** |
| **Mangler** | **12** | **27.9 %** |

```text
Progress: [####################--------------------] 70 % virker, 2 % delvist
```

### Tema 1

| Krav | Status | Beskrivelse |
|---|:---:|---|
| **K1-1a** | **Virker** | Græs placeres fra input eller tilfældigt. |
| **K1-1b** | **Virker** | Græs spredes tilfældigt på nærliggende ledige felter. |
| **K1-1c** | **Virker** | Dyr kan stå på felter med græs som ikke-blokerende objekt. |
| **K1-2a** | **Virker** | Kaniner placeres fra input. |
| **K1-2b** | **Virker** | Kaniner kan bevæge sig og hvile i deres hul. |
| **K1-2c** | **Virker** | Kaniner spiser græs og mister energi, når de ikke får mad. |
| **K1-2d** | **Virker** | Kaniner kan blive ældre og har alderstyret reproduktion. |
| **K1-2e** | **Virker** | Kaniner kan reproducere på en ledig nærliggende flise. |
| **K1-2f** | **Virker** | Kaniner søger mod deres hul om aftenen og dukker ud om dagen. |
| **K1-3a** | **Virker** | Kaninhuler placeres fra input eller oprettes af kaniner. |
| **K1-3b** | **Virker** | Kaniner kan finde og genkende huler i nærheden. |

### Tema 2

| Krav | Status | Beskrivelse |
|---|:---:|---|
| **K2-1a** | **Virker**  | Ulve placeres fra input. |
| **K2-1b** | **Virker**  | Ulve kan jage og fange byttedyr. |
| **K2-1c** | **Virker**  | Ulve har energi, vægt og alder, og får mindre energi over tid. |
| **K2-2a** | **Virker**  | Ulve kan tilføjes og organiseres i en ulveflok. |
| **K2-2b** | **Virker**  | Ulve kan følge alfa-ulven i en flok. |
| **K2-2c** | **Virker**  | Ulveflokken kan oprette og bruge en fælles hule. |
| **K2-2d** | **Virker**  | Alfa-ulven kan få unger, når hulen er i brug. |
| **K2-2e** | **Delvist** | Ulvene følger alfaen, men har ikke et samlet jagt- eller bevægelsesmønster for hele flokken i dagadfærden. |
| **K2-2f** | **Virker**  | Ulve i samme flok jages ikke af hinanden. |
| **K2-3a** | **Virker**  | Bjørne placeres fra input og har territorium. |
| **K2-3b** | **Virker**  | Bjørne kan spise modne bær og angribe byttedyr. |
| **K2-3c** | **Virker**  | Bjørne kan reproducere på ledige nærliggende felter. |
| **K2-4a** | **Virker**  | Døde dyr efterlades som kadaver med dyrets vægt. |
| **K2-4b** | **Virker**  | Kadavere taber bid og forsvinder, når de er for nedbrudte. |
| **K2-4c** | **Mangler** | Rovdyr har ikke en færdig logik til at spise kadaver som føde. |
| **K2-5a** | **Virker**  | Kadavere kan blive infekterede og nedbrydes hurtigere. |
| **K2-5b** | **Virker**  | En infekteret kadaver kan danne svampe, når den forsvinder. |
| **K2-6a** | **Virker**  | Svampe kan sprede infektion til nærliggende kadavere. |
| **K2-6b** | **Mangler** | Svampe kan ikke danne nye svampe eller sprede sig som organismer. |
| **K2-6c** | **Mangler** | Svampe smitter ikke dyr gennem aktive sporer. |

### Tema 3

| Krav | Status | Beskrivelse |
|---|:---:|---|
| **K3-1a** | **Virker** | FileReader kan læse størrelse og placere aktører fra import-filer. |
| **K3-1b** | **Virker** | Dyrene får alder og energi ved oprettelse fra FileReader. |
| **K3-1c** | **Virker** | Input understøtter faste antal og intervalbaseret antal. |
| **K3-2a** | **Mangler** | Der er ikke dokumenteret eller fuldt implementeret interval for bjørnepositioner. |
| **K3-2b** | **Mangler** | Der er ikke dokumenteret eller fuldt implementeret interval for ulveflokke. |
| **K3-2c** | **Mangler** | Afslutningsdatoen for bjørne er ikke implementeret som en selvstændig adfærd. |
| **K3-2d** | **Mangler** | Sværhedsgrad og variantskift er ikke implementeret. |
| **K3-2e** | **Mangler** | Døgncyklus og inputvars kan ikke køres fleksibelt fra alle filer. |
| **K3-3a** | **Mangler** | En samlet validering af alle importformatet findes ikke. |
| **K3-3b** | **Mangler** | Fejl i input blev ikke håndteret ensartet og logges ikke. |
| **K3-4a** | **Mangler** | Der findes ikke en samlet test af hele FileReader-forløbet. |
| **K3-4b** | **Mangler** | Der findes ikke automatiserede JUnit-test for alle obligatoriske krav. |
