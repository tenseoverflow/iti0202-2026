# PR16 - Reflektsioon

Kaust Git-is: `PR/PR16Reflection`         
Ülesande mall on leitav siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/PR/PR16Reflection)        
Pakk: `ee.taltech.iti0202.reflection`

## Kasulikud materjalid

- [Reflektsioon](https://javadoc.pages.taltech.ee/v2/materials/reflection/introduction)
- [Class-objekt](https://javadoc.pages.taltech.ee/v2/materials/reflection/class-object)
- [Väljad](https://javadoc.pages.taltech.ee/v2/materials/reflection/fields)
- [Instantsid ja meetodid](https://javadoc.pages.taltech.ee/v2/materials/reflection/instances-and-methods)
- [Sisseehitatud annotatsioonid](https://javadoc.pages.taltech.ee/v2/materials/reflection/builtin-annotations)
- [Ise annotatsioonide loomine](https://javadoc.pages.taltech.ee/v2/materials/reflection/custom-annotations)
- [Annotatsioonide lugemine](https://javadoc.pages.taltech.ee/v2/materials/reflection/reading-annotations)
- [Üks praktiline reflektsiooni näide](https://javadoc.pages.taltech.ee/v2/materials/reflection/validator-example)

Kui reflektsiooni teema pakub rohkem huvi ning soovite selle kohta lisaks uurida, siis võib lugeda näiteks
järgmist peatükki ühest sisukast Java õpikust:
- [Reflection - Learning Java, 4th Edition](https://www.oreilly.com/library/view/learning-java-4th/9781449372477/ch07s03.html)
    - O'Reilly raamatukogule pääsevad TalTechi tudengid ligi tasuta -
      vali ülikoolide loetelust Tallinn University of Technology ja sisesta oma TalTechi meiliaadress.

## Sissejuhatus

Selle nädala ülesandes avaneb sul võimalus kehastuda nooremarendajaks!

Ühel päeval tuli TalTechi programmeerimiskursuste arendustiimile teade, et uuel õppeaastal tuleb programmeerimist õppima
2x rohkem tudengeid kui eelmine aasta. Aga kuna raha ei kasva puu otsas, siis tuleb hakkama saada samade serveritega,
mis seni kasutatud on. Seega tuleb tester ümber teha, et see peaks vastu suurele tudengite hulgale. Otsustati, et TestNG
ja JUnit on liiga suured teegid, et neid uues automaattesteris kasutada, ning nende asemel tuleb ise kirjutada uus
*lightweight* testimissüsteem.

Suurem töö on sinu eest juba ära tehtud. Kogu testeri struktuur on paigas, Assert on implementeeritud ning testide
tulemuste raportide koostamise süsteem töötab. Jäänud on veel viimane jõupingutus - vaja on kirjutada loogika, mis
testid päriselt käima paneks. See ongi sinu sellenädalane ülesanne!

Protip! Kohad, kuhu on vaja ise koodi lisada, leiab üles "TODO" märgistuse järgi.


## 1. ülesanne - Annotatsioonid

Pakk: `ee.taltech.iti0202.reflection.annotations`        
Failid: `AfterMethod.java`, `BeforeMethod.java`, `DataProvider.java`, `Disabled.java`, `MyTest.java`


- `@MyTest` - märgib ära ühe testimeetodi, mida tester hiljem välja kutsub. Võib sisaldada ka järgmisi parameetreid:
    - `groups` - millistesse gruppidesse see test kuulub. Tester võimaldab soovi korral käivitada ainult kindlate
      gruppide teste.
    - `dependsOnMethods` - millised testid peavad olema läbitud enne kui see test võib käima minna.
    - `expected` - millise erindi (Exception) see test peaks välja kutsudes viskama
    - `dataProvider` - võimaldab kutsuda ühte testi välja mitmete erinevate sisenditega. Sellest on hiljem pikemalt
      räägitud.
- `@Disabled` - märgib ära, et seda testi ei käivitata. Võib sisaldada järgmist parameetrit:
    - `value` - põhjus, miks seda testi ei peaks käivitama
- `@BeforeMethod` - märgib ära meetodi, mis kutsutakse selles klassis välja enne iga testi
- `@AfterMethod` - märgib ära meetodi, mis kutsutakse selles klassis välja pärast iga testi
- `@DataProvider` - märgib ära meetodi, mis annab argumentidega testidele parameetreid.
    - Iga `DataProvider` meetod peab tagastama `Object[][]` massiivi, kus sees massiivid, mis kõik sisaldavad sama palju
      väärtusi, kui hakkab olema testil argumente
    - Selle annotatsiooni kohta on näide klassis `ee.taltech.iti0202.reflection.demo.rectangle.RectangleTests`
    - `value` - nimi, millega testid selle `DataProvider`i üles leiavad

Nendes klassides on defineeritud annotatsioonid, mida siin ülesandes kasutatakse. Selleks, et saaksime neid oma
ülesandes kasutada, tuleb appi võtta mõned Java sisseehitatud annotatsioonid!

Me tahame antud testidega seotud annotatsioone kasutada erinevate meetodite peal, seega tuleb kõigile annotatsioonidele
määrata sobiv `@Target` väärtus.

Lisaks tahame, et kõik need annotatsioonid oleksid kättesaadavad ka koodi jooksutamise hetkel, seega tuleb kõigile
annotatsioonidele määrata vastav `@Retention` väärtus.

Protip! Et saada paremini aru, kuidas neid annotatsioone testides kasutatakse, tasub piiluda pakki
`ee.taltech.iti0202.reflection.demo`. Seal on hulk näiteid ja `Main` klass, millega saab peale teise ülesande
lahendamist oma koodi testida.

## 2. ülesanne - TestRunner

Pakk: `ee.taltech.iti0202.reflection.runner`        
Failid: `TestRunner.java`

See ülesanne on päris mahukas ja tehniline, aga pea vastu, kursuse lõpp juba paistab!

Kõik kohad, kuhu tuleb kindlasti oma koodi kirjutada, on märgitud `TODO` plokiga, aga kui kood hakkab juba liiga kirjuks
minema, siis võid alati lisada uusi abimeetodeid koodi paremaks struktureerimiseks.

TestRunneri üldine tööpõhimõte on järgmine:

```
Lae testiklass
  -> loo testiklassi instants
  -> leia @BeforeMethod, @AfterMethod, @DataProvider ja @MyTest meetodid
  -> sorteeri testid sõltuvuste järgi
  -> jäta valede gruppidega testid vahele
  -> märgi @Disabled testid DISABLED tulemusega
  -> jäta läbimata sõltuvustega testid SKIPPED tulemusega vahele
  -> leia testmeetodi väljakutse argumendid
  -> käivita iga väljakutse ning lisa TestResult lõppraporti
```

Pane tähele, et gruppide, `@Disabled` annotatsiooni ja sõltuvuste kontroll toimub enne testmeetodi päriselt käivitamist.
Kui testil on `DataProvider`, võib ühest Java meetodist tekkida mitu raportirida.

- Kirjuta lõpuni meetod `loadTestClass(String testClassName)`
    - Meetod leiab üles klassi, mis on antud nimega.
        - Meetod tagastab selle klassi
    - Siinkohal teeb vajaliku kogu töö ära üks `Class` klassi meetod.
    - Kui reflektsiooni kasutades tekib mõni erind, siis tuleb see kinni püüda ning visata uus `RuntimeException`, millele
      antakse kaasa algne erind.


- Kirjuta lõpuni meetod `createTestInstance(Class<?> testClass)`
    - Meetod leiab antud klassi konstrukturi ning looma sellest klassist uue instantsi (objekti).
        - Meetod tagastab selle instantsi.
    - Oletame, et kõigil sisendklassidel on argumentideta konstruktor.
    - Kui reflektsiooni kasutades tekib mõni erind, siis tuleb see kinni püüda ning visata uus `RuntimeException`, millele
      antakse kaasa algne erind.


- Kirjuta lõpuni meetod `findLifecycleMethod(Class<?> testClass, Class<? extends Annotation> annotationClass)`
    - Meetod leiab antud klassist meetodi, millel on antud annotatsioon.
        - Meetod tagastab selle meetodi.
    - Elutsükli meetodid on antud juhul meetodid, millel on `@BeforeMethod` või `@AfterMethod` annotatsioonid.
    - Selleks tuleb käia läbi kõik antud klassi deklareeritud meetodid ning valida neist välja selline, millel on antud
      annotatsioon olemas.
    - Kuna meetod ei pruugi olla `public` nähtavusega, siis tasub ta käsitsi reflektsioonile kättesaadavaks muuta.
    - Võib oletada, et igas klassis on maksimaalselt üks sellise annotatsiooniga meetod.
    - Kui klassis ei ole ühtegi sellise annotatsiooniga meetodit, siis tagasta `null`.


- Kirjuta lõpuni meetod `findDataProviders(Class<?> testClass)`
    - Meetod leiab antud klassist kõik meetodid, millel on `@DataProvider` annotatsioon.
        - Meetod tagastab `Map`i, mille võtmeteks on `DataProvider`i nimed ning väärtusteks meetodid ise.
        - NB! `DataProvider`i nimi ei ole Java meetodi nimi, vaid annotatsioonis määratud `value` välja väärtus!
    - Selleks tuleb käia läbi kõik antud klassi deklareeritud meetodid ning valida neist välja sellised, millel on
      `DataProvider.class` annotatsioon olemas.
    - Kuna meetodid ei pruugi olla `public` nähtavusega, siis tasub nad käsitsi reflektsioonile kättesaadavaks muuta.
    - Kui klassis ei ole ühtegi sellise annotatsiooniga meetodit, siis tagasta tühi `Map`.


- Kirjuta lõpuni meetod `findTestMethods(Class<?> testClass)`
    - Meetod leiab antud klassist kõik meetodid, millel on `@MyTest` annotatsioon.
        - Meetod tagastab `List`i, mille väärtusteks on leitud meetodid.
    - Selleks tuleb käia läbi kõik antud klassi deklareeritud meetodid ning valida neist välja sellised, millel on
      `MyTest.class` annotatsioon olemas.
    - Kuna meetodid ei pruugi olla `public` nähtavusega, siis tasub nad käsitsi reflektsioonile kättesaadavaks muuta.
    - Leitud meetodid tuleb sorteerida meetodite nimede järgi tähestiku järjekorras kasvavalt.
    - Kui klassis ei ole ühtegi sellise annotatsiooniga meetodit, siis tagasta tühi `List`.


- Kirjuta lõpuni meetod `indexTests(List<Method> testMethods)`
    - Meetod võtab sisendiks `List`i testide meetoditest ning teeb nendest `Map`i, mille võtmeteks on meetodite nimed ja
      väärtuseks meetodid ise.
        - Meetod tagastab loodud `Map`i.


- Kirjuta lõpuni meetod `orderTestsByDependencies(List<Method> testMethods, Map<String, Method> indexedTests)`
    - Meetod paneb testide meetodid sellisesse järjekorda, et testide eelnevad sõltuvused käivitatakse enne testi ennast.
        - Meetod tagastab `List`i sobivas järjekorras meetoditest.
    - Näiteks, kui meetod `A` sõltuks meetodist `B` ning meetod `B` sõltuks meetodist `C`, siis oleks ainuke õige testide
      käivitamise järjekord `C, B, A`.
    - Meetodid tulevad `findTestMethods()` meetodist ning on algselt tähestiku järjekorras.
    - Üks võimalus selle meetodi lahendamiseks on alustada sellest samast järjekorrast, ent enne kui lisad `List`i testi
      meetodi, lisad sinna rekursiivselt kõik meetodid, millest ta sõltub.
    - NB! Selle meetodi juures tasub kindlasti mõelda abimeetodite kasutamise peale.
    - Ühtegi testi ei tohi tulemuses mitu korda olla.
    - Kui mõnel testil on mitu sõltuvust, siis neid tuleks "läbida" samas järjekorras, mis nad deklareeritud on.
    - Võib oletada, et kõik sõltuvused on kehtivad meetodite nimed.
    - Võib oletada, et sõltuvustes ei teki tsükleid.


<details>
  <summary>💡 Pikem selgitus sõltuvuste läbimise järjekorrast</summary>
Seda meetodit võib vaadelda kui lihtsustatud graafi läbimist. Kui A sõltub B-st ja B sõltub C-st, siis tuleb
enne alati jõuda sõltuvuse ahela lõppu:

```
A -> B -> C

Käivitamise järjekord: C, B, A
```

- Algse näite põhjal, oletame, et meile on sisendiks antud `A, B, C`.
- Alustame `A`-st, näeme, et see sõltub `B`-st. Läheme rekursiooniga `B`-d uurima.
- Oleme `B`-s, näeme, et see sõltub `C`-st. Läheme rekursiooniga `C`-d uurima.
- Oleme `C`-s, näeme, et see ei sõltu enam millestki / kõik sõltuvused on täidetud.
    - Lisame `C` `List`i, tulemus on hetkel `[C]`.
- Tuleme rekursiooniga sammu ülespoole. Näeme, et kõik `B` sõltuvused on nüüd täidetud.
    - Lisame `B` `List`i, tulemus on hetkel `[C, B]`.
- Tuleme rekursiooniga sammu ülespoole. Näeme, et kõik `A` sõltuvused on nüüd täidetud.
    - Lisame `A` `List`i, tulemus on hetkel `[C, B, A]`.
- Oleme "rekursioonist väljas", hakkame uurima järgmist elementi.
- `B` on juba tulemusse lisatud, pole vaja uuesti lisada.
- `C` on juba tulemusse lisatud, pole vaja uuesti lisada.
- Lõpus tagastame saadud `List`i.

Kui testil on mitu sõltuvust, näiteks `dependsOnMethods = {"login", "profile"}`, siis tuleb neid uurida samas
järjekorras: enne `login`, seejärel `profile`, ja alles siis test ise.
</details>


- Kirjuta lõpuni meetod `shouldRunInGroups(Method testMethod, Set<String> groupsToRun)`
    - Meetod otsustab, kas seda testi peaks käivitama või mitte.
        - Meetod tagastab `true` kui testi peaks käivitama, `false` kui mitte.
    - Kui `groupsToRun` on tühi, siis tuleks käivitada kõigi gruppide testid, ehk tagastada kohe `true`.
    - Muul juhul tuleb läbi käia kõik meetodi `MyTest.class` annotatsioonis loetletud grupid ning kontrollida, kas neist
      mõni leidub ettenähtud gruppides `groupsToRun`.
        - Kui leidub vähemalt üks selline grupp, siis tagastada `true`, muul juhul `false`.


- Kirjuta lõpuni meetod `findFailedDependency(Method testMethod, Map<String, TestStatus> methodStatuses)`
    - Meetod kontrollib, kas mõni selle testi sõltuvustest kukkus läbi või mitte.
        - Meetod tagastab läbimata sõltuvuse nime.
    - Selleks tuleb läbi käia kõik meetodi `MyTest.class` annotatsioonis loetletud sõltuvused ning kontrollida, kas neist
      mõne seisund **ei ole** `PASSED`.
    - Kui mõnel testil on mitu läbimata sõltuvust, siis tuleb tagastada see, mis deklareeriti enne.
    - Kui kõik sõltuvused on edukalt läbitud või testil pole ühtegi sõltuvust, siis tuleb tagastada `null`.


- Kirjuta lõpuni meetod `getInvocationArguments(Map<String, Method> dataProviders, Object testInstance, Method testMethod)`
    - Meetod leiab, milliste argumentidega tuleb antud testmeetod välja kutsuda.
        - Meetod tagastab `List`i, kus iga element on massiiv argumentidest, mis antakse kaasa antud testi käivitamisel.
    - Iga test tuleb vähemalt ühe korra välja kutsuda:
        - Kui testi `MyTest.class` annotatsioonis **ei ole** `dataProvider` väärtust määratud (tühi sõne), siis tuleb
          tagastada `List`, kus on üks tühi `Object[]`.
            - Tühi massiiv tähendab, et testi meetod kutsutakse välja ühe korra, ilma argumentideta.
        - Kui testi `MyTest.class` annotatsioonis **on** `dataProvider` väärtus määratud, siis tuleb:
            - leida selle nime järgi `dataProviders` `Map`ist õige `Method`;
            - kutsuda see `DataProvider`-meetod `testInstance` objekti peal välja;
            - teisendada tagastatud väärtus `Object[][]` massiiviks;
            - tagastada selle massiivi read `List<Object[]>` kujul.
                - Siinkohal võib olla abiks `Arrays.asList()` meetod.
    - Iga `Object[]` selles listis tähistab ühe testmeetodi väljakutse argumente.
        - Näiteks kui provider tagastab:
          ```java
          new Object[][]{
              {"left", 1},
              {"right", 2}
          }
          ```
          siis tuleb testmeetod välja kutsuda kaks korda:
            - esimene kord argumentidega `"left", 1`
            - teine kord argumentidega `"right", 2`
    - Kui reflektsiooni kasutades tekib mõni erind, siis tuleb see kinni püüda ning visata uus `RuntimeException`, millele
      antakse kaasa algne erind.
    - Võib oletada, et kui testil on `dataProvider` määratud, siis vastav `provider` leidub `dataProviders` `Map`is.
    - Võib oletada, et `provider` meetod tagastab korrektsel kujul `Object[][]` massiivi.


- Kirjuta lõpuni meetod `runSingleInvocation(String className, Object testInstance, Method beforeMethod, Method afterMethod, Method testMethod, Object[] arguments, int invocationIndex)`
    - Meetod käivitab ühe konkreetse testimeetodi väljakutse.
        - See tähendab, et kui testil on `DataProvider`, siis see meetod käivitab ainult ühe konkreetse rea argumentidega
          väljakutse, mitte kõiki ridu korraga.
        - Meetod tagastab `TestResult` objekti selle konkreetse testi tulemustega.
    - Meetodis tuleks realiseerida järgmised sammud:
        - koosta raportis kasutatav meetodi nimi `buildMethodName()` abimeetodiga;
        - kui `beforeMethod` ei ole `null`, kutsu see `testInstance` objekti peal välja;
        - kutsu `testMethod` välja `testInstance` objekti peal ning anna talle kaasa `arguments`;
        - kontrolli testi tulemust `evaluateExpectedException()` abimeetodiga;
        - kui `afterMethod` ei ole `null`, kutsu see `testInstance` objekti peal välja;
        - tagasta tekkinud `TestResult`.
    - `@BeforeMethod` ja `@AfterMethod` veateadete koostamisel tasub kasutada olemasolevaid abimeetodeid `extractCause()`
      ja `describeThrowable()`.
    - Kui `@BeforeMethod` viskab erindi, siis:
        - tuleb kohe tagastada `FAILED` tulemusega `TestResult`;
        - testi ennast ei tohi käivitada;
        - `@AfterMethod` meetodit ei tohi käivitada;
        - veateade peab algama tekstiga `@BeforeMethod: `.
    - Kui testmeetod viskab erindi, siis tuleb see meelde jätta ja hiljem võrrelda `@MyTest(expected = ...)` väärtusega.
        - Võrdlemiseks tasub kasutada `evaluateExpectedException()` abimeetodit.
        - Reflektsiooni kaudu meetodit välja kutsudes tuleb testmeetodi enda visatud erind tavaliselt
          `InvocationTargetException` sisse pakituna.
            - Sellisel juhul tuleb päris erind kätte saada `.getCause()` abil.
    - Kui `@AfterMethod` viskab erindi, siis:
        - isegi kui test oli muidu edukas, siis tulemuseks tuleb `FAILED`;
        - veateade peab algama tekstiga `@AfterMethod: `;
        - kui test ise kukkus enne läbi, siis jäta alles testi enda veateade.

NB! Reflektsiooni kaudu meetodit käivitades tuleb erinditega olla tähelepanelik.
Kui väljakutsutud testmeetod ise viskab
erindi `IllegalArgumentException`, siis `Method.invoke(...)` ei viska seda otse edasi, vaid pakib selle tavaliselt
`InvocationTargetException` sisse:

```java
try {
    testMethod.invoke(testInstance, arguments);
} catch (InvocationTargetException e) {
    Throwable realException = e.getCause();
}
```

`evaluateExpectedException()` peab võrdlema just päris erindit, mitte `InvocationTargetException` ümbrist.


- Kirjuta lõpuni meetod `evaluateExpectedException(String className, String methodName, Class<? extends Throwable> expectedException, Throwable thrown)`
    - Meetod otsustab, kas testmeetodi väljakutse läks läbi või kukkus läbi.
        - Meetod tagastab `TestResult` objekti selle konkreetse testi tulemustega (sama, mis eelmisel meetodil).
    - Sisend `expectedException` tuleb `@MyTest(expected = ...)` väärtusest.
    - Sisend `thrown` on testmeetodi poolt tegelikult visatud erind.
        - Kui testimise käigus meetod erindit ei visanud, siis on `thrown` väärtuseks `null`.
    - Kui `expectedException` on `NoException.class`, siis test ei tohiks ühtegi erindit visata.
        - Kui `thrown == null`, tagasta `PASSED`.
        - Kui `thrown != null`, tagasta `FAILED` ning kasuta veateatena `describeThrowable(thrown)` tulemust.
    - Kui `expectedException` ei ole `NoException.class`, siis test peab viskama vastavat tüüpi erindi.
        - Kui `thrown == null`, tagasta `FAILED` ning veateates tuleb mainida oodatud erindit, näiteks `Expected exception IllegalArgumentException`.
            - Erindi nime saab kätte `.getSimpleName()` meetodiga.
        - Kui visatud erind sobib oodatud tüübiga, tagasta `PASSED`.
        - Kui visatud erind on vale tüüpi, tagasta `FAILED` ning veateade peaks olema kujul `Expected X but got Y`.
            - X ja Y on taas erindite nimed, mille saab kätte `.getSimpleName()` meetodiga.
    - Erindi tüübi võrdlemisel tuleb arvestada ka alamklasse.
        - Selleks sobib `expectedException.isAssignableFrom(thrown.getClass())`.
        - Näiteks kui oodatakse `RuntimeException`, siis `IllegalArgumentException` peaks samuti sobima.
    - Kui test on edukas, siis `TestResult` sõnum peab olema `null`.


Ja ongi kõik! Proovi käivitada `ee.taltech.iti0202.reflection.demo` pakis olevat `Main` klassi, ning kui kõik on õigesti
tehtud, siis peaks oodatav väljund olema järgnev:

```
CalculatorTests.addsNumbers() - PASSED
CalculatorTests.rejectsDivisionByZero() - PASSED
CalculatorTests.willBeImplementedLater() - DISABLED: This test is not ready yet
WorkflowTests.failingStep() - FAILED: AssertionError: Intentional failure
WorkflowTests.skippedStep() - SKIPPED: Dependency did not pass: failingStep
WorkflowTests.startingStep() - PASSED
WorkflowTests.successfulDependentStep() - PASSED
RectangleTests.calculatesRectangleArea[0]() - PASSED
RectangleTests.calculatesRectangleArea[1]() - PASSED
RectangleTests.calculatesRectangleArea[2]() - PASSED
RectangleTests.calculatesRectangleArea[3]() - PASSED

Summary: 8 passed, 1 failed, 1 skipped, 1 disabled
```

### Levinud veakohad

Kui testid ei lähe läbi, tasub kontrollida järgmisi kohti:

- Annotatsioonidel on sobivad `@Retention` ja `@Target` väärtused
- Mitteavalikud meetodid on enne kasutamist kättesaadavaks tehtud `setAccessible(true)` abil
- Õige `DataProvider` leitakse annotatsiooni `value` järgi, mitte Java meetodi nime järgi
- Testimeetodi visatud erind võetakse `InvocationTargetException` seest `.getCause()` abil välja
- `@BeforeMethod` vea korral ei käivitata testmeetodit ega `@AfterMethod` meetodit
- `@AfterMethod` vea korral jääb testmeetodi enda veateade alles, kui test juba enne läbi kukkus
- Sõltuvus loetakse täidetuks ainult `PASSED` tulemuse korral
- `DataProvider`iga testi raportinimed saavad indeksid kujul `testiNimi[0]`, `testiNimi[1]` jne
