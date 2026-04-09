# LX - Maven and Gradle

Ülesande kaust: `LX/LXBuildTools`  
Pakk: `ee.taltech.iti0202.buildtools`  

---

## Sissejuhatus

Kaasaegses tarkvaraarenduses ei koosne projektid peaaegu kunagi ainult teie enda koodist. Te sõltute välistest teekidest, peate kompileerima mitmeid faile õiges järjekorras, jooksutama teste automaatselt ning pakendama kõik levitatavaks artefaktiks. Kõike seda käsitsi teha on tülikas ja vigadele avatud.

**Build tools nagu Maven ja Gradle lahendavad selle.** Need haldavad projekti sõltuvusi, määravad korduva build-protsessi ning võimaldavad teil keskenduda koodi kirjutamisele, mitte classpath'idega võitlemisele.

See harjutus viib teid läbi **sama projekti kolm korda** — esmalt ilma build toolita, siis Maveniga ja lõpuks Gradlega. Lõpuks saate aru mitte ainult *kuidas* neid tööriistu kasutada, vaid ka *miks* need olemas on.

---

## Kasulikud lingid

- [Maven in 5 minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [Gradle Getting Started](https://docs.gradle.org/current/userguide/getting_started_eng.html)
- [Gson User Guide](https://github.com/google/gson/blob/main/UserGuide.md)
- [Maven dependency scopes](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)
- [Gradle dependency configurations](https://docs.gradle.org/current/userguide/declaring_dependencies.html)

## Eriti kasulik link (JavaDoc)

- [JavaDoc](https://javadoc.pages.taltech.ee/v2/category/ehitusinstrumendid-build-tools/)

---

## Projekti ülevaade

Te töötate väikese JSON-i parsimise utiliidiga, mis põhineb **Gson** teegil.  
Lähtekood on **kõigis kolmes moodulis identne** — muutub ainult buildi seadistus selle ümber.

### Klass `User`
Lihtne mudeliklass kolme väljaga: nimi, vanus, e-post.

### Klass `JsonParser`
Utiliidiklass kolme meetodiga, mida peate Gsoni abil implementeerima.

### Klass `Main`
Sisenemispunkt — käivitab teie `JsonParser` implementatsiooni ja prindib tulemused standardväljundisse.

### Klass `JsonParserTest`
JUnit 5 testid, mis kontrollivad teie lahendust. Olemas ainult `maven/` ja `gradle/` kaustades.

---

## Täielik projekti struktuur

```
LXBuildTools/
├── LXBuildTools.iml
│
├── manual/                                      - Osa 1: ilma building tool'ita
│   └── src/
│       └── ee/taltech/iti0202/buildtools/
│           ├── User.java
│           ├── JsonParser.java                  - implementeerige siin
│           └── Main.java
│
├── maven/                                       - Osa 2: Maven
│   ├── pom.xml                                  - TODO: täitke see ise
│   └── src/
│       ├── main/java/ee/taltech/iti0202/buildtools/
│       │   ├── User.java
│       │   ├── JsonParser.java                  - implementeerige siin
│       │   └── Main.java
│       └── test/java/ee/taltech/iti0202/buildtools/
│           └── JsonParserTest.java
│
└── gradle/                                      - Osad 3–9: Gradle
    ├── build.gradle                             - TODO: täitke see ise
    └── src/
        ├── main/java/ee/taltech/iti0202/buildtools/
        │   ├── User.java
        │   ├── JsonParser.java                  - implementeerige siin
        │   └── Main.java
        └── test/java/ee/taltech/iti0202/buildtools/
            └── JsonParserTest.java
```

Ehk tehke nii:

![](image.png)

**NB!** Pange tähele — siin ei ole manual tegelikult moodul, vaid tavaline direktoorium, kuid lihtsuseks nimetame seda edaspidi mooduliks  

Pange samuti tähele, et kaustas mall on failid `build.gradle` ja `pom.xml` — kasutage neid!

---

## Osa 1 - Ilma build toolita (manual/)

> **Töötage selle osa jooksul ainult `manual/` moodulis.**

### Ülesanded

- Proovige kompileerida projekt terminalis otse `javac'i` abil. Lugege saadud veateadet.
- Leidke ja laadige alla Gson `2.10.1` jar Maven Centralist. Asetage see kausta `manual/lib/`.
- Kompileerige projekt uuesti, seekord lisades jar-faili classpath'i `-cp` lipuga.
- Käivitage `Main`, lisades jar runtime classpath'i, ja veenduge, et see väljastab tulemuse.
- Implementeerige kolm `TODO` meetodit failis `JsonParser.java` ja kontrollige, et väljund vastab `Main.java` kommentaarides toodud ootustele.

### Refleksioon

1. Mitu käsitsi tehtavat sammu kulus lihtsalt selleks, et kompileerida ja käivitada ühe sõltuvusega projekt? Kuidas see skaleeruks 20 sõltuvuse puhul?
2. `manual/` kaustas puuduvad automaatsed testid — mida oleks vaja, et siin JUniti käivitada ilma build toolita?

---

## Osa 2 - Maven (maven/)

> **Töötage selle osa jooksul ainult `maven/` moodulis.**

Maven haldab sõltuvusi, kompileerimist, testimist ja pakendamist läbi ühe konfiguratsioonifaili: `pom.xml`.

### Ülesanded

- Avage `maven/pom.xml` ja täitke kõik `TODO` kohad:
    - Määrage `groupId`, `artifactId` ja `version`
    - Seadke Java versiooniks `17`
    - Lisage Gson `2.10.1` sõltuvus
    - Konfigureerige `maven-compiler-plugin` Java 17 jaoks
- Kopeerige oma `JsonParser` implementatsioon esimesest osast Maven moodulisse.
- Käivitage järjest `mvn compile`, `mvn test` ja `mvn package`. Vaadake, mis tekib kausta `target/` pärast iga sammu.
- Käivitage `mvn clean` ja jälgige, mis juhtub kaustaga `target/`.
- Leidke allalaetud Gson jar Maveni lokaalsest vahemälust (`~/.m2/repository/`).

### Refleksioon

1. Mis on `<scope>test</scope>` eesmärk JUniti sõltuvusel ja mis läheks katki, kui selle eemaldaksite?
2. Mida garanteerib `mvn clean package`, mida tavaline `mvn package` ei garanteeri?
3. Maven laadis Gsoni automaatselt alla — kust ta selle sai ja kuhu see lokaalselt salvestatakse?

---

## Osa 3 - Gradle (gradle/)

> **Töötage selle osa jooksul ainult `gradle/` moodulis.**

Gradle kasutab programmipõhist DSL-i (Groovy või Kotlin) XML-i asemel ning on vaikimisi build tool Androidi ja paljude kaasaegsete Java projektide jaoks.

### Ülesanded

- Avage `gradle/build.gradle` ja täitke kõik `TODO` kohad:
    - Lisage `java-` ja `application-plugin'ad`
    - Seadke `mainClass`, Java versioon, repository ja sõltuvused
    - Lubage testide jaoks `useJUnitPlatform()`
- Kopeerige oma `JsonParser` implementatsioon Gradle moodulisse.
- Käivitage `./gradlew build`, `./gradlew run` ja `./gradlew test`. Uurige kausta `build/`.
- Käivitage `./gradlew build` kaks korda järjest ilma midagi muutmata. Märgake erinevust teise käivituse väljundis.
- Käivitage `./gradlew tasks` ja leidke kolm ülesannet, mida te pole kasutanud — pange kirja, mida need teevad.

### Refleksioon

1. Käivitage `./gradlew build` kaks korda ilma muudatusteta. Mida tähendab `UP-TO-DATE` ja miks see on suurte projektide puhul oluline?
2. Mida annab `application` plugin, mida tavaline `java` plugin ei anna?
3. Võrrelge `build.gradle` ja `pom.xml` — kumba eelistaksite pikaajaliselt hooldada ja miks?

---

## Osa 4 - Sõltuvuste konflikt

> **Rakendage see osa nii `maven/` kui `gradle/` moodulis.**

### Ülesanded

- Lisage `com.fasterxml.jackson.core:jackson-databind:2.9.0` nii `pom.xml` kui `build.gradle` faili (failides on `TODO Part 4` kommentaar, mis näitab täpset kohta).
- Käivitage `mvn dependency:tree` ja `./gradlew dependencies`. Lugege väljundit — otsige teeke, mis esinevad mitu korda erinevate versioonidega.
- Parandage konflikt, fikseerides Gsoni versiooni `2.10.1`:
    - Maven: lisage `<dependencyManagement>` blokk enne `<dependencies>`
    - Gradle: lisage `resolutionStrategy { force ... }` blokk `configurations.all { }` sisse
- Käivitage uuesti sõltuvuste puu käsud ja veenduge, et kõikjal kasutatakse Gsoni versiooni `2.10.1`.

### Reflection

1. Millist vaikimisi versioonikonflikti lahendamise strateegiat kasutab Maven? Aga Gradle?
2. Millal kasutaksite `<exclusion>` / `exclude` asemel versiooni sundimist?

---

## Osa 5 - Maven vs Gradle: Refleksioon

### Võrdlustabel

Täitke tabel oma kogemuse põhjal 1-4 osast.

| Kriteerium | Manual (javac) | Maven | Gradle |
|---|---|---|---|
| Konfiguratsiooni formaat | Shell käsud | XML (`pom.xml`) | Groovy/Kotlin DSL |
| Sõltuvuste haldus | Käsitsi `.jar` allalaadimine | ? | ? |
| Buildi reprodutseeritavus | ? | ? | ? |
| Incremental build | Puudub | Piiratud | ? |
| Konfiguratsiooni loetavus | N/A | ? | ? |
| Paindlikkus / custom task'id | ? | ? | ? |
| Õppimiskõver | ? | ? | ? |

### Refleksioon

1. Mis on suurim asi, mida build tool teile andis, mida `javac` üksi ei suuda?
2. Startup ehitab uut mikroteenust. Suur ettevõte hooldab 10 aastat vana monoliiti. Millist tööriista soovitaksite kummalegi ja miks?

---

## Osa 6 - Gradle pluginad

> **Töötage `gradle/` moodulis.**

Pluginad on Gradle peamine laiendusmehhanism. Olete juba kasutanud `java` ja `application` pluginaid. Selles osas lisate veel kolm — igaüks lahendab reaalse probleemi, millega te kohtuksite igas tootmiskeskkonna projektis.

### Ülesanded

**Checkstyle**
- Lisage sisseehitatud `checkstyle` plugin ja konfigureerige see kasutama `config/checkstyle/checkstyle.xml` faili koos `toolVersion = '10.12.4'`.
- Käivitage `./gradlew checkstyleMain` ja parandage kõik leitud hoiatused kuni ülesanne läbib puhtalt.
- Avage HTML raport, mis genereeritakse kausta `build/reports/checkstyle/`.

**JaCoCo**
- Lisage sisseehitatud `jacoco` plugin ja konfigureerige `jacocoTestReport`, et see toodaks nii HTML kui XML väljundi, sõltudes `test` ülesandest.
- Käivitage `./gradlew test jacocoTestReport` ja avage HTML raport failist `build/reports/jacoco/test/html/index.html`.
- Leidke kõik katmata read või harud failis `JsonParser.java` ja lisage puuduvad testjuhtumid faili `JsonParserTest.java`, kuni rea katvus jõuab **100%**.

**OWASP Dependency-Check**
- Lisage kogukonna plugin `org.owasp.dependencycheck` versiooniga `9.0.9` Gradle Plugin Portalist.
- Konfigureerige see build'i katkestama juhul, kui mõni CVE skoor on `7.0` või kõrgem, väljundformaadiga `HTML`.
- Käivitage `./gradlew dependencyCheckAnalyze` ja avage genereeritud raport.

- **NB!** Kui OWASP tagastab vea tüüpi NVD API 403, siis kõige lihtsam lahendus on määrata `failOnError = false`

### Refleksioon

1. Mis vahe on Gradle-core pluginal ja community-pluginal — kuidas erineb `plugins { }` deklaratsioon?
2. Milline oli JaCoCo katvus `JsonParser` klassile enne lisatestide kirjutamist? Millised read olid katmata?
3. Millal jooksutaksite päris projektis neid kolme tööriista — igal commitil, öösiti või enne release'i? Põhjendage.

---

## Osa 7 - Build lifecycle & hooks

> **Töötage `gradle/` moodulis.**

Iga Gradle build läbib kolm faasi: **initialization** (loeb `settings.gradle`), **configuration** (hindab kõiki `build.gradle` faile) ja **execution** (käivitab nõutud ülesanded). Kood, mis on kirjutatud otse `build.gradle` faili väljaspool taski tegevust, käivitatakse konfiguratsiooni faasis — iga buildi ajal, sõltumata sellest, milliseid ülesandeid te jooksutate.

### Ülesanded

- Lisage `println "[CONFIG] build.gradle is being configured"` avaldus `build.gradle` faili ülemisele tasemele. Käivitage `./gradlew clean` ja jälgige, kas see prinditakse — seejärel selgitage miks.
- Lisage `gradle.taskGraph.whenReady` blokk, mis prindib kõikide käivitatavate ülesannete nimed. Käivitage `./gradlew compileJava` ja `./gradlew test` ning võrrelge kahte graafi.
- Lisage `doFirst` ja `doLast` hookid `compileJava` ja `test` ülesannetele, mis prindivad, millal igaüks algab ja lõpeb.
- Siduge `jacocoTestReport` automaatselt jooksma pärast `test` ülesannet, kasutades `finalizedBy`. Rikkuge ajutiselt mõni test ja vaadake, kas raporti ülesanne käivitatakse ikkagi.
- Lisage konfiguratsiooniaegne kontroll, mis prindib hoiatuse, kui praegune JVM ei ole Java 17.

### Refleksioon

1. Mis vahe on `doFirst { }` / `doLast { }` ja koodil, mis on kirjutatud otse taski konfiguratsiooniplokki?
2. Pärast `finalizedBy jacocoTestReport` lisamist — kas raporti ülesanne käivitub ka siis, kui testid ebaõnnestuvad? Kas see peaks nii olema?
3. Miks on ohtlik panna kõrvalmõjudega loogikat (failikirjutused, võrgupäringud) otse `build.gradle` faili väljaspool taski tegevust?

---

## Osa 8 - Build caching

> **Töötage `gradle/` moodulis.**

Incremental buildid jätavad vahele ülesanded, mille sisendid ja väljundid ei ole muutunud (`UP-TO-DATE`). Build cache läheb sammu edasi — Gradle saab taastada ülesande väljundid lokaalsest vahemälust isegi pärast `clean`, kui sisendid on identsed varasema käivitusega (`FROM-CACHE`).

### Ülesanded

- Lubage lokaalne build cache failis `settings.gradle`, lisades `buildCache { local { ... } }` bloki koos `enabled = true` ja lokaalse `directory` teega.
- Käivitage järgmine jada ja pange kirja iga ülesande staatus pärast iga käivitust:
    1. `./gradlew test --build-cache` - esimene käivitus
    2. `./gradlew test --build-cache` - teine käivitus (ilma muudatusteta)
    3. `./gradlew clean`
    4. `./gradlew test --build-cache` - kolmas käivitus
- Tehke väike muudatus failis `JsonParser.java` (nt lisa kommentaar), käivitage uuesti `--build-cache` lipuga ja vaadake, millised ülesanded käivitatakse uuesti. Taastage muudatus ja käivitage uuesti — vaadake tulemust.
- Uurige lokaalse cache'i kausta `.gradle/build-cache/` ja pange tähele, mis seal asub.
- Käivitage sama nelja sammu jada käsuga `./gradlew checkstyleMain --build-cache` ja määrake, kas Checkstyle on cache'itav.

### Refleksioon

1. Mis vahe on `UP-TO-DATE` ja `FROM-CACHE` vahel? Millal näete ühte, aga mitte teist?
2. Pärast muudatuse taastamist — kas Gradle taastas cache väljundi? Mida see ütleb selle kohta, kuidas Gradle cacheitavat tööd tuvastab?
3. Kas `checkstyleMain` on cacheitav? Mida te täheldasite ja miks see on CI-pipeline'ide jaoks oluline?

---

## Osa 9 - Final Boss: Custom Task

> **Töötage `gradle/` moodulis.**

Implementeerige custom Gradle task nimega `distPackage` failis `build.gradle`.

Kui arendaja käivitab `./gradlew distPackage`, peab task looma projekti juurkausta `dist/` kausta, mis sisaldab täpselt neid kolme faili:

```
gradle/dist/
├── buildtools-1.0.jar - kompileeritud jar, ümber nimetatud vaikimisi artefakti nimest
├── version.txt - sees: version=1.0
│                 buildTime=<praegune kuupäev ja kellaaeg, ISO formaadis>
│                 javaVersion=<Java versioon, millega kompileeriti>
│                 kõik sõltuvuste versioonid
└── report.txt - src/main/java/ kaustas olevate .java failide koguarv
                 kõigi nende failide ridade koguarv
                 kõikide public klasside nimed (üks rea kohta)
```

### Reeglid

- `distPackage` peab sõltuma `jar` taskist
- Kahe järjestikuse käivituse korral ilma muudatusteta peab teine näitama `UP-TO-DATE` — deklareerige sisendid ja väljundid korrektselt
- `./gradlew clean distPackage` peab alati tootma värske ja korrektse tulemuse
- `./gradlew clean` peab samuti eemaldama `dist/` kausta

### Kasulikud lingid alustamiseks

- [Gradle: Writing Custom Tasks](https://docs.gradle.org/current/userguide/custom_tasks.html)
- [Gradle: Incremental Build](https://docs.gradle.org/current/userguide/incremental_build.html)
- [Gradle: Working with Files](https://docs.gradle.org/current/userguide/working_with_files.html)

### Vastuvõtukriteeriumid

1. `./gradlew distPackage` loob kõik kolm faili õige sisuga
2. Teine käivitus näitab `UP-TO-DATE`
3. `./gradlew clean distPackage` annab alati korrektse tulemuse
4. `report.txt` sisu vastab tegelikele lähtekoodifailidele

---

## Hindamine

Nagu näete, sellel harjutusel ei ole automaatseid teste. Hindamine toimub ainult kaitsmise põhjal.

Kaitsmine koosneb kolmest osast:
1) Lühike esitlus projekti struktuuri ja build toolide kohta — peate kompileerima manual, maven ja gradle projektid.
2) Peate näitama, kuidas teie custom task töötab, ja selgitama selle implementatsiooni.
3) Juhuslikud küsimused mistahes reflection osast.

---

## Edu!
Maven and Gradle be like:

![](builders-cat.gif)