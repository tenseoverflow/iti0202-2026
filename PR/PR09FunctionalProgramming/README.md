# PR09 - Functional Programming

Kaust Git-is: `PR/PR09FunctionalProgramming`             
Pakk: `ee.taltech.iti0202.ticket`

## Sissejuhatus

Kuigi Java on objektorienteeritud keel, pakub see võimalusi ka teiste programmeerimisparadigmade kasutamiseks.
Sellel nädalal tutvume funktsionaalse programmeerimise põhimõtetega ning mis võimalusi Java pakub selle lähenemise
rakendamiseks.

Funktsionaalse programmeerimise põhiidee on, et programmid koosnevad ainult funktsioonidest.
Need funktsioonid peavad tagama, et need annavad alati sama tulemuse sama sisendi korral ning, et ei muudeta ühtegi
välist olekut (_state_).
Selle tulemusena saavutatakse olekust ja kõrvalmõjudest (_side effect_) vaba kood, mis on lihtsamini mõistetav, testitav
ning paralleelselt täidetav.       
Funktsionaalne mõtteviis keskendub pigem sellele, mida tulemuseks saada, mitte kuidas seda saavutada.
Seda saavutatakse muutumatuse (_immutable_), funktsioonide kombineerimise ja deklaratiivsete andmetöötlusviiside kaudu.

Antud nädalal keskendume järgmistele teemadele Javas:

- Funktsionaalsed liidesed
- Lambda funktsioonid (anonüümsed funktsioonid)
- Predicate, Function, Consumer, Supplier
- Deklaratiivne kirjaviis
- Stream API

## Ülesanne

Teie ülesandeks on rakendada funktsionaalse programmeerimise põhimõtteid tugiteenuse piletisüsteemi näitel.
Antud ülesanne on jaotatud neljaks väikseks ülesandeks, kuid kõik töötavad ühe sama andmemudeliga - `Ticket`.

`Ticket` klass on teile valmis kujul ette antud, seda te muutma ei pea.
Piletil on id, nimi, kirjeldus, tähtsustase, staatus ning kellele see pilet määratud on.

### Ülesanne 1 - Lambda-avaldised, funktsionaalsed liidesed

Funktsionaalne liides on liides, millel on täpselt üks meetod deklaleeritud (lisaks valikulistele `default`/`static`
meetoditele) ning mis on märgistatud `@FunctionalInterface` annotatsiooniga.
Funktsionaalsed liidesed võimaldavad käsitleda funktsioone kui väärtustena: neid saab edastada teistele funktsioonidele
argumentidena, salvestada muutujatesse või tagastada neid teistest meetoditest.

Pakis `ee.taltech.iti0202.ticket.functions` on valmis kujul ette antud hulk funktsionaalseid liideseid koos
kasutusnäidetega.
Palun tutvuge nendega põhjalikult:

- **TicketAction** - Teostab tegevusi piletitega, ei tagasta mitte midagi.
- **TicketFilter** - Filteerib pileteid, tagastab `true`/`false`
- **TicketTransformer** - Teisendab pileti uueks piletiks.
- **TicketValidator** - Valideerib piletit mingite tingimuste vastu, tagastab `true`/`false`

Teie ülesandeks on lõpuni kirjutada klass `TicketProcessor`. Ette on tehtud järgnevad abimeetodid:

- `void processAllTickets(List<Ticket> tickets, TicketAction action)`
- `List<Ticket> filterTickets(List<Ticket> tickets, TicketFilter filter)`
- `List<Ticket> transformTickets(List<Ticket> tickets, TicketTransformer transformer)`
- `boolean validateTicket(Ticket ticket, TicketValidator validator)`

Implementeeritavatest meetoditest on näiteks ette tehtud `List<Ticket> getHighPriorityTickets(List<Ticket> tickets)`,
kus demonstreeritakse lihtsa lambda-avaldise kasutust.     
Kirjutage lõpuni järgnevad meetodid:

