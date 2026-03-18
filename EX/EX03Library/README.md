# EX03 - Library

Ülesande kaust: `EX/EX03Library`      
Pakk: `ee.taltech.iti0202.library`

## Sissejuhatus

Antud ülesande eesmärk on kinnistada põhilisi OOP mõisteid (Klass, objekt) ning staatilisust (staatilised meetodid,
muutujad).
Selles ülesandes loote raamatukogu süsteemi, kus saab hallata raamatuid, kliente ning laenutamist.

## Ülesanne

Esimesed kaks klassi on teie eest juba valmis tehtud.
Palun tutvuge nendega, et neid kas hiljem kusagil koodis kasutada või neis leiduvaid printsiipe mujal rakendada.

Kolmas klass on osaliselt valmis tehtud ning neljandas klassis peate täies mahus ise implementeerima.

**Märkuseks:** Asjad, mille peate ise implementeerima on märgitud paksus kirjas.
Ülesande kirjeldus kirjeldab programmi tervikuna, et konteksti anda.

## Kasulikud materjalid

- [Klassid ja objektid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/classes-and-objects)
- [Konstruktorid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/constructors)
- [Nähtavuse modifikaatorid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/visibility)
- [Staatilised meetodid ja muutujad](https://javadoc.pages.taltech.ee/v2/materials/oop/static/static-members)
- [this võtmesõna](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/this-keyword)
- [Kapseldamine](https://javadoc.pages.taltech.ee/v2/materials/oop/encapsulation)
- [Meetodite ülekirjutamine](https://javadoc.pages.taltech.ee/v2/materials/oop/method-override)
- [Meetodi ülelaadimine](https://javadoc.pages.taltech.ee/v2/materials/java-intro/method/method-overload)
- [Enum - konstantide kogumik](https://javadoc.pages.taltech.ee/v2/materials/oop/enum)

### Klass `ee.taltech.iti0202.exam.Main`

Klass mille kaudu saate katsetada, kas põhifunktsionaalsus toimib.

### `BookStatus` klass

`BookStatus` on enum ehk ta on klass, mis sisaldab endas ainult konstante.
Nende konstantide eesmärk on tähistada raamatu praegust olekut ehk:

- `AVAILABLE` - Raamat on laenutuseks saadaval.
- `BORROWED` - Raamat on praegu välja laenutatud.

See klass on teie eest juba valmis tehtud.

### `Person` klass

`Person` klass tähistab raamatukogu klienti.
Kliendil on järgmised omadused:

- `name` - Kliendi nimi
- `memberId` - Kliendi id süsteemis

Muutuja `nextMemberId` on staatiline ehk kõik sellest klassist loodud objektid jagavad seda (tekib globaalne olek).
Antud kontekstis kasutame seda selleks, et tagada igale kliendile unikaalne `id` läbi `getAndIncrementMemberId()`
staatilise meetodi.

Kuna `name` ja `memberId` on privaatsed muutujad, siis neid väljaspool klassi läbi muutuja nime kätte ei saa.
Selleks on meil `getter` meetodid ehk tekib kapseldamise nähtus.

```java
Person p = new Person("name");

// In some other class

p.name;         // Compilation error
p.getName();    // All good
```

Samuti on klassis üle kirjutatud (`@Override` annotatsiooniga) järgmised meetodid:

- `toString()` - Tagastab objekti sõnelise kuju järgnevas formaadis: `"Person{name='...', memberId=...}"`. Kui seda ei
  oleks, siis oleks objekti sõnelile kuju näiteks `ee.taltech.iti0202.library.Person@15db9742`, mis on vähemloetavam.
- `equals(Object o)` - Võimaldab kaht objekti võrrelda sisu järgi, mitte mäluasukoha järgi.
- `hashCode()` - Koostab objektile identifikaatori ette antud muutujate põhjal.

**NB!** Kui kirjutada `equals` üle, siis tavade järgi peaks ka `hashCode` üle kirjutama.
Järgima peaks ka järgmist reeglit: Kui `a.equals(b)` on `true`, siis `a.hashCode() == b.hashCode()` peab ka `true`
olema.

`hashCode` kasutatakse, et tagada räsipõhiste kollektsioonide õige töökord, ilma selleta:

- `HashSet` võib hoida duplikaat elemente.
- `HashMap` võib mitte leida võtmeid korralikult.
- Kollektsioonidest pärimine võib tekitada ootamatuid tulemusi.

Antud klass on teie eest juba valmis tehtud, kuid tasub sellega tutvuda, et aru saada kuidas järgmises klassis mõningaid
asju teha.

### `Book` klass

`Book` klass tähistab raamatut.
Igal raamatul on unikaalne `id`. Sarnaseid raamatuid (sama pealkiri, autor, aasta) võib olla mitu, kuid iga eksemplar
saab korraga kuuluda ainult ühte raamatukogusse.

Raamatul on järgmised omadused:

- `int id` - Raamatu id süsteemis.
- `String title` - Raamatu pealkiri.
- `String author` - Raamatu autor.
- `String isbn` - Raamatu ISBN-kood. Võib ka `null`-väärtus olla.
- `int publicationYear` - Raamatu väljastamisaasta.
- `Person borrower` - Inimene, kes seda raamatut laenutab praegu. `null`-väärtus tähistab, et keegi ei laena seda
  raamatut praegu.
- `BookStatus status` - Raamatu praegune olek. Vaikimisi väärtus peaks olema `AVAILABLE`.
- `Library owner` - Millisesse raamatukokku raamat kuulub. `null`-väärtus tähistab, et raamat ei kuulu ühelegi
  raamatukogule.
- `static int nextId` - staatiline muutuja, mis hoiab järgmise `id` väärtust.

`Book` klassil on kolm konstruktorit, **mille peate implementeerima**:

- `Book(String title, String author, String isbn, int publicationYear)` - Loob raamatu kõikide detailide põhjal
- `Book(String title, String author, int publicationYear)` - Loob raamatu ilma ISBN-koodita
- `Book(String title, String author)` - Loob raamatu ilma ISBN-koodita ning sätib väljastamisaastaks praeguse aasta
    - Vihje - praeguse aasta saamiseks kasutage järgmist koodi: `Year.now().getValue()`.

Selle eesmärk on tutvuda meetodite/konstruktorite ülelaadimise konspektiga.
Ülelaadimise puhul saab ühe klassi sees olla mitu sama nimega meetodit/konstruktorit, kuid nende parameetrid peavad
erinema.

Teie eest on valmis tehtud kõik ligipääsu meetodid, mis võimaldavad privaatsetele muutujatele turvaliselt ligi pääseda (
getter'id) või
neid muuta (setter'id):

- `public static int getAndIncrementNextId()` - Staatiline meetod, mis tagastab järgmise raamatu identifikaatori ning
  seejärel suurendab seda.
- `public int getId()` - Tagastab raamatu id.
- `public String getTitle()` - Tagastab raamatu pealkirja.
- `public String getAuthor()` - Tagastab raamatu autori.
- `public String getIsbn()` - Tagastab raamatu ISBN-koodi.
- `public int getPublicationYear()` - Tagastab raamatu väljastamisaasta.
- `public Person getBorrower()` - Tagastab raamatu praeguse laenutaja.
- `public BookStatus getStatus()` - Tagastab raamatu hetkeseisu.
- `public void setStatus(BookStatus status)` - Uuendab raamatu hetkeseisu.
- `public void setBorrower(Person borrower)` - Seab raamatule uue laenutaja.
- `public boolean isAvailable()` - Tagastab, kas raamat on laenutamiseks saadaval (ehk kui `status` on `AVAILABLE`).
- `public Library getOwner()` - Tagastab, millisesse raamatukokku raamat praegu kuulub
- `public void setOwner(Library owner)` - Seab raamatule uue omaniku (raamatukogu)

**Kirjutage valmis järgmised meetodid**, mis on märgitud `@Override` annotatsiooniga:

- `public boolean equals(Object obj)` - Raamatuid loetakse samaks kui nende pealkiri, autor ja väljastamisaasta on
  samad.
- `public int hashCode()` - Raamatu räsikoodi peaks arvutama pealkirja, autori ja väljastamisaasta järgi
- `public String toString()` - Raamatu sõnekuju peaks olema järgmises formaadis:
  `"Book{id=0, title='', author='', year=0, status=AVAILABLE}"`
    - Näiteks: `"Book{id=1, title='The Great Gatsby', author='F. Scott Fitzgerald', year=1925, status=AVAILABLE}"`

### `Library` klass

`Library` klass tähistab raamatukogu, mis haldab raamatute inventuuri ning hoiab järge laenutustel.
Raamatukogul on järgnevad omadused:

- Nimi
- Nimekiri raamatutest, mis antud raamatukogus saadaval on
- Nimekiri klientidest ning raamatutest, mida nad laenutanud on
- Mitu raamatut antud raamatukogust laenutatud on

Samuti peaks järge hoidma ka kõikidest raamatukogudest ehk selle jaoks tekib staatiline muutuja.
Kuidas neid andmeid nimetada ning mis andmetüüpe/struktuure kasutada peaksite ise välja mõtlema.

Paar mõttetera:

- Kui te peate raamatut kiiresti `id` järgi leidma, milline andmestruktuur on kõige efektiivsem?
- Kui te peate teadma, milliseid raamatuid üks inimene on laenutanud, milline andmestruktuur võimaldab seda kiiret
  otsingut?

**Kirjutage valmis konstruktor** `public Library(name)`:

- Konstruktor peaks initsialiseerima kõik vajalikud andmestruktuurid ja väljad.
- Samuti peaks konstruktor lisama ka loodud raamatukogu kõikide raamatukogude nimekirja.

**Kirjutage lõpuni järgmised meetodid**:

- `public String getName()` - Tagastab raamatukogu nime
- `public int getTotalBorrows()` - Tagastab mitu korda raamatuid on laenutatud
- `public int getTotalBooks()` - Tagastab, mitu raamatut raamatukogus on
- `public List<Book> getAllBooks()` - Tagastab kõik raamatud, mis raamatukogus on
- `public boolean addBook(Book book)` - Lisab raamatu raamatukokku
    - Tagastab `true`, kui raamat sai edukalt raamatukokku lisatud ning antud raamatukogu määratakse selle raamatu
      omanikuks.
    - Raamatut ei saa lisada, kui:
        - See sama eksemplaar on meil juba raamatukogus olemas.
        - See eksemplaar kuulub mõnele teisele raamatukogule.
        - On `null`-väärtus.
- `public boolean removeBook(Book book)` - Eemaldab raamatu raamatukogust
    - Tagastab `true`, kui raamat sai edukalt raamatukogust eemaldatud ning raamatul enam omaniku pole.
    - Raamatut ei saa eemaldada, kui:
        - Raamat pole raamatukogus olemas ning raamatukogu pole selle raamatu omanik.
        - Raamat on välja laenutatud.
        - On `null`-objekt.
- `public boolean borrowBook(Book book, Person person)` - Laenutab inimesele raamatu välja
    - Tagastab `true`, kui raamat sai edukalt välja laenutatud.
    - Raamatut ei saa laenutada, kui:
        - `book` või `person` on `null`-väärtus.
        - Raamat ei kuulu sellele raamatukogule.
        - Raamat on juba välja laenutatud.
- `public boolean borrowBook(int bookId, Person person)` - Laenutab inimesele raamatu välja, kuid raamatu asemel saab
  sisendiks raamatu id.
    - Vihje: Siin tasuks kasutada meetodi ülelaadimise võtet.
- `public boolean returnBook(Book book)` Tagastab raamatu raamatukokku
    - Tagastab `true`, kui raamat sai edukalt tagastatud
    - Raamatut ei saa tagastada, kui:
        - Raamat pole välja laenutatud
        - Raamat ei kuulu antud raamatukokku
        - On `null`-objekt
- `public Book findBookById(int id)` - Leiab raamatu id järgi
- `public List<Book> getBooksBorrowedBy(Person person)` - Leiab kõik raamatud, mida antud inimene on laenutanud

**Samuti kirjutage lõpuni järgnevad staatilised meetodid**:

- `public static List<Library> getAllLibraries()` - Tagastab kõik süsteemis olevad raamatukogud
- `public static List<Book> getAllUniqueBooks()` - Tagastab kõik unikaalsed raamatud, mis raamatukogudes on
    - Näiteks, kui raamatukogul "A" on raamat `"Clean Code" by Robert Martin (2008)` ning raamatukogul "B" on täpselt
      sama raamat, siis tulemuseks on list, kus on ainult üks eksemplaar sellest raamatust.
- `public static List<Book> getAllBooksBorrowedBy(Person person)` - Tagastab kõik raamatud, mida antud inimene on
  kõikidest raamatukogudest laenutanud