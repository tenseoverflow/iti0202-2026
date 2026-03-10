# PR06 - Generics

Ülesande kaust: `PR/PR06Generics`   
Pakk: `ee.taltech.iti0202.generics`

## Kasulikud lingid

- [Geneerilised tüübid (generics)](https://javadoc.pages.taltech.ee/v2/category/geneerilised-tüübid-generics)
    - [Sissejuhatus geneerilistesse tüüpidesse](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/introduction)
    - [Geneerilised klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/generic-classes)
    - [Tüübiparameetri piirangud](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/bounded-type-parameters)
    - [Wildcards](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/wildcards)
- [var - tüübi tuletamine](https://javadoc.pages.taltech.ee/v2/materials/oop/var)

## Sissejuhatus

Selles ülesandes tutvume Java geneerikutega (*generics*).
Te olete kindlasti oma koodis neid juba kasutanud. Proovime siinse ülesandega natuke avada tausta, mismoodi need asjad toimivad.

Alustame näitest. Me tahame luua objekti, mille sees saab hoida mingid väärtust (objekti). Meil tekib kohe küsimus, et milliseid väärtusi (objekte) me seal hoida soovime. Kui oleme aru saanud, et Javas kõik klassid laiendavad üldist klassi `Object`, siis võime otsustada lahendada olukorra nii:

```java
public record Box(Object object) {
}
```

ehk sama asi lahti kirjutatuna:
```java
public class Box {
    private final Object object;

    public Box(Object object) {
        this.object = object;
    }

    //Getter
    public Object object() {
        return object;
    }
}
```

Kui meil on näiteks looma klass (`Animal`):
```java
public class Animal {
    public void eat() {
        System.out.println("eat");
    }
}
```

saaksime luua uue "kasti" järgnevalt:

```java
Animal animal = new Animal();
Box box = new Box(animal);
```
Meil on kast, selle sisse panime looma objekti.

Aga nüüd tahaks sealt kastist objekti võtta ja sellega midagi teha. Kuna `object()` meetod tagastab `Object` tüüpi objekti, peame teisendama:

```java
((Animal)box.object()).eat();
```

See pole väga mugav ning võib tekitada erinevaid vigu (mida tugeva tüübi korral kompileerimine saaks juba vältida).

Üks variant, et me teeme eraldi `AnimalBox`, ja seal oleks meetod `public Animal getAnimal()`. Aga mis siis, kui me tahaksime kastis hoida autot või arve või sõne? Me peaks selliselt iga erineva andmetüübi jaoks erineva kasti tegema. Aga õnneks Javas on selle jaoks lahendus olema - geneerikud.

Toome nüüd sama näite, kus loome kasti, aga geneerilise andmetüübiga:

```java
public record GenericsBox<T>(T t) {
}
```

ehk lahti kirjutatuna nii:
```java
public class GenericsBox<T> {
    private final T t;

    public GenericsBox(T t) {
        this.t = t;
    }

    //Getter
    public T t() {
        return t;
    }
}
```

Klassi deklaratsioonis on klassi nime järgi "nokkade" (`<` ja `>`) vahel `T`. See tähistab andmetüüpi. Aga kuna seda andmetüüpi ei ole teada, siis tähistatakse see tähega `T` (võib ka muu täht olla). See tüüp tuleb arendajal endal määrata, kui ta hakkab kasutama `GenericsBox` klassi. Äkki tuleb tuttav ette `List<Integer>`? Selles näites T = `Integer`.

Nüüd kogu klassi ulatuses `T` tähistab seda sama tüüpi (klassi). Justkui `T` asemele võib mõelda konkreetse tüübi, näiteks `String`.

Selle geneerilise kasti kasutamise koodinäide:

```java
GenericsBox<Animal> animalBox = new GenericsBox<>(animal);
animalBox.t().eat();
```
Nagu näha, kuna me lõime andmetüübi juba `Animal` tüübiga, siis `get()` meetod tagastab täpselt sama andmetüübi ning me ei pea enam teisendama hakkama, vaid saame kohe `eat()` meetodi välja kutsuda. Samamoodi tekib sellise koodi kasutamisel vähem vigu jooksutamise ajal (osa vigu selgub juba kompileerimisel).

## Ülesanne

Ülesandeks on luua klass `Hash2Map`, mille mõte on see, et saaks n-ö kahemõõtmelist map'i hoida, kasutades Java sisse ehitatud Map-e.

Nõuded meetoditele:

- `void put(x, y, z)` - lisab võtmed ja väärtuse.
- `getKeys()` - tagastab kõige esimese taseme võtmed `Set`-ina (järjekord pole tähtis); Kui ühtegi elementi pole, tagastab tühja Seti.
- `getKeys(key)` - tagastab kõik teise taseme võtmed `Set`-ina vastavalt ette antud võtmele. Ehk näites esimese taseme väärtus määrab ära riigi, siis see meetod tagastab kõik selle riigi nimed. Kui sellist võtit ei leidu, tagastab tühja `Set`-i.
- `get(x, y)` - tagastab väärtuse vastavalt esimese ja teise taseme võtmele. Näites riigi nime ja inimese nime järgi nende koguse. Kui sellist võtit pole (kas x või y), tagastab `null`.
- `getMap(x)` - tagastab teise taseme mapi. Näites tagastab vastavalt riigi nimele nimede-koguste mapi. Kui sellist võtit pole, tagastab tühja mapi.
- `getAllValues()` - tagastab listi kõikidest väärtustest (kordused jäävad sisse), järjekord pole oluline. Kui ühtegi elementi pole, tagastab tühja listi.
- `merge(...)` - liidab ühe või mitu teist `Hash2Map`i sellesse mappi. Kui esimese ja teise taseme võtmed kattuvad, siis olemasolev väärtus asendatakse uue väärtusega.
- `countAllEntries(h2m)` - tagastab mitu väärtust on kõigis teise taseme mapides kokku.
- `countValuesOfType(h2m, clazz)` - tagastab mitu väärtust on kõigis teise taseme mapides kindla tüübiga kokku.