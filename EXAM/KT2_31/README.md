# Kontrolltöö 2 (08.05.2026) - Programmeerimisülesanded

## Üldine informatsioon

Kõik lahendused lähevad Git'is kausta (IntelliJ moodul): `EXAM/KT2_3`

Seal sees on pakk `ee.taltech.iti0202.exam`.
Esimene ülesanne läheb faili `Streams`, teine ülesanne faili `BestPerCategory` ning
viimane OOP ülesande jaoks tuleb luua alampakk `drones` (`ee.taltech.iti0202.exam.drones`)
ja sinna sisse vajalikud klassid.

Kokku on kontrolltööst võimalik saada 400 punkti.
Praktilises osas on võimalik saada kuni 300 punkti.

**Stiilikontroller on välja lülitatud kontrolltöö jaoks.**

Lubatud materjalid:
- [TalTech JavaDoc](https://javadoc.pages.taltech.ee/v2/materials/intro)
- [Java ametlik dokumentatsioon](https://javadoc.pages.taltech.ee/jdk)
- [**Sinu** ITI0202-2026 GitLab'i repo](https://gitlab.cs.taltech.ee)
- Antud moodle kursus (ITI0202-2026)
- Enda paberkujul materjalid

**Muude materjalide kasutamine on keelatud!**

Tulemusi saad vaadata siit samast ülesande lehelt.

Mall on allalaetav eelmiselt lehelt `zip`-kujul.

## Ülesanded

### 01 - Streams (75p)

Fail: `Streams.java`

Selles ülesandes realiseeri klass `Streams`, mis sisaldab `Book` **record**'it ja kolme **staatilist** meetodit raamatute andmestiku analüüsimiseks.

**NB!** Kasuta ainult Java Stream API-t. Tsüklid (`for`, `while`, `do`) on keelatud - nende kasutamisel saad ülesande eest 0 punkti.

#### Book (record)

| Väli | Tüüp | Kirjeldus |
|:---|:---|:---|
| `title` | `String` | Raamatu pealkiri |
| `author` | `String` | Raamatu autor |
| `year` | `int` | Avaldamisaasta |
| `pages` | `int` | Lehekülgede arv |

#### Näidisandmestik

| title | author | year | pages |
|:---|:---|---:|---:|
| Book-A | John | 1932 | 311 |
| Book-B | Anna | 1945 | 112 |
| Book-C | Anna | 1949 | 328 |
| Book-D | Steve | 1980 | 365 |
| Book-E | Mary | 1980 | 256 |
| Book-F | Steve | 1994 | 429 |
| Book-G | Mary | 2001 | 224 |

#### `getRecentBooks(List<Book> books, int publishedSinceYear)`

Tagasta kõik raamatud, mis on avaldatud antud aastal või hiljem.
Pealkirjad sorteeritakse esmalt aasta järgi tõusvalt, seejärel tähestikuliselt.

* Tagasta `List<String>`.
* Kui sisendnimekiri on `null`, tagasta tühi list.
* Kui ühtegi raamatut ei vasta, tagasta tühi list.

| Sisend | Väljund |
|:---|:---|
| `getRecentBooks(books, 1990)` | `["Book-F", "Book-G"]` |
| `getRecentBooks(books, 1945)` | `["Book-B", "Book-C", "Book-D", "Book-E", "Book-F", "Book-G"]` |
| `getRecentBooks(books, 1980)` | `["Book-D", "Book-E", "Book-F", "Book-G"]` |
| `getRecentBooks(books, 2050)` | `[]` |
| `getRecentBooks(null, 1900)` | `[]` |

#### `getTotalPagesByAuthor(List<Book> books)`

Arvuta iga autori lehekülgede kogusumma üle kõikide raamatute.

* Tagasta `Map<String, Integer>`.
* Kui sisendnimekiri on `null`, tagasta tühi map.

| Sisend | Väljund |
|:---|:---|
| `getTotalPagesByAuthor(books)` | `{Steve=794, Mary=480, John=311, Anna=440}` |
| `getTotalPagesByAuthor(null)` | `{}` |

#### `getAuthorsWithMultipleBooks(List<Book> books)`

Tagasta kõik autorid, kellel on andmestikus **rohkem kui üks** raamat.
Nimed sorteeritakse tähestikuliselt.

* Tagasta `List<String>`.
* Kui sisendnimekiri on `null` või tühi, tagasta tühi list.
* Kui kõik autorid on ainult ühe raamatuga, tagasta tühi list.

| Sisend | Väljund |
|:---|:---|
| `getAuthorsWithMultipleBooks(books)` | `["Anna", "Mary", "Steve"]` |
| `getAuthorsWithMultipleBooks([("X", "Solo", 2000, 100)])` | `[]` |
| `getAuthorsWithMultipleBooks(null)` | `[]` |
| `getAuthorsWithMultipleBooks([])` | `[]` |

---

### 02 - BestPerCategory (75p)

Fail: `BestPerCategory.java`

**NB! Antud ülesande puhul vajab mall muutmist, et asjad korralikult töötaksid.**

Realiseeri geneeriline klass `BestPerCategory<K, V>`, mis saab konstruktoris kaks paralleelset
listi - kategooriad ja väärtused - ning pakub kolme päringumeetodit. Klassi konstruktor
ja sisemised väljad on juba mallis ette antud.

Mallis toodud meetodid **hetkel ei kompileeru**. Sinu ülesanne on:

1. Lisa ühele tüübiparameetrile piirang, mis võimaldab väärtusi omavahel võrrelda.
2. Realiseeri meetod `bestValues()`.
3. Realiseeri meetod `categoriesAtLeast(V limit)`.
4. Realiseeri meetod `getTopCategories(int n)`.

#### Meetod `bestValues`

Tagasta `Map`, kus iga kategooria on seostatud oma **kõrgeima** väärtusega.
Kategooriate järjekord peab vastama nende **esimesele esinemisele** sisendis.

* Kui listid on **erineva pikkusega**, tagasta tühi map.
* Tühja sisendi puhul tagasta tühi map.

| Sisend (categories, values) | `bestValues()` |
|:---|:---|
| `["math", "java", "math", "java", "english"]`, `[60, 75, 90, 70, 88]` | `{math=90, java=75, english=88}` |
| `["a", "a", "b", "b"]`, `["cat", "dog", "apple", "banana"]` | `{a=dog, b=banana}` |
| `["c", "b", "a", "c", "b"]`, `[1, 2, 3, 4, 5]` | `{c=4, b=5, a=3}` |
| `["a", "b", "c"]`, `[1, 2]` | `{}` |
| `[]`, `[]` | `{}` |

#### Meetod `categoriesAtLeast`

Tagasta kõik kategooriad, mille parim väärtus on **vähemalt** `limit` (kaasa arvatud).
Järjekord vastab kategooriate esimesele esinemisele.

| Sisend | `categoriesAtLeast(...)` |
|:---|:---|
| math=90, java=75, english=88 | `categoriesAtLeast(80)` → `["math", "english"]` |
| a=10, b=20, c=30 | `categoriesAtLeast(5)` → `["a", "b", "c"]` |
| a=1, b=2, c=3 | `categoriesAtLeast(100)` → `[]` |
| a=dog, b=banana | `categoriesAtLeast("car")` → `["a"]` |

#### Meetod `getTopCategories`

Tagasta **n** kõrgeima parima väärtusega kategooriat, järjestatuna väärtuse järgi **kahanevalt**.

* Kui `n` on 0 või negatiivne, tagasta tühi list.
* Kui `n` on suurem kui kategooriate arv, tagasta kõik kategooriad.
* Kui listid on erineva pikkusega, tagasta tühi list.

| Sisend | `getTopCategories(...)` |
|:---|:---|
| math=90, java=75, english=88 | `getTopCategories(2)` → `["math", "english"]` |
| a=10, b=30, c=20 | `getTopCategories(3)` → `["b", "c", "a"]` |
| a=5, b=3 | `getTopCategories(10)` → `["a", "b"]` |
| a=5, b=3 | `getTopCategories(0)` → `[]` |

---

### 03 - Space Drones (150p)

Realiseeri kosmosedroonide haldamise süsteem alampakis `ee.taltech.iti0202.exam.drones`.
Süsteem kasutab **Observer** disainimustrit ning **abstraktseid klasse** ja polümorfismi.

* **Mothership** (Subject) - emalaev, mis haldab ja saadab signaale droonidele.
* **Droonid** (Observers) - reageerivad emalaeva signaalidele ja täidavad erinevaid ülesandeid.

Koodi kasutamise demonstreerimiseks on kaasa antud `Main.java` fail.

#### DroneObserver (interface)

Liides droonidele, kes saavad signaale emalaevalt.

* `void onSignal(String signal)` - meetod signaali töötlemiseks.

#### Drone (abstract class)

Abstraktne baasklass kõigile droonidele. Implementeerib `DroneObserver` liidest.

**Konstruktor:** `Drone(String name, int batteryLevel)`
* Kui `name` on `null` või tühi/tühikutega, viska `IllegalArgumentException`.
* Kui `batteryLevel` on väljaspool vahemikku `[0, 100]`, viska `IllegalArgumentException`.

**Meetodid:**
* `String getName()` - tagastab drooni nime.
* `int getBatteryLevel()` - tagastab praeguse akutaseme.
* `void charge(int amount)` - laeb akut, kuid mitte üle 100. Kui `amount` on 0 või negatiivne, viska `IllegalArgumentException`.
* `abstract int getTaskCost()` - tagastab ülesande akukulu.
* `abstract String performTask()` - droon täidab oma põhiülesannet.
* `abstract String getType()` - tagastab drooni tüübi nimetuse.
* `String getLastReport()` - tagastab viimase staatusraporti (`null`, kui ühtegi pole tehtud).
* `boolean isDangerMode()` - tagastab, kas ohurežiim on aktiivne.

**Signaalide käitlemine (`onSignal`):**

| Signaal | Käitumine |
|:---|:---|
| `"CHARGE"` | Laeb akut 25 ühiku võrra (maksimaalselt 100). |
| `"STATUS"` | Salvestab staatusraporti formaadis: `"<Type> drone <name>: battery <level>%"` |
| `"DANGER"` | Lülitab ohurežiimi sisse/välja (toggle). |

Muud signaalid ignoreeritakse.

**`protected boolean useBattery(int amount)`** — abimeetod: kui akutase >= `amount`, vähendab akut ja tagastab `true`, muidu tagastab `false` ilma midagi muutmata.

#### ScoutDrone

Droon, mis skaneerib ümbrust.

* **Akukulu:** 10
* **Tüüp:** `"Scout"`
* `performTask()`:
  * Kui aku ei piisa: `"Not enough battery for scouting."`
  * Muidu: `"Scout drone <name> scanned the area."`
* `getLastReport()`:
  * Kui ohurežiim on aktiivne, tagastab `null` (ehk raadiovaikus, luurab vastast).
  * Muidu tagastab viimase staatusraporti nagu tavaliselt.

#### CargoDrone

Droon, mis toimetab varusid.

* **Akukulu:** 20
* **Tüüp:** `"Cargo"`
* `performTask()`:
  * Kui ohurežiim on aktiivne: `"Cargo drone <name> has returned to mothership."` (ei kuluta akut).
  * Kui akutasemest ei piisa: `"Not enough battery for cargo delivery."`
  * Muidu: `"Cargo drone <name> delivered supplies."`

#### RepairDrone

Remondidroon, mis parandab jaamaosasid.

* **Akukulu:** 15
* **Tüüp:** `"Repair"`
* `performTask()`:
  * Kui ohurežiim on aktiivne: `"Repair drone <name> is on standby."` (ei kuluta akut).
  * Kui akutasemest ei piisa: `"Not enough battery for repairs."`
  * Muidu: `"Repair drone <name> fixed the station module."`

#### Mothership

Emalaev, mis haldab droonide vaatlejate nimekirja ja saadab signaale.

* `void addObserver(DroneObserver observer)` - lisab vaatleja. Ignoreerib `null` ja duplikaate.
* `void removeObserver(DroneObserver observer)` - eemaldab vaatleja.
* `void sendSignal(String signal)` - saadab signaali kõigile registreeritud vaatlejatele.
* `int getObserverCount()` - tagastab registreeritud vaatlejate arvu.

#### Näited

```java
Mothership mothership = new Mothership();

Drone scout = new ScoutDrone("Vega", 50);
Drone cargo = new CargoDrone("Atlas", 10);
Drone repair = new RepairDrone("Nova", 70);

mothership.addObserver(scout);
mothership.addObserver(cargo);
mothership.addObserver(repair);

scout.performTask();   // "Scout drone Vega scanned the area." (battery: 40)
cargo.performTask();   // "Not enough battery for cargo delivery." (battery: 10)

mothership.sendSignal("CHARGE");  // kõik droonid saavad +25 akut
// scout: 65, cargo: 35, repair: 95

cargo.performTask();   // "Cargo drone Atlas delivered supplies." (battery: 15)

mothership.sendSignal("STATUS");
scout.getLastReport(); // "Scout drone Vega: battery 65%"
cargo.getLastReport(); // "Cargo drone Atlas: battery 15%"

mothership.sendSignal("DANGER");  // danger mode enabled
scout.getLastReport();            // null (radio silece)
cargo.performTask();              // "Cargo drone Atlas has returned to mothership."
repair.performTask();             // "Repair drone Nova is on standby."

mothership.sendSignal("DANGER");  // danger mode disabled
repair.performTask();             // "Repair drone Nova fixed the station module."
```

#### Droonide käitumise koondtabel

| Olukord | Droon | Tulemus                     | Selgitus |
|:---|:---|:----------------------------|:---|
| Normaalne (aku piisav) | Scout | `performTask()` skaneerib   | Aku väheneb 10 võrra |
| Normaalne (aku piisav) | Cargo | `performTask()` toimetab    | Aku väheneb 20 võrra |
| Normaalne (aku piisav) | Repair | `performTask()` parandab    | Aku väheneb 15 võrra |
| Aku ei piisa | Kõik | Tagastab veateate           | Akut ei kulutata |
| Ohurežiim (DANGER) | Scout | `getLastReport()` -> `null` | Raadiovaikus, aga `performTask` toimib tavaliselt |
| Ohurežiim (DANGER) | Cargo | Naaseb emalaeva juurde      | Akut ei kulutata |
| Ohurežiim (DANGER) | Repair | Ootab valmisolekus          | Akut ei kulutata |
