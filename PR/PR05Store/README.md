# PR05 - Store

Ülesande kaust: `PR/PR05Store`        
Pakk: `ee.taltech.iti0202.store`

## Kasulikud lingid

- [Abstraktsioon](https://javadoc.pages.taltech.ee/v2/category/abstraktsioon)
    - [Sissejuhatus abstraktsiooni](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/introduction)
    - [Abstraktsed klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/abstract-classes)
    - [Liidesed](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/interfaces)
    - [Abstraktne klass vs liides](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/abstract-vs-interface)

## Esimese ülesande sissejuhatus

Siin ülesandes harjutame liidese kasutamist. Te peate realiseerima loomapoe (`AnimalStore`) klassis ühe meetodi:
`getAnimals`.
Loomapood selles ülesandes tähendab rohkem "vahendajat", kes vahendab loomi mingist loomade kogumist. Loomapood võtab
loomad omakorda järgmisest kohast: `AnimalProvider` tüüpi objektist.

Ehk siis võib mõelda nii, et `AnimalStore` ei tea täpselt, mis loomad on olemas. Kui pood saab mingi tellimuse või
päringu (nt klient küsib, kas on olemas poes siniseid siile?), siis selle asemel, et sellele ise kohe vastata, suunab ta
päringu edasi `AnimalProvider`-ile, kes siis tagastab relevantsed andmed, mille põhjal pood saab küsimusele vastata.

Antud ülesandes teie ei pea `AnimalProvider`'i pärast muretsema. Selle koodi kirjutab valmis üks teine firma (ehk siis
see osapool, kes reaalselt neid loomi jagab).
Teie peate realiseerima `AnimalStore` koodi. Aga kuna te peate andmeid saama teise firma programmist, siis on teile
antud liides.

## Liides

Liideses ei ole meetodite sisu defineeritud, aga liides kirjeldab, millised meetodid peavad kindlasti olemas olema igal
seda liidest implementeerival klassil (meetodite nimed, mida tagastavad, parameetrid). Kuidas see klass, mis antud
liidest implementeerib, realiseeritud on, ei ole hetkel teie jaoks oluline. Oluline on see, et te teate, millised teile
vajalikud meetodid on seal kindlasti olemas (hetkel `provide`), mis on nende parameetrid ja mida nad tagastavad.

### AnimalProvider

Pakk: `ee.taltech.iti0202.store.animalprovider`

`AnimalProvider` on selle ülesande jaoks ette antud liides, palun tutvuge sellega.
Selles liideses on defineeritud ainult üks meetod - `List<Animal> provide(Animal.Type type)`.
Lühidalt (täpsem kirjeldus leitav mallis), antud meetod tagastab nimekirja loomadest, kes on ette antud tüüpi.

**Teadmiseks:** Liidest saab kasutada selliselt, et loote klassi, mis implementeerib (`implements`) seda liidest,
näiteks:

```java
public class TestAnimalProvider implements AnimalProvider {
    // ...
}
```

Kuna liideses on kirjeldatud meetod `provide`, siis iga liidest implementeeriv klass peab selle meetodi realiseerima:

```java
public class TestAnimalProvider implements AnimalProvider {

    @Override
    public List<Animal> provide(final Animal.Type type) {
        // code here
    }
}
```

Teises ülesandes räägime sellest, kuidas luua `Provider`-i tüüp.

## Esimese ülesande kirjeldus - AnimalStore

Pakk: `ee.taltech.iti0202.store.store`

Teie ülesandeks on kirjutada klassi `AnimalStore` sisu, mis kasutab liidese `AnimalProvider` tüüpi objekti.
Loomapoele saab esitada loomade päringu tüübi ja värvi järgi (`getAnimals`). Pood tagastab järjendi loomadest,
mis vastavad päringule.

