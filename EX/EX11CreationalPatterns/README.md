# EX11 - Creational Patterns

Ülesande kaust: `EX/EX11CreationalPatterns`     
Pakk: `ee.taltech.iti0202`

## Sissejuhatus

Selle nädala EX ülesanne keskendub kahele loovmustrile — _prototype_ ja _singleton_.
Mõlemad mustrid on realiseeritud ühtses mängumaailma domeenis.
Esmalt loome prototüübi mustri abil tegelaskujude kloonimise süsteemi ning seejärel kasutame _singleton_ mustrit mängumaailma haldamiseks, mis neid prototüüpe kasutab.

### Kasulikud lingid

- [Singleton](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/creational/singleton)
- [Prototype](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/creational/prototype)

## _Prototype_ muster

_Prototype_ mustri eesmärk on võimaldada objektide loomist olemasolevate objektide kopeerimise teel.
See on kasulik, kui objekti loomine on kulukas (näiteks andmebaasipäringud, failide lugemine) või kui objekti loomine nõuab keerukat seadistamist.
Prototüübi mustri abil saab luua mallid ning seejärel neid kloonida ja vajaduse korral kohandada, selle asemel et iga kord kogu objekt uuesti üles ehitada.

Samuti lahendab muster ka _shallow copy_ vs _deep copy_ probleemi.
Kui tavaliselt kasutatakse antud funktsionaalsuse saavutamiseks `Cloneable` liidest ja `clone()` meetodit, siis siin ülesandes loome ise `Prototype<T>` liidese.
Põhjuseid selleks on mitu:
- `Object.clone()` tagastab `Object` tüüpi, mis tähendab, et peame lõpuks tüübiteisendusega tegelema.
- Kui objekt kloonimist ei toeta, siis visatakse `CloneNotSupportedException`, mis on _checked_ erind.
- Vaikimisi teeb `clone()` meetod _shallow copy_ objektist ehk objektist tehakse koopia, aga sisu viitab mälus ikkagi originaalse objekti omadele.

Antud ülesandes kasutame _copy constructor_ mustrit koos kohandatud `Prototype<T>` liidesega, mis võimaldab tüübikindlat ja põhjalikku kopeerimist.
Kloonimisest ja sellega seonduvatest probleemidest saate huvi korral lähemalt lugeda raamatust "**Effective Java**" peatükk 3.13.

### Kovariantsed tagastustüübid (Covariant Return Types)

Tähtis Java omadus, mida selles ülesandes kasutame on kovariantsed tagastustüübid ehk tagastustüübi kitsendamine.
GameCharacter klassis on abstraktne meetod:
```java
public abstract GameCharacter clone();
```

Aga alamklassides (`Mage`, `Warrior`, `Archer`) peate te selle üle kirjutama kitsama tagastustüübiga:
```java
public class Mage extends GameCharacter {
    @Override
    public Mage clone() {  // Not GameCharacter, but Mage!
        return new Mage(this);
    }
}
```

### Ülesanne

Pakk: `ee.taltech.iti0202.prototype`

Teie ülesandeks on realiseerida _Prototype_ muster mängutegelaste süsteemi näitel.
Oletame, et meil on mängus vaja tekitada 20 samasugust taustategelast.
Selle asemel et kõik 20 tükki käsiti `new` konstruktori kaudu luua, saame tekitada ainult ühe ning teda šabloonina kasutada.

Teile on ette antud järgmised klassid:
- `Prototype<T>` - Liides, mis defineerib `clone()` meetodi.
- `GameCharacter` - Abstraktne baasklass mängutegelasele
- `Mage` - `GameCharacter`-i alamklass, mida saate näitena kasutada `Archer` ja `Warrior` lõpuni kirjutamiseks
- `Weapon` ja `Armor` ehk varustus, mida mängutegelane kanda saab

Kirjutage lõpuni klassi `GameCharacter` privaatne konstruktor.
See konstruktor on antud kontekstis _copy constructor_ ehk see peaks tagama meile, et koopia mida tehakse on _deep copy_, mitte _shallow copy_.

Kirjutage lõpuni klassid `Archer` ja `Warrior`:
- Tehke valmis mõlema klassi privaatne _copy constructor_.
- Tehke valmis mõlema klassi `clone()` meetodid
  Klass `Mage` on teie eest valmis tehtud. Uurige kuidas seal klassis need tehtud on.

Kirjutage lõpuni klass `CharacterRegistry`:
- Klassis on `Map<String, GameCharacter>`, mille eesmärk on salvestada loodud prototüüpe hõlpsaks edasikasutamiseks.
- Kirjutage lõpuni järgmised meetodid:
    - registerPrototype(String key, GameCharacter prototype) - registreerib prototüübi
    - createCharacter(String key) - kloonib prototüübi ning tagastab koopia
    - hasPrototype(String key) - kontrollib, kas prototüüp on registreeritud
    - removePrototype(String key) - eemaldab prototüübi registrist
    - getRegisteredKeys() - tagastab kõik registreeritud võtmed massiivina
    - clear() - puhastab kõik prototüübid registrist