- `List<Ticket> getUrgentTickets(List<Ticket> tickets)`
    - Tagastab piletid, mille `priority` on suurem või võrdne 4-ga ning mille staatus on **OPEN**.
    - Demonstreerib filtrite aheldaminst (Alguses teete filtri ning siis aheldate teise filtri otse `.and()` kaudu).
    - Kasutab `filterTickets` abimeetodit.
- `List<Ticket> escalateAllTickets(List<Ticket> tickets)`
    - Suurendab kõikide piletite raskust ühe võrra.
    - Demonstreerib lambda-avaldist, mis tagastab uue objekti.
    - Kasutab `transformTickets` abimeetodit.
- `List<Ticket> assignUnassignedTickets(List<Ticket> tickets, String assignee)`
    - Määrab kõik piletid, millel vastutaja puudub, ette antud inimesele.
    - Demonstreerib lambda-avaldist, mis kasutab koodiplokki.
    - Kasutab `transformTickets` abimeetodit.
- `void printAllTickets(List<Ticket> tickets)`
    - Prindib konsooli kõik piletid järgnevas formaadis: `[{id}] {title} (P{priority})` -> `[1] Test (P3)`
    - Demonstreerib void-tagastustüübiga lambda-avaldist.
    - Kasutab `processAllTickets` abimeetodit.
- `boolean isTicketValid(Ticket ticket)`
    - Kontrollib, kas piletit on võimalik töösse võtta tingimusel, et tal on pealkiri olemas ning prioriteet on 1 ja 5
      vahemikus.
    - Demonstreerib koodiplokiga lambda-avaldist, kus valideeritakse mitut tingimust
    - Kasutab `validateTicket` abimeetodit.

### Ülesanne 2 - Java'sse sisseehitatud funktsionaalsed liidesed

Eelmise ülesande eesmärk oli tutvuda ja ise luua/rakendada funktsionaalseid liideseid.
Sarnaste tegevuste jaoks on võimalik ka kasutada Javas eksisteerivaid funktsionaalseid liideseid, milleks on:

- `Predicate<T>` - Võtab sisendiks T-tüüpi elemendi ning tagastab `boolean`.
    - Näide: `Predicate<Ticket> isHigh = t -> t.getPriority() >= 4;`
    - Meetod: `boolean test(T t)`
    - Analoog: `TicketFilter` ja `TicketValidator`
- `Function<T, R>` - Võtab T-tüüpi sisendi, tagastab R tüüpi väljundi.
    - Näide: `Function<Ticket, String> getTitle = t -> t.getTitle();`
    - Meetod: `R apply(T t)`
    - Analoog: `TicketTransformer`
- `Consumer<T>` - Võtab T-tüüpi sisendi, ei tagasta midagi.
    - Näide: `Consumer<Ticket> print = t -> System.out.println(t);`
    - Meetod: `void accept(T t)`
    - Analoog: `TicketAction`
- `Supplier<T>` - Ei võta sisendit, tagastab T-tüüpi väljundi.
    - Meetod: `T get()`
    - Näide: `Supplier<Ticket> factory = () -> new Ticket(...);`

Teie ülesandeks on lõpuni kirjutada faili `TicketAnalyzer` meetodid:

- `List<Ticket> filterBy(List<Ticket> tickets, Predicate<Ticket> condition)`
    - Filtreerib pileteid sisendiks saadud `Predicate` tingimuse järgi.
- `List<String> generateReports(List<Ticket> tickets, Function<Ticket, String> formatter)`
    - Sisendiks saadud piletid muudetakse sõne kujule, vastavalt sisendiks saadud `Function` järgi.
- `void processEach(List<Ticket> tickets, Consumer<Ticket> action)`
    - Viib sisendiks saadud piletite peal läbi mingi tegevuse, mis on `Consumer` kaudu defineeritud.
- `List<Ticket> generateTestTickets(int count, Supplier<Ticket> factory)`
    - Koostab `count` arv uusi pileteid `Supplier` kaudu saadud šablooni järgi.

Kõige selle eesmärk on, et me defineerime mingi üldise fasaadi, kuidas tegevusi peaks läbi viima,
aga nüüd spetsiifilise implementatsiooni eest vastutab mingi kolmas osapool.
Näiteks `processEach` meetod:

```java
processEach(tickets, t ->System.out.

println("Processing: "+t.getId()));

processEach(tickets, t ->logger.

log("Ticket "+t.getId() +" reviewed"));

processEach(tickets, t ->emailService.

notify(t.getAssignee()));
```

Selle asemel et kõik need kolm etappi käsitsi välja kirjutada, saame selle jaoks defineerida ühe meetodi, mis võtab
sisendina funktsiooni.
Kutsume välja ühte samat meetodit, aga vahetame lihtsalt täideviidavat operatsiooni.

### Ülesanne 3 - Stream API.

Antud ülesanne koosneb kahest failist, `TicketProcessorImperative` ja `TicketProcessorDeclarative`, mis asuvad
`ee.taltech.iti0202.ticket.streams` pakis.
Fail `TicketProcessorImperative` on teie eest juba valmis tehtud.
See fail demonstreerib, kuidas ülesannet imperatiivselt ehk traditsiooniliste tsükklite ja vahetulemustega teha.

Teie ülesandeks on lõpuni kirjutada fail `TicketProcessorDeclarative`.
Selles failis peate implementeerima täpselt samad meetodid sama loogikaga, kuid kasutades Stream API-t.

**NB!** Kõik meetodid peavad olema implementeeritud Stream API-t kasutades!
Testid kontrollivad, et te ei kasutaks ühtegi tsüklit (`for`, `forEach`, `while`, `do-while`).

Stream API võimaldab töötada andmekogumitega deklaratiivsel viisil.
See tähendab, et kirjutame otse välja, mida tahame saavutada:

```java
return tickets.stream()
        .

filter(t ->t.

getPriority() >=4)
        .

collect(Collectors.toList());
```

Ehk:

- Filtreerimie piletid selle järgi, et nende tähtsus on suurem või võrdne neljaga.
- Kogume tulemused kokku `List`-i.

**Stream operatsioonid jagunevad kaheks:**

- **Vaheopratsioonid** (_intermediate operations_) nagu näiteks: `filter()`, `map()`, `mapToInt()` - tagastavad uue
  stream'i, mida saab edasi töödelda
- **Terminalopratsioonid** (_terminal operations_) nagu näiteks: `collect()`, `count()`, `findFirst()`, `sum()` -
  käivitavad töötluse ning tagastavad tulemuse

Kirjutage lõpuni järgmised meetodid:

- `List<Ticket> getHighPriorityTickets(List<Ticket> tickets)`
    - Tagastab kõik piletid, mille prioriteet on 4 või suurem.
    - Demonstreerib: `filter()` + `collect()`
- `List<String> getTicketIds(List<Ticket> tickets)`
    - Tagastab kõikide piletite id.
    - Demonstreerib: `map()` + `collect()` + **method reference** kasutamist (`Ticket::getId`)
- `long countOpenTickets(List<Ticket> tickets)`
    - Tagastab, mitu piletit on staatusega `OPEN`.
    - Demonstreerib: `filter()` + `count()`
- `Optional<Ticket> findFirstUrgentTicket(List<Ticket> tickets)`
    - Leiab esimese pileti, mille prioriteet on `>= 4` ja staatus on `OPEN`.
    - Demonstreerib: `filter()` + `findFirst()` + **Optional** kasutamist
    - Optional on konteiner, mis võib sisaldada või mitte sisaldada väärtust
- `int calculateTotalPriority(List<Ticket> tickets)`
    - Arvutab kõigi piletite prioriteetide summa.
    - Demonstreerib: `mapToInt()` + `sum()`
    - `mapToInt()` loob spetsiaalse `IntStream`'i, millel on optimeeritud numbrilised operatsioonid
- `List<String> getHighPriorityTicketTitles(List<Ticket> tickets)`
    - Leiab kõik kõrge prioriteediga piletite pealkirjad.
    - Demonstreerib: `filter()` + `map()` + `collect()` ehk koostame algelise _data-pipeline_
    - Lühidalt: "Võta piletid, filtreeri kõrge prioriteediga, eralda pealkirjad, kogu listi"