Tulemuses peab olema etteantud arv `count` loomi. Kui poes määratud `AnimalProvider` annab ühe `provide()`
päringuga vähem elemente, tuleb teha uus päring.
Kui päring annab tühja tulemuse, siis edasi pole mõtet küsida - järelikult pole loomi enam võtta. Sellisel juhul võibki
`getAnimals()` meetod tagastada vähem elemente kui küsitud oli.
Kui aga `provide()` annab rohkem elemente, tuleb tagastada siiski ainult `count` kogus loomi selles järjekorras, mis
need `provide()` meetodist tulid.

**Tulemuses peavad kõik loomad olema unikaalsed** (st. sama objekti / instantsi ei tohi olla mitu). `AnimalProvider`
võib tagastada korduvaid elemente - teie pood seda teha ei tohi.

Klassis `Animal` olev enum `Type` on vajalik päringute tegemiseks `AnimalStore`-is ja `AnimalProvider`-is.

#### Täiendavad klassid:

Klasside pakkidesse asetamisel lähtuge package päisest (nt: `package ee.taltech.iti0202.store;`).

### Animal

Pakk: `ee.taltech.iti0202.store.animal`

`Animal` klass tähistab ühte looma. Tegemist on abstraktse klassiga,
vt: [Abstraktsed klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/abstract-classes).        
Abstraktset klassist endast objekti luua ei saa, kuid me kasutame seda selleks, et luua alamklasse jagatud loogikaga.
Alamklassideks on:

- `Hirola`
- `Tarantula`
- `Wombat`

Nii `Animal` klass kui ka alamklassid on juba valmis tehtud.

## Vihjed

Kuigi ülesanne lahendub nii, et te ei loo ühtegi `AnimalProvider` liidest implementeerivat klassi,
siis testimiseks oleks mõistlik siiski üks kirjutada, mis tagastab kasvõi ühte tüüpi loomi. Sellega saate siis katsetada
oma koodi.

Näiteks teete nii:

```java
package ee.taltech.iti0202.store.animalprovider;

import ee.taltech.iti0202.store.animal.Animal;

import java.util.List;

public class TestAnimalProvider implements AnimalProvider {
    @Override
    public List<Animal> provide(final Animal.Type type) {
        // here some code
    }
}
```

Ja seejärel:

```java
package ee.taltech.iti0202.store;

import ee.taltech.iti0202.store.animal.Animal;
import ee.taltech.iti0202.store.animalprovider.TestAnimalProvider;
import ee.taltech.iti0202.store.store.AnimalStore;

public class ee.taltech.iti0202.exam.Main {
    public static void main(final String[] args) {
        final AnimalStore store = new AnimalStore(new TestAnimalProvider());
        System.out.println(store.getAnimals(Animal.Type.WOMBAT, "red", 10));

        // more tests here
    }
}

```

Ja saate proovida erinevate looma tüüpide, värvuste ja kogustega.

## Viiteid

Lisalugemist: https://stackoverflow.com/questions/130794/what-is-dependency-injection/130862#130862

Tegemist on sellise tehnikaga nagu *dependency injection*. Ehk siis `AnimalStore` sõltub `AnimalProvider` objektist.
See sõltuvus antakse kaasa `AnimalStore` konstruktorisse.

## Teise ülesanne - BuggyAnimalProvider

Pakk: `ee.taltech.iti0202.store.animalprovider`

Nüüd on aga vaja implementeerida üks `AnimalProvider` tüübi klass. Selleks on `BuggyAnimalProvider`.

`provide()` meetod peab tagastama ainult antud `Animal.Type` tüübi objekte.

Meetod on veidi katki. Iga väljakutse tagastab rohkem loomi, kui tegelikult on olemas. Ekstra loomade arv on suvaline,
aga alati jääb 1 ja 5 vahele (mõlemad otsad kaasaarvatud). Need ekstra loomad tulevad listi algusest. Selline käitumine
meenutab _Circular Linked List_-i.

Sellel `Provider`-il on limiit, mitu korda teda saab välja kutsuda ühe `Animal` tüübiga. See limiit on 3. See tähendab,
et ta töötab nii, nagu on üleval kirjeldatud 3 esimest korda ühe `Animal` tüübiga, pärast seda aga tagastab alati tühja
listi, kui kasutatakse sama `Animal` tüüpi.
