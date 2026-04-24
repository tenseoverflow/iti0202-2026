# Näidis kontrolltöö 2

## Üldine

Kõik lahendused lähevad Git'is kausta (IntelliJ moodul): `EXAM/KT2_0`

Seal sees pakk: `ee.taltech.iti0202.exam`. 
Esimesed kaks ülesannet lähevad klassi `Streams` ja `SortedRegistry`, 
viimase OOP ülesande jaoks tuleb luua alampakk `cart` (`ee.taltech.iti0202.exam.cart`) ja sinna sisse vajalikud klassid.

Kokku on kontrolltööst võimalik saada 400 punkti. Praktilises osas on võimalik saada kuni 300 punkti.

**Stiilipunktid lähevad arvesse!**

Lubatud materjalid:
- [TalTech JavaDoc](https://javadoc.pages.taltech.ee/v2/materials/intro)
- [Java ametlik dokumentatsioon](https://javadoc.pages.taltech.ee/jdk)
- [**Sinu** ITI0202-2026 GitLab'i repo](https://gitlab.cs.taltech.ee)
- Antud moodle kursus (ITI0202-2026)
- Enda paberkujul materjalid

**Muude materjalide kasutamine on keelatud.**

Tulemusi saad vaadata siit samast ülesande lehelt.

Mall on allalaetav siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/EXAM/KT2_0)

## Ülesanded

### 01 - `Streams.java` - (kokku 75p)

Antud ülesande raames peate lõpuni kirjutama järgmised kolm meetodit.

**NB! Kõik meetodid siin failis tuleb realiseerida ainult Stream API abil. Tavapäraste tsükklite kasutamisel punkte ei anta.**

#### Meetod `longerThan` - (18.75p)

Realiseeri `List<String> longerThan(List<String> words, int minLength)` meetod,
mis tagastab kõik sõnad, mille pikkus on suurem kui `minLength`.

| Sisend | Väljund |
| :--- | :--- |
| `longerThan(["hi", "hey", "hello", "hola"], 3)` | `["hello", "hola"]` |
| `longerThan(["abc", "abcd", "ab"], 3)` | `["abcd"]` |
| `longerThan([null, "hi", null, "hey"], 1)` | `["hi", "hey"]` |
| `longerThan(null, 2)` | `[]` |

#### Meetod `averageLength` - (18.75p)

Realiseeri `double averageLength(List<String> words)` meetod,
mis tagastab järjendis olevate sõnede keskmise pikkuse.

| Sisend | Väljund |
| :--- | :--- |
| `averageLength(["hi", "hello", "hey"])` | `3.333...` (ehk `(2+5+3)/3`) |
| `averageLength([null, "hello", null, "hey"])` | `4.0` |
| `averageLength([])` | `0.0` |
| `averageLength(null)` | `0.0` |

#### Meetod `groupAnagrams` - (37.5p)

Realiseeri `Map<String, List<String>> groupAnagrams(List<String> words)` meetod,
mis grupeerib sõnad anagrammide järgi ära.
Kahte sõna loetakse anagrammideks, kui neil on täpselt samad tähed samas sageduses.

Anagrammi võtmeks loeme sõna
tähtedest koostatud **tähestikuliselt järjestatud** sõne (vt: näited).

Reeglid:

- Kui sisendnimekiri on `null`, tagasta tühi `Map`.
- `null` ja tühjad stringid tuleb ignoreerida.
- Võrdlus on **tõstutundlik** (nt `"Tea"` ja `"tea"` EI ole anagrammid).

| Sisend | Väljund |
| :--- | :--- |
| `["eat", "tea", "tan", "ate", "nat", "bat"]` | `{"aet"=["eat","tea","ate"], "ant"=["tan","nat"], "abt"=["bat"]}` |
| `["eat", null, "", "tea"]` | `{"aet"=["eat","tea"]}` |
| `["Tea", "tea", "aet"]` | `{"Tae"=["Tea"], "aet"=["tea","aet"]}` |
| `null` | `{}` |
| `[]` | `{}` |

### 02 - `SortedRegistry.java` - (kokku 75p)

**NB! Antud ülesande puhul vajab mall muutmist et asjad korralikult töötaksid.**

Realiseeri geneeriline klass `SortedRegistry<K, V>`, mis hoiab võtme-väärtuse
paare ja pakub kahte päringumeetodit. Klassi konstruktor ning sisemine väli on
juba mallis ette antud.

Mallis toodud meetodid **hetkel ei kompileeru**. Sinu ülesanne on:

1. Lisa klassi tüübiparameetrile `K` piirang, mis võimaldab võtmeid omavahel võrrelda.
2. Realiseeri meetod `sortedKeys()`.
3. Realiseeri meetod `between(K from, K to)`.

#### Meetod `sortedKeys` (25p)

Tagasta kõik võtmed loomulikus järjekorras tõusvalt.

- Tühja `registry` puhul tagasta tühi list.

| Sisend (K → V paarid)   | `sortedKeys()`    |
|:------------------------|:------------------|
| `{"c"=1, "a"=2, "b"=3}` | `["a", "b", "c"]` |
| `{3="x", 1="y", 2="z"}` | `[1, 2, 3]`       |
| `{}`                    | `[]`              |

#### Meetod `between` (50p)

Tagasta uus `Map`, mis sisaldab ainult neid kirjeid, mille võti jääb vahemikku
`[from, to]` - mõlemad otspunktid kaasa arvatud.

- Kui ühtegi kirjet vahemikku ei jää, tagasta tühi `Map`.
- Kui `from` on suurem kui `to`, tagasta tühi `Map`.
- Tühja `registry` puhul tagasta tühi `Map`.

| Sisend                                              | `between(...)`          |
|:----------------------------------------------------|:------------------------|
| `{"a"=1, "b"=2, "c"=3, "d"=4}`, `between("b", "c")` | `{"b"=2, "c"=3}`        |
| `{1="x", 2="y", 3="z"}`, `between(1, 3)`            | `{1="x", 2="y", 3="z"}` |
| `{1="x", 2="y", 3="z"}`, `between(5, 10)`           | `{}`                    |
| `{1="x", 2="y"}`, `between(2, 1)`                   | `{}`                    |

### 03 - Shopping Cart (150 punkti)

Realiseeri ostukorvi süsteem alampakis `ee.taltech.iti0202.exam.cart`. Süsteem peab
korraga kasutama kahte käitumismustrit:

- **Strategy** - ostukorvil on vahetatav allahindluse arvutaja (`DiscountStrategy`),
  mida saab jooksvalt muuta. Iga konkreetne strateegia teab ainult, kuidas lõpphind
  arvutada; ostukorv ise ei tea, millist algoritmi kasutatakse.
- **Observer** - ostukorv teavitab kõiki endaga liitunud `CartListener`-eid iga
  sündmuse korral (toode lisati, toode eemaldati, checkout toimus jne.).

`ShoppingCart` on orkestraator, mis hoiab endas mõlemat asja - praegust strateegiat
ja liitunud vaatlejate nimekirja — ning ühendab need checkout'i ajal kokku.

**NB! Näidis kontrolltöös on kasutatud kahte mustrit korraga.**
**Päris kontrolltöös piirdume ainult ühe mustriga õpitud mustrite seast.**

#### Ette antud failid

Järgmised failid saad mallist ja **ei tohi nende sisu muuta**:

- `CartItem` (*record*) — ostukorvi üks rida: nimi, hind, kogus
- `DiscountStrategy` (*interface*) — allahindluse arvutamise liides
- `CartListener` (*interface*) — ostukorvi sündmuste vaatleja liides
- `Main.java` — käivitatav näitefail oma lahenduse käsitsi testimiseks

#### `PercentageDiscount`

Realiseerib `DiscountStrategy`-t.

- Konstruktor: `public PercentageDiscount(double percent)` - Määrab mitme protsendine allahindlus määratakse.
  - Näiteks `percent = 10` tähendab 10% maha terve summa pealt.
- `applyDiscount(subtotal, items)` rakendab allahindluse ja tagastab uue summa
  - uut summat saab arvutada järgmise valemiga: `subtotal * (1 - percent / 100)`. 
  - `items` listi ei pea kasutama.

#### `BulkDiscount`

Realiseerib `DiscountStrategy`-t. Tegemist on reapõhise allahindlusega, mitte
kogu summa peal - seetõttu peab `applyDiscount` meetod iga toodet eraldi vaatlema.

- Konstruktor: `public BulkDiscount(int minQty, double percent)`
  - `minQty` - Antud toote vajaminev kogus, et rakendada allahindlus
  - `percent` - Allahindluse protsent
- `applyDiscount(subtotal, items)` käib kogu `items` listi läbi ja arvutab lõppsumma järgnevalt:
  - Kui toote kogus on suurem kui `minQty`, siis allahindlus rakendatakse sellele arvereale
  - Vastaval juhul rakendub täis hind (toote kogus korda hind)
  - Lõppsumma on kõikide ridade summa.

#### `LoggingListener`

Realiseerib `CartListener`-it. Hoiab sisemises listis kõigi saadud sündmuste kohta
logikirjeid järgmises formaadis:

| Sündmus | Logirida |
| :--- | :--- |
| `onItemAdded(item)` | `"ADDED " + item.name() + " x" + item.quantity()` |
| `onItemRemoved(item)` | `"REMOVED " + item.name() + " x" + item.quantity()` |
| `onCheckout(total)` | sõne, mis algab prefiksiga `"CHECKOUT "` |

Meetod `public List<String> getLog()` tagastab koopia sisemisest logist sisestuse järjekorras.

#### `StatisticsListener`

Realiseerib `CartListener`-it. Peab jooksvalt arvet nelja numbri üle:

- `int getItemsAdded()` - summa kõigist `onItemAdded` kutsetest saadud toodete ühikutest
  (ehk `item.quantity()` summa, mitte kutsete arv).
- `int getItemsRemoved()` - analoogselt `onItemRemoved` jaoks.
- `int getCheckoutCount()` - mitu korda on `onCheckout` välja kutsutud.
- `double getTotalRevenue()` - kõigi `onCheckout` kutsete `finalTotal` argumendi summa.

Algväärtused (enne ühtegi sündmust) peavad olema `0` / `0.0`.

#### `ShoppingCart` - orkestraator

Orkestraator on klass, mis ühendab endas mitu teist komponenti ja koordineerib nende
koostööd. Antud juhul hoiab ta sees praegust allahindluse strateegiat ja liitunud
vaatlejate nimekirja, ning pakub `checkout()` meetodit, mis kasutab mõlemat korraga.

- `ShoppingCart(DiscountStrategy strategy)` - konstruktor, mis salvestab algse strateegia.
- `void addItem(CartItem item)` - lisab toote ja teavitab iga vaatlejat
  (`onItemAdded(item)`). `null` argument ignoreeritakse.
- `boolean removeItem(String name)` - eemaldab esimese toote, mille nimi on
  `name`, ja teavitab vaatlejaid (`onItemRemoved(eemaldatud)`). Tagastab `true`, kui
  toode leiti ja eemaldati, muidu `false`.
- `List<CartItem> getItems()` - tagastab koopia sisemisest listist.
- `int size()` - tagastab korvi praeguse suuruse.
- `double getSubtotal()` - tagastab `price * quantity` summa üle kõikide toodete (ilma allahindluseta).
- `void setDiscountStrategy(DiscountStrategy strategy)` - vahetab strateegia jooksvalt välja.
- `DiscountStrategy getDiscountStrategy()` - tagastab praeguse strateegia.
- `void addListener(CartListener listener)` - lisab vaatleja. `null` ignoreeritakse.
- `boolean removeListener(CartListener listener)` - eemaldab vaatleja. Tagastab `true`, kui vaatleja oli liitunud.
- `double checkout()` - Arvutab ostukorvi lõppsumma, teavitab kõiki vaatlejaid ning tühjendab ostukorvi

#### Näited

##### Kasutamine
```java
ShoppingCart cart = new ShoppingCart(new PercentageDiscount(10));
cart.addListener(new LoggingListener());
cart.addListener(new StatisticsListener());

cart.addItem(new CartItem("apple", 1.0, 5));  // subtotal 5.0
cart.addItem(new CartItem("bread", 3.0, 2));  // subtotal 11.0
double total = cart.checkout();                // 9.9 (10% maha)
```

##### Jooksev strateegia vahetus
```java
cart.setDiscountStrategy(new BulkDiscount(3, 20));  // 20% maha ridadelt, kus qty >= 3
cart.addItem(new CartItem("bulk", 2.0, 5));   // 10 -> 8  (qty 5 >= 3)
cart.addItem(new CartItem("small", 5.0, 1));  // 5 -> 5   (qty 1 < 3)
cart.checkout();                               // 13.0
```

##### Strateegiate käitumine
| Strateegia | Sisend | Tulemus                                    |
| :--- | :--- |:-------------------------------------------|
| `PercentageDiscount(10)` | subtotal `100.0` | `90.0`                                     |
| `PercentageDiscount(0)` | subtotal `50.0` | `50.0`                                     |
| `BulkDiscount(3, 20)` | `[("a", 2.0, 5), ("b", 1.0, 3)]` | `10.4` (mõlemale rakendatakse allahindlus) |
| `BulkDiscount(3, 20)` | `[("a", 2.0, 5), ("b", 5.0, 1)]` | `13.0` (ainult esimesele rakendatakse)     |
| `BulkDiscount(10, 50)` | `[("a", 2.0, 2), ("b", 3.0, 1)]` | `7.0` (mitte ühelegi ei rakendu)           |
