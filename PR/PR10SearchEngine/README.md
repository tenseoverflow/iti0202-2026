# PR10 - Search Engine

Kaust Git-is: `PR/PR10SearchEngine`             
Pakk: `ee.taltech.iti0202.searchengine`

## Kasulikud materjalid

- [Sissejuhatus testimisse](https://javadoc.pages.taltech.ee/v2/materials/testing/introduction)
- [Üksuste testimine](https://javadoc.pages.taltech.ee/v2/materials/testing/unit-testing)
- [Testimisraamistikud](https://javadoc.pages.taltech.ee/v2/materials/testing/frameworks)
- [Testimise head tavad](https://javadoc.pages.taltech.ee/v2/materials/testing/good-practices)
- [Test Driven Development](https://javadoc.pages.taltech.ee/v2/materials/testing/tdd)
- [Väliste teekide lisamine](https://javadoc.pages.taltech.ee/v2/materials/setup/intellij/external-libraries)
- [Üksustestimine IntelliJ'ga (JUnit 5)](https://javadoc.pages.taltech.ee/v2/materials/setup/intellij/junit)

## Ülesanne

**NB!** Automaattester võib selle ülesande puhul tagastada hulgaliselt kompileerimisvigu, nagu näiteks: `unknown enum constant org.apiguardian.api.API.Status.STABLE`.      
Te ei pea selle üle muretsema, tester testib ikka teie koodi nii nagu peaks ehk võite neid ignoreerida.

---

Selle nädala harjutusülesandeks on koostada lihtne otsingumootor.
Ülesande mõte on demonstreerida automaattestimise põhimõtteid ning _test driven development_'i.

**ISearchEngine.java** - Liides, mis defineerib vajaminevad meetodid.
- `List<String> search(List<String> items, String query)` - Meetod saab sisendiks nimekirja linnadest ning otsingupäringu

**SearchEngineImpl.java** - Liidese `ISearchEngine` implementatsioon.       
Teie ülesandeks on realiseerida `search` meetod vastavalt järgnevatele tingimustele koos automaattestidega. Ülesannet tuleks käsitleda etapiliselt ehk järgides **TDD** (_Test Driven Development_) printsiipe ning testimise häid tavasid. See tähendab, et realiseerige üks tingimus ning kirjutage vastavad testid. Kui see tehtud, alles siis liikuge järgmise tingimuse peale.

**NB!** Eelnev funktsionaalsus ei tohi katki minna kogu protsessi käigus, selleks teste ka kirjutatakse.

Samuti pidage meeles, et antud nädalal automaattester kontrollib nii teie koodi (minimaalselt) kui ka teste.
Testid peaksid minema faili nimega `SearchEngineTest.java` ning automaattester kontrollib neid teste nii õigete kui ka valede lahendustega. Teie eesmärk on koostada testid, mis tagavad tarkvara toimimise, kuid mis ei kukuta ka toimivat koodi läbi (ehk ei ole liiga range).

Järgnev on `SearchEngineTest.java` mall, kus sees on meie automaattesteri jaoks vajalikud väljad ning üks näidis test.      
Koheselt kood ei kompileeru, kuna vajalikud importid on puudu. Siin kohal saate ise valida, kas eelistate kasutada **JUnit5** või **TestNG** raamistiku.
Samuti tuleb muuta `setup` meetodit, lisades sellele kas `@BeforeMethod` või `@BeforeEach` annotatsioon, sõltuvalt millist testimisraamistiku otsustate kasutada.

### Tingimused

**Täpne vastavus** (_exact match_) - Kõige algelisem otsing. Tulemused peavad üks-ühele vastama otsingupäringule.       
Näited:
```
Items: ["Tallinn", "Riga", "Vilnius"]
Query: "Tallinn"
Result: ["Tallinn"] // Tallinn is the only 1:1 match
```

**Tõusutundetu vastavus** (_case-insensitive matching_) - Eelmise otsingu edasiareng. Tulemused peavad üks-ühele vastama otsingupäringule, kuid võivad olla tõusutundetud.      
Näited:
```
Items: ["Tallinn", "Riga", "Vilnius"]
Query: "taLLinn"
Result: ["Tallinn"] // taLLinn == Tallinn, only 1:1 match
```

**Osaline vastavus** (_partial matching_) - Enam ei pea üks-ühele otsinguid tegema, vaid piisab ka sellest, kui päringule vastab mingi tulemusest mingi osa.        
Tingimused:
- Otsingupäringu pikkus peab olema **minimaalselt** 2 tähemärki. Kui ei ole, siis tagasta tühi list.
- Asjakohasemad vastused peavad olema eespool ehk kui tulemuses on mingi sõne üks-ühele vastavusega, siis peab see olema sorteeritud ette poole.

Näited:
```
Items: ["Tallinn", "Narva", "Pärnu Linn"]
Query: "linn"
Result: ["Pärnu Linn", "Tallinn"]   // Both results include "linn" inside of them. Pärnu Linn is first because "Linn" is a 1:1 match
```

**Mitme tunnuse vastavus** (_multi keyword matching_) - Iga sõne otsingupäringus vaadatakse läbi ning tagastatakse vastavad tulemused.
Tingimused:
- Kui individuaalse sõne pikkus on vähem või võrdne kui kaks, siis see jäetakse otsingust välja
- Duplikeeritud tulemused ei tohi ilmuda tulemusse, kuid selle asemel sorteeritakse need ettepoole
- Kui mõni tulemus on üks-ühele vastavusega, siis see peaks ilmtingimata olema ka sorteeritud esimeseks

Näited:
```
Items: ["Tallinn", "Narva", "Pärnu Linn", "Pärnu rand"]
Query: "pärnu linn"
Result: ["Pärnu Linn", "Pärnu rand", "Tallinn"] 

// Pärnu Linn is first because both query words are matches. 
// Pärnu rand is included because it included "pärnu". Is ranked 2nd because "pärnu" is a 1:1 match
// Tallinn is included because it contains "linn", it is last because none of the words in the query match the result 1:1, but is a substring
```

**Välistav otsing** (_exclusion matching_) - Eelmise nõude edasiareng. Päringus olevad tunnused, mis algavad hüüumärgiga (`!`), jäetakse tulemusest välja.
Näited:
```
Items: ["Tallinn", "Narva", "Pärnu Linn", "Pärnu rand"]
Query: "Pärnu !linn"
Result: ["Pärnu rand]   // Pärnu linn and Tallinn are excluded because they contain the word "linn"
```

## Testimisest

### Nimetus

Testmeetodi nimi peaks testi sisu võimalikult hästi kirjeldama.
Nende nimetamiseks palju erinevaid võimalusi, nagu näiteks: `test{methodName}_{stateUnderTest}_{expectedBehavior}` ehk `testSearch_exactMatch_returnsExactResult`.      
Meie ise järgime `test{feauteUnderName}` nimetusviisi, näiteks `testPartialMatchQueryMinimunLengthIsThree`.     
Antud nimetused annab selgelt lugejale teada, mida testitakse, mis tingimustel ning mis oodatav tulemus peaks olema.

### Testimeetodi sisu

Testimeetodi sisu peaks järgima **arrange-act-asset** mustrit:
- **Arrange** - Lood testimiseks vajalikud objektid, seosed ja olukorrad.
- **Act** - Teostad vaatluse all olevat käitumist ehk paned antud olukorras koodi tööle
- **Assert** - Valideerid, et juhtus see, mis pidi juhtuma

See on vajalik, kuna nii on selgemini mõistetav, mida täpselt testitakse. (Test)kood ei pea olema võimalikult lühike, tähtsam omadus on loetavus, eriti testkoodi puhul.    
Arrange-act-assert mustrist on näide toodud testifaili mallis `testExactMatch` näitel.

Samuti oleks soovituslik tekitada koodiredaktoris _shortcut_ antud meetodite genereerimiseks.

