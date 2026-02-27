# PR04 - Stock

Ülesande kaust: `PR/PR04Stock`         
Pakk: `ee.taltech.iti0202.stock`

## Sissejuhatus

Selle nädala harjutusülesande käigus teeme lühidalt tutvust pärilikkusega, kuid suurem rõhk läheb erindite peale.
Erindite puhul õpime mis need on, kuidas neid luua ja välja kutsuda ning kuidas erindeid käsitleda.

Samuti pidage silmas ka ülesande struktuuri ehk kuidas (mille järgi) failid on pakkidesse jaotatud.

## Kasulikud materjalid

[Staatilisus](https://javadoc.pages.taltech.ee/v2/category/staatilisus)  
[Erindid](https://javadoc.pages.taltech.ee/v2/category/erindid)
[Optional ja null safety](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/optional)  
[Comparator](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/comparator)

## Ülesanne

- Realiseerida väike laosüsteem kaupadega.
- Toote lisamisel määratakse talle unikaalne identifikaator. Siin ülesandes kasutame täisarve, kõige esimese toote id on
  1, järgmisel tootel 2 jne.
- Selle saavutamiseks kasutame staatilist muutujat, mida suurendatakse iga toote loomisel.
- Kaupa saab lattu lisada ja neid sealt pärida.
- Vaata täpsemaid juhiseid meetodite kirjelduse juures.

### Mis on `Throwable`?

Java keeles on `Throwable` kõigi vigade (`Error`) ja erindite (`Exception`) ülemklass. Kõik, mida saab `throw` abil
visata ja `catch` abil püüda, pärineb klassist `Throwable`.

Java jagab vead kaheks suureks haruks:

- **Error** – tõsised probleemid, millest ei saa tavaliselt taastuda (nt mälu täis, JVM-i probleemid). Neid **ei peaks
  püüdma** ega käsitlema programmis.
- **Exception** – probleemid, millest on võimalik taastuda (nt vale sisend, fail puudub). Need jagunevad edasi kaheks:
    - **Checked Exception** – tuleb *kohustuslikult* kas püüda (`try-catch`) või deklareerida (`throws`). Java ei luba
      koodi isegi kompileerida, kui sa seda ei tee.
    - **Unchecked Exception** – neid ei pea kohustuslikult käsitlema. Enamasti on need `RuntimeException`i või `Error`i
      alamklassid ja tekivad pigem programmeerimisvigadest (nt `NullPointerException`).

Kokkuvõttes: `Throwable` on üldine "visatav asi", `Error` on fataalne, `Exception` on taastatav probleem.

### Klass `StockException`

Pakk: `ee.taltech.iti0202.stock.exceptions`

Erindiklass, mida kasutatakse laosüsteemis erinevate eriolukordade (vigade) korral. Selle klassi sees on kirjeldatud
sisemine klass (`enum`), mis kirjeldab ära erinevad veaolukorrad.

Erindi tõstatamine käib selliselt (eeldusel, et `StockException` on imporditud):

```java
throw new StockException(StockException.Reason.STOCK_IS_FULL);
```

Kuna tegemist on *checked*
erindiga (https://javadoc.pages.taltech.ee/v2/materials/exceptions/types#kontrollitud-erindid-checked-exceptions), peab
seda koodis kontrollima.
Kui näiteks meetodis `addProduct` kasutate eelnevat koodi, tuleks sellele meetodile juurde lisada
`throws StockException` (see on allpool ka kirjas).
See annab selle meetodi kasutajale märku, et selles meetodis võib mainitud erind tõstatuda ning seda on vaja
kontrollida.
Selles ülesandes ühtegi erindit otseselt kontrollima ei pea.
Piisab sellest, kui määrate igale meetodile `throws` märksõna juurde.
Muidu erindite püüdmine Javas käib nii: https://javadoc.pages.taltech.ee/v2/materials/exceptions/handling

### Klass `ProductRegistrationException`

Pakk: `ee.taltech.iti0202.stock.exceptions`

`ProductRegistrationException` on erindiklass, mida kasutatakse toote registreerimisega seotud probleemide korral (
näiteks sobimatu nimi või negatiivne hind).  
Tegemist on **unchecked** ehk kontrollimata erindiga, kuna see pärineb `RuntimeException`-ist.

Erinditest rohkem:
[Erindid](https://javadoc.pages.taltech.ee/v2/category/erindid)

### Klass `Product`

Pakk: `ee.taltech.iti0202.stock.product`

Hoiab toote andmeid. Tähelepanu tuleks pöörata staatilisele muutujale/meetodile.
Muus osas on tegemist tavalise andmeobjektiga, kus konstruktoriga saab määrata väärtused ning *getter* meetoditega saab
väärtusi lugeda.

Konstruktor tõstatab erindi `StockException.Reason.NEGATIVE_PRICE`, kui toote hind on negatiivne.

`getNextId()` meetod tagastab järgmise identifikaatori ehk täisarvu.
Esimesel väljakutsel peaks tagastama `1`, järgmisel `2` jne.
Seda meetodit on mõistlik kasutada ka konstruktoris, kui on vaja määrata toote id.
Toode on objekt ning igal objektil võivad olla erinevad väärtused.
Seega ka igal tootel võivad olla erinevad id väärtused.
Staatiline meetod (ja ka muutuja) ei sõltu üldse objektist - see on seotud klassiga.
Seega, iga toote jaoks on staatiline meetod/muutuja sama.
Staatilisi meetodeid kutsutakse tavaliselt välja klass nimega: `Product.getNextId()`.
Kui seda on vaja toote enda klassis välja kutsuda, siis võib klassi nime ära jätta: `getNextId()`.

Ülejäänud `get` meetodid tagastavad vastavad väärtuse.

### Klass `Stock`

Pakk: `ee.taltech.iti0202.stock.stock`

Lao klass, milles saab kaupu lisada ja neid pärida.

#### `public void addProduct(Product product) throws StockException`

Kui toode on juba laos, siis tõstatab erindi põhjusega `STOCK_ALREADY_CONTAINS_PRODUCT`.
Kui toode ei mahu lattu, tõstatab erindi põhjusega `STOCK_IS_FULL`.
Muul juhul lisab toote lattu.

#### `public Optional<Product> getProduct(String name)`

Kui leidub sellise nimega toode, siis tagastab kõige väiksema hinnaga sellenimelise toote. Kui sama hinnaga tooteid on
mitu, tagastab nendest kõige väiksema id-ga toote.
Kui sellenimelist toodet pole, tagastab tühja `Optional`'i.

#### `public Optional<Product> removeProduct(String name)`

Eemaldab etteantud nimega ühe toote ja tagastab selle. Toode valitakse `getProduct` meetodiga (st kõige väiksema hinne
ja id-ga sellenimeline toode).

#### `public List<Product> getProducts()`

Tagastab laos olevate toodete nimekirja nende lisamise järjekorras.

#### `public List<Product> getProducts(String name)`

Tagastab toodete nimekirja, mille nimi on `name`. Tooted peavad olema järjestatud hinna ja id järgi (nii nagu
`getProduct` meetodis).

#### `public int getTotalPrice()`

Tagastab kõikide laos olevate toodete hindade summa.

#### `public boolean isFull()`

Tagastab `true`, kui ladu on täis ja sinna ei saa rohkem tooteid lisada. Muul juhul `false`.

**NB!** Siin klassis saab päris mitmes meetodi harjutada *stream*'ide kasutamist, mis teevad koodi tunduvalt
lihtsamaks (sarnased Pythoni `lambda` funktsioonidega).
Natuke on voogudest kirjas siin: https://javadoc.pages.taltech.ee/java_other/stream.html

_Voogude ja funktsionaalse programmeerimise kohta tuleb eraldi selleks ette näthud nädal._
_Antud ülesandes voogude kasutamine ei ole kohustuslik ning saab ka tavaliste tsükklitega ülesande tehtud._

Sortimiseks võib kasutada võrdlust `Comparator.comparingInt(...)`.
Kui on soov (ja siin ülesandes on see isegi nõutud) järjestada lisaks teise välja järgi, võib sellele otsa lisada teise
võrdluse: `thenComparingInt(...)`.

### Klass `StockService`

**Pakk:** `ee.taltech.iti0202.stock.service`

Klassi kasutatakse toodete registreerimiseks antud `Stock`-i. Registreerimisel luuakse uus `Product` ja lisatakse see
laoseisu.
Kui lisamisel tekib probleem, püütakse erind kinni ja visatakse uus `ProductRegistrationException`, mis sisaldab algset
viga.

## Mall:

Ülesande malli leiate selle lehe algusest.
