# EX10 - Dependency Injection

Ülesande kaust: `EX/EX10DependencyInjection`     
Pakk: `ee.taltech.iti0202.di`

**Ülesandele on vaja kirjutada testid (_code line coverage_ vähemalt 90%)**

## Sissejuhatus

[Spring Boot](https://spring.io/projects/spring-boot) on Java raamistik, mida kasutatakse näiteks mikroteenuste ja
veebirakenduste ehitamiseks. Üks peamisi disainimustreid, mida Spring kasutab, on **Dependency Injection**.

Siin ülesandes peate Dependency Injectionit kasutades valmis tegema lihtsa _backend_ programmi, mis võimaldab vastata
erinevatele infopäringutele.

Hiljem tuleb programmile kirjutada ka **testid**, et veenduda selle funktsionaalsuses. Kuna andmebaasi loomine ja
testimine ei mahu selle ülesande skoopi, siis õpite kasutama teeki [Mockito](https://site.mockito.org/), et tekitada testimise hõlbustamiseks
"võltsandmebaas".

Kahjuks ei mahu selle ülesande skoopi ka *backend*i teine otspunkt - reaalselt HTTP päringute vastu võtmine. Kui tahad
proovida kätt päris toimiva *backend*i ja andmebaasi loomises, siis uuri lisaülesannet LX - Spring!

## Kasulikud lingid

- [Sissejuhatus testimisse](https://javadoc.pages.taltech.ee/v2/materials/testing/introduction)
- [Testimise tüübid](https://javadoc.pages.taltech.ee/v2/materials/testing/types-of-testing)
- [Üksuste testimine](https://javadoc.pages.taltech.ee/v2/materials/testing/unit-testing)
- [Testimisraamistikud](https://javadoc.pages.taltech.ee/v2/materials/testing/frameworks)
- [Testimise head tavad](https://javadoc.pages.taltech.ee/v2/materials/testing/good-practices)
- [Test Driven Development](https://javadoc.pages.taltech.ee/v2/materials/testing/tdd)
- [Mocking](https://javadoc.pages.taltech.ee/v2/materials/testing/mocking)
- [Integratsioonitestid](https://javadoc.pages.taltech.ee/v2/materials/testing/integration-testing)
- [Sõltuvuste süstimine](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/dependency-injection)
- [Kolmekihiline arhitektuur](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/three-layered-architecture)
- [Väliste teekide lisamine](https://javadoc.pages.taltech.ee/v2/materials/setup/intellij/external-libraries)
- [Üksustestimine IntelliJ'ga (JUnit 5)](https://javadoc.pages.taltech.ee/v2/materials/setup/intellij/junit)



## Ülesanded

### Lühike ülevaade _backendi_ loogikast

Siin ülesandes tuleb teil ehitada _backend_ järgides **kolmekihilise arhitektuuri printsiipi**. Mida see tähendab?
- Rakendus koosneb kolmest osast: `Controller`, `Service` ja `Repository`.
- `Controller` võtab päringu vastu, _parse_-ib päringust välja vajalikud andmed ning kutsub välja sobiva `Service`
  meetodi päringule vastamiseks.
    - NB! `Controlleris` **EI TOHI** olla mingisugust äriloogikat ega otse `Repository` poole pöördumist!
- `Service` sisaldab peamist "äriloogikat".
    - Kõiksugused _if_-tingimuslaused, _try-catch_ plokid, _error handling_ jms peaks toimuma `Service` sees.
    - Kui päringu täitmiseks on vaja suhelda andmebaasiga, siis selleks tuleb välja kutsuda sobivaid `Repository`
      meetodeid.
    - `Service` sees tuleks vältida _for_-tsükleid ja Streamiga sorteerimist-filtreerimist.
        - Selle asemel peaks kasutama sobivaid `Repository` meetodeid.

- `Repository` võimaldab suhelda andmebaasiga.

### Klass `Car`

Pakk: `ee.taltech.iti0202.di.repository`

Andmeklass, mis kirjeldab ühte autot. Tuleks realiseerida `record` klassina.

Väljad:

- `brand` - sõne (String)
- `model` - sõne
- `color` - sõne
- `year` - täisarv
- `price` - täpne ujukomaarv

### Klass `CarRepository`

Pakk: `ee.taltech.iti0202.di.repository`

Interface klass, mille abil saab _backend_ suhelda "andmebaasiga". Andmebaasi implementatsiooni kirjutab meie eest
valmis teine firma, aga meil on teada, milliseid meetodeid see andmebaas meile pakkuma hakkab.

### Klass `CarService`

Pakk: `ee.taltech.iti0202.di.service`

Siin klassis hakkab toimuma meie peamine äriloogika. Kui on vaja andmebaasist andmeid küsida või sinna midagi saata,
siis kasuta sobivaid `Repository` meetodeid.

Meetodid:

- `public CarService(CarRepository carRepository)` - Konstruktor.
    - Kuna `Repository` on parameetrina kaasa antud, on teda nt testides väga lihtne mõne muu implementatsiooni vastu
      välja vahetada.
    - See ongi Dependency Injection!

- `public String getAllCars()` - Tagastab kõik autod, mis andmebaasis on, sõnena.
    - Hint: Kutsu välja sobiv `Repository` meetod ja kasuta lõpptulemuse peal `.toString()` meetodit!

- `public String findCarsInPriceRange(String start, String end)` - Tagastab kõik autod, mis on antud hinnavahemikus,
  sõnena.
    - Antud sõned tuleks esmalt teisendada BigDecimaliks, sest hindasid hoiame me andmebaasis BigDecimalina.
        - Juhul kui mõnda argumenti ei saa BigDecimaliks teisendada, siis tuleb tagastada `Invalid arguments`.
    - Juhul kui otsingu ülempiir on väiksem kui alampiir, siis tuleb tagastada `Lower price must be less than upper price`.
    - Ära kasuta siin _for_-tsüklit ega Streami, et autosid filtreerida!

- `public String findCarsByColor(String color)` - Tagastab kõik autod, mis on sobiva värviga, sõnena.
    - Ära kasuta siin _for_-tsüklit ega Streami, et autosid filtreerida!

- `public String findCarsNewerThan(String year)` - Tagastab kõik autod, mis on uuemad kui antud aasta, sõnena.
    - Antud sõne tuleks esmalt teisendada Integeriks, sest aastaarve hoiame me andmebaasis Integerina.
        - Juhul kui argumenti ei saa Integeriks teisendada, siis tuleb tagastada `Invalid argument`.
    - Ära kasuta siin _for_-tsüklit ega Streami, et autosid filtreerida!

- `public String findCarsOlderThan(String year)` - Tagastab kõik autod, mis on vanemad kui antud aasta, sõnena.
    - Antud sõne tuleks esmalt teisendada Integeriks, sest aastaarve hoiame me andmebaasis Integerina.
        - Juhul kui argumenti ei saa Integeriks teisendada, siis tuleb tagastada `Invalid argument`.
    - Ära kasuta siin _for_-tsüklit ega Streami, et autosid filtreerida!

- `public String getCarByMakeAndModel(String make, String model)` - Tagastab auto, millel on antud mark ja mudel,
  sõnena.
    - Kõigepealt tuleks kontrollida, kas sellise margi ja mudeliga auto üldse eksisteerib andmebaasis.
        - Kui sellist autot ei ole, siis tuleb tagastada `Car not found`.

- `public String deleteCarByMakeAndModel(String make, String model)` - Kustutab auto, millel on antud mark ja mudel.
    - Kõigepealt tuleks kontrollida, kas sellise margi ja mudeliga auto üldse eksisteerib andmebaasis.
        - Kui sellist autot ei ole, siis tuleb tagastada `Car not found`.
    - Seejärel tuleks proovida autot andmebaasist kustutada.
        - Kui kustutamine oli edukas (vastav `Repository` meetod tagastab `true`), siis tuleb tagastada
          `Car was successfully deleted`.
        - Kui kustutamisel läks midagi valesti (vastav `Repository` meetod tagastab `false`), siis tuleb tagastada
          `Error while deleting car`

### Klass `CarController`

Pakk: `ee.taltech.iti0202.di.controller`

Meetodid:

- `public CarController(CarService service)` - Konstruktor.
    - Kuna `Service` on parameetrina kaasa antud, on teda nt testides väga lihtne mõne muu implementatsiooni vastu
      välja vahetada.
    - See ongi Dependency Injection!

- `public String handleRequest(String request)` - Võtab vastu päringu, ning kutsub välja sobiva `Service` meetodi, et
  päringule vastata.
    - NB! `Controlleris` **EI TOHI** olla mingisugust äriloogikat ega otse `Repository` poole pöördumist!
    - See meetod peab oskama vastata nendele *request* stringidele:
        - `/get_cars` - Tagastab kõik autod.
        - `/get_cars?price_lower={number}&price_upper={number}` - Tagastab kõik autod, mis on antud hinnavahemikus.
            - Parameetrid võivad olla ka "tagurpidi": `/get_cars?price_upper={number}&price_lower={number}`
        - `/get_cars?color={string}` - Tagastab kõik autod, mis on sobiva värviga.
        - `/get_cars?newer_than={number}` - Tagastab kõik autod, mis on uuemad kui antud aasta.
        - `/get_cars?older_than={number}` - Tagastab kõik autod, mis on vanemad kui antud aasta.
        - `/get_car?make={string}&model={string}` - Tagastab auto, millel on antud mark ja mudel.
            - Parameetrid võivad olla ka "tagurpidi": `/get_car?model={string}&make={string}`
        - `/delete_car?make={string}&model={string}` - Kustutab auto, millel on antud mark ja mudel.
            - Parameetrid võivad olla ka "tagurpidi": `/delete_car?model={string}&make={string}`
    - Juhul kui `Controllerisse` tuleb mingi muu päring, mida ei ole eelnevas nimekirjas, siis tuleb tagastada
      `Not found`.

## Testimine
- Testimiseks tuleks kasutada JUnit või TestNG raamistikku ning Mockito teeki andmebaasi "mockimiseks".
    - "Main" meetod ei loe testina!
- Testid peaksid ära katma vähemalt 90% koodist.
  - Soovituslikult looge palju üksusteste ning ka mõned integratsioonitestid
- Nimeta testid selgelt (mitte test1 või testController vaid pigem testCarControllerFindCarsInPriceRangeReturnsCorrectCars).
- Testi sisu võiks olla struktureeritud, näiteks: https://phauer.com/2019/modern-best-practices-testing-java/#given-when-then.
- Kui mõnda funktsionaalsust pole testidega kaetud, arvestame, et see pole üldse tehtud.
- Oluline on testimismeetodite konkreetsus ja ülevaatlikkus.
- Test peaks testima ühte asja (näiteks mõnda CarService konkreetset meetodit).
    - Ei kirjuta ühte testi, kus testitakse kõiki CarService-ga seotud funktsionaalsusi!
- Testide puhul _magic number_ on lubatud.
- Testidele ei pea javadoci kirjutama
    - See eeldab, et testid on korralikult nimetatud ja on selgelt aru saada, mida testitakse (ja testitakse ühte olukorda).
- **Ilma testideta lahendust vastu ei võeta!**

Mockito paigaldamine IntelliJ-s:

<iframe width="560" height="315" src="https://www.youtube.com/embed/TSGAoLtbMB0" title="YouTube video player" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>

Näide Mockito abil kirjutatud JUnit testist:

```java
@Test
void testCarControllerCorrectlyReturnsGetCarByMakeAndModel() {
    CarRepository repository = mock(CarRepository.class);  // CarRepository implementatsiooni ei ole, seega tekitame testis "mock" implementatsiooni
    CarService service = new CarService(repository);
    CarController controller = new CarController(service);

    // Mock päringud, millele meie "andmebaas" siin testis peab oskama vastata:
    Car expectedCar = new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN);   // mingisugune sobiv auto
    when(repository.existsByMakeAndModel("Ford", "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
            .thenReturn(true);                                                  // siis tagasta selline asi
    when(repository.getCarByMakeAndModel("Ford", "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
            .thenReturn(expectedCar);                                           // siis tagasta selline asi

    assertEquals(expectedCar.toString(), controller.handleRequest("/get_car?make=Ford&model=Focus"));  // meetod, mille toimimist me reaalselt tahtsime testida

    verify(repository, atLeastOnce()).existsByMakeAndModel("Ford", "Focus");  // kontrollime, et repository meetodit existsByMakeAndModel() kutsuti nende parameetritega välja vähemalt 1 korra
    verify(repository, times(1)).getCarByMakeAndModel("Ford", "Focus");       // kontrollime, et repository meetodit getCarByMakeAndModel() kutsuti nende parameetritega välja täpselt 1 kord
}
```