# HashCode

Ülesande kaust: `MX/MXHashCode`   
Ülesande mall on leitav
siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/MX/MXHashCode)   
Pakk: `ee.taltech.iti0202.hashcode`

## Sissejuhatus

Selles ülesandes tutvume `equals` ja `hashCode` meetoditega. `equals` ja `hashCode` on kaks meetodit, mis on omavahel
tihedalt seotud, ning seetõttu räägitakse neist tihti koos. Equals meetodit kasutatakse kahe objekti sisuliseks
võrdlemiseks ning hashCode arvutab objekti andmete põhjal räsiväärtuse, mida kasutatakse näiteks HashSetis või HashMapis
objektide paigutamiseks ja kiireks leidmiseks.

## Kasulikud lingid

- [Equal ja hashCode](https://javadoc.pages.taltech.ee/v2/materials/oop/method-override#equals-meetod)
- [Meetodite ülekirjutamine](https://javadoc.pages.taltech.ee/v2/materials/oop/method-override)
- [Map ehk kujutis](https://javadoc.pages.taltech.ee/v2/materials/datastructures/maps)

### Meetodite realiseerimisel hoia meeles:

| definitsioon   | seletus                                                                                                              |
|----------------|----------------------------------------------------------------------------------------------------------------------|
| reflektiivsus  | `equals()` puhul peab objekt iseendaga olema võrdne (`obj.equals(obj) == true`)                                      |
| sümmeetrilisus | `x.equals(y) == y.equals(x)`                                                                                         |
| transitiivsus  | if `x.equals(y)` and `y.equals(z)` then `x.equals(z)`                                                                |
| järjepidevus   | `equals()` ja `hashCode()` väärtused tohivad muutuda ainult juhul, kui üks neis kontrollitavatest väärtustest muutub |
|                | objektid, mis on võrdsed (`equals()` meetodi järgi), peavad tagastama sama räsikoodi.                                |
| kollisioonid   | mittevõrdsed objektid võivad tagastada sama räsikoodi.                                                               |

Erilist tähelepanu tuleks pöörata `hashCode()` meetodile, sest selle realiseerimisel rikutakse sageli ülaltoodud
reegleid.
<br/><br/>

## Ülesanne

### Klass `Point`

Realiseerige Klass ``Point`` nii, et see toetaks objektide võrdlemist ja töötaks korrektselt `HashSet`-i kasutades:

- `boolean equals(Object o)` - Võimaldab võrrelda Point objekte x ja y väärtuste alusel.

- `int hashCode()` - Tagasta räsi väärtus x ja y põhjal.

### Klass `Person`

Tuleb luua klass `Person`, mida saab kasutada telefoniraamatu jaoks `Map<Person, Integer> numbers = new HashMap<>();`

Selleks, et tagada HashMap'i korrektne toimimine, peavad nii `equals()` kui ka `hashCode()` olema implementeeritud.
Antud ülesandes lihtsustame telefoniraamatu ülesehitust (alati ei pea täpselt 100% kattuv vaste olema), seega täpsustame
siinkohal reeglid:

- Keskmise nime puudumine ei mõjuta objektide võrdsust, ühel objektil on nimeks `Ago CoolGuy Luberg` ja teisel
  `Ago Luberg` (keskmine nimi on tühi `""`)
- Eesnimi võib esineda ka eesnime tähena, objektid on võrdsed ka juhul kui ühel objektil on eesnimeks `Ago` ja teisel
  vaid selle esimene täht `A`
- Vanust arvestatakse kümneaastase sammuna, vanused 20, 21, .. 29 on kõik võrdsed, 29 ja 30 on aga erinevad.

### Sisendi puhul on garanteeritud:

- eesnimi ja perenimi on alati sõned, millel on vähemalt 1 täht
- keskmine nimi on alati sõne, mis võib olla ka tühisõne
- vanus on alati täisarv vahemikus 0 kuni 99 (kaasa arvatud)
  <br/><br/>

## Näited

Loome klassi `Point`, mis kujutab punkti tasandil (x- ja y-koordinaadiga). Klassi konstruktor on `Point(int x, int y)`.
Oletame, et meil on list punktidega, kuhu me ei taha lisada korduvaid elemente.
Punkt `(1, 2)` on sama sõltumata sellest, kas tegemist on sama või erineva objektiga (kus x ja y väärtused on samad).

#### Seega, kui meil on järgnev kood:

```java
List<Point> selectedPoints = new ArrayList<>();
for (Point p : points) {
    if (!selectedPoints.contains(p)) {
        selectedPoints.add(p);
    }
}
```

<br/><br/>

#### `contains()` meetodi seletus Javadoc'is

```
Returns true if this list contains the specified element. 
More formally, returns true if and only if this list contains 
at least one element e such that Objects.equals(o, e).
```

Definitsioonist lähtuvalt teame, et `contains()` meetod kasutab `equals()` meetodit.
<br/><br/>

#### Punktide kattuvuse kontrolliks (punktide koordinaadid on võrdsed), kirjutame järgmise koodi:

```java
public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        //  kas parameetriga kaasa antud objekt, on täpselt sama (viitab mälus samma kohta), mis esimene objekt.
        if (this == o) return true;
        // kas etteantud parameeter eksisteerib või saadud objekti klass ei ole sama mis antud objektil (`Point`).
        if (o == null || getClass() != o.getClass()) return false;
        // etteantud objekt teisendatakse (cast) `Point` objektiks.
        Point point = (Point) o;
        // kontroll, kas x ja y väärtused on võrdsed.
        return x == point.x && y == point.y; 
    }
}
```

<br/><br/>

#### Meie eelnev koodinäide toimib samade väärtustega punktide välja filtreerimiseks.*

```java
Point p1 = new Point(1, 2);
Point p2 = new Point(1, 3);
Point p3 = new Point(1, 2);
List<Point> points = List.of(p1, p2, p3);

List<Point> selectedPoints = new ArrayList<>();
for (Point p : points) {
    if (!selectedPoints.contains(p)) {
        selectedPoints.add(p);
    }
}
System.out.println(selectedPoints);
```

<br/><br/>

#### Annab tulemuseks (toString() meetod on realiseeritud vastavalt):

```
[Point{x=1, y=2}, Point{x=1, y=3}]
```

<br/><br/>

#### Lisades järgmise koodi:

```java
Set<Point> pointSet = new HashSet<>();
for (Point p : points) {
    pointSet.add(p);
}
System.out.println(pointSet);
```

<br/><br/>

#### Saame tulemuseks:

```
[Point{x=1, y=3}, Point{x=1, y=2}, Point{x=1, y=2}]
```

Saadud tulemus ei ole meile sobival kujul, selleks et seda õigele kujule saada, realiseerime `hashCode()` meetodi.
IntelliJ oskab seda ise genereerida, selleks tuleb valida menüüst Code -> Generate -> equals() and hashCode() või
vajutada
_Alt_ + _insert_.

### Ülesande mall

Ülesande malli leiate selle lehe algusest.