## _Singleton_ muster

Pakk: `ee.taltech.iti0202.gameworld`

Singleton mustri eesmärk on tagada, et ühest klassist luuakse rakenduse töö ajal ainult üks instants ning sellele on võimalik globaalselt ligi pääseda.
See muster on kasulik, kui mingi ressurss või teenus peab olema keskne ja ühtselt hallatav (näiteks logihaldur, konfiguratsioonihaldur).
Singleton mustri miinusteks on omakorda raskem koodi testimine ja laiendamine, kuna ta tekitab globaalse oleku ja peidab ära sõltuvused, mis vähendavad süsteemi paindlikkust.

Selle ülesande raames realiseerime mängumaailma (`GameWorld`), mis haldab aktiivseid tegelasi.
Mängumaailm kasutab eelmises osas loodud `CharacterRegistry` klassi tegelaste kloonimiseks - uued tegelased luuakse olemasolevaid prototüüpe kloonides.

### Olemasolevad klassid

Teile on ette antud liides `GameWorld`, mis defineerib mängumaailma lepingu:
- `spawnCharacter(String prototypeKey)` - kloonib prototüübi registrist ja lisab maailma. Tagastab `null`, kui maailm on täis (`MAX_CHARACTERS`).
- `removeCharacter(String name)` - eemaldab tegelase nime järgi.
- `getActiveCharacterCount()` - tagastab aktiivsete tegelaste arvu.
- `getActiveCharacters()` - tagastab aktiivsete tegelaste koopia.
- `getCharacterRegistry()` - tagastab tegelaste registri.

### Ülesanne

Teie ülesandeks on realiseerida kaks _singleton_'i implementatsiooni.

#### `LazyGameWorld`

Pakk: `ee.taltech.iti0202.gameworld.implementation`

See klass implementeerib `GameWorld` liidest ning kasutab _lazy initialization_ mustrit.
- Privaatne konstruktor, mis loob `CharacterRegistry` ning registreerib vaikimisi prototüübid:
  - `"warrior"` -> `new Warrior("Warrior", 1)`
  - `"mage"` -> `new Mage("Mage", 1)`
  - `"archer"` -> `new Archer("Archer", 1)`
- Staatiline väli `instance`
- Meetod `getInstance()` — loob instantsi esimesel kutsel

Samuti tuleb implementeerida kõik `GameWorld` liidese meetodid:
- `spawnCharacter(String prototypeKey)` - kontrollib, kas maailm on täis. Kui ei, kloonib prototüübi registrist (`registry.createCharacter(key)`) ning lisab aktiivsesse nimekirja.
- `removeCharacter(String name)` - otsib tegelase nime järgi ning eemaldab.
- Ülejäänud meetodid on triviaalsed (_getter_'id).

#### `EnumGameWorld`

Pakk: `ee.taltech.iti0202.gameworld.implementation`

Kuna enum'i puhul `extends` märksõna ei saa kasutada, aga `implements`-i saab, siis tuleb teil selle puhul implementeerida `GameWorld` liides ning meetodid ise kirjutada (ehk `LazyGameWorld`'ist _copy-paste_ teha).
Antud võtet tutvustame selleks, et tutvuda rohkem Java enum'ite võimalustega ning näidata, et _singleton_'ide loomiseks on rohkem kui üks viis.

### `GameWorldClient`

Pakk: `ee.taltech.iti0202.gameworld`

Kirjutage lõpuni klass `GameWorldClient`, mis kasutab `LazyGameWorld` _singleton_'i tegelaste loomiseks ja eemaldamiseks.

Samuti tuleb siin kasutada Javasse sisse ehitatud [Logger](https://docs.oracle.com/en/java/javase/25/docs/api/java.logging/java/util/logging/Logger.html) klassi, mis on ka omakorda _singleton_.
Logger peab logima järgnevaid sõnumeid:

Meetod `spawnAndLog(String prototypeKey)`:
- `"FAILED to spawn character. World is full."` (WARNING) - juhul kui maailm on täis.
- `"SPAWNED {type} '{name}' into the world"` (INFO) - peale edukat tegelase loomist. Nt: `"SPAWNED Warrior 'Warrior' into the world"`.

Meetod `removeAndLog(String name)`:
- `"REMOVED '{name}' from the world"` (INFO) - peale edukat eemaldamist.
- `"Character '{name}' not found in the world."` (WARNING) - juhul kui tegelast ei leitud.

Kui on huvi, siis on soovituslik ette võtta "**Effective Java**" raamat J. Bloch poolt ning sealt lugeda läbi peatükk 2.3.
