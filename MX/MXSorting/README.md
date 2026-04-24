# MX - Sorting

Ülesande kaust `MX/MXSorting`

Ülesande mall on leitav siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/LX/LXSorting)

Asukoht: `ee.taltech.iti0202.sorting`

Ülesande põhimõtteks on `compareTo` meetodi tegemine, et järjestada objekte nagu soovitakse.

## Sissejuhatus
Kogumite sorteerimisel on vaja selgeks teha, milline objekt tuleb teise järel. Selle ülesande eesmärk on määrata objektidele kindel järjestus, kasutades Java `Comparable` liidest ja `Comparator` objekti.

Klassis `School` tuleb defineerida, kuidas kahte objekti omavahel võrrelda. Järjestus ei põhine ainult ühel tunnusel, vaid mitmel tingimusel, näiteks kooli tüübil, õpilaste arvul ja asukohal. Kui ühe tingimuse alusel on objektid võrdsed, liigutakse edasi järgmise kriteeriumi juurde.

Lisaks käsitletakse ka `Comparator` kasutamist, mis võimaldab vajadusel luua alternatiivseid sorteerimisreegleid ja annab rohkem paindlikkust objektide järjestamisel.

## Kasulikud lingid
- [Comparable](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/comparable)
- [Comparator](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/comparator)
- [List ehk järjend](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists)
- [Konstruktorid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/constructors)
- [Super](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/super-keyword)
- [Alamklass](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/subclass)
- [Record klass](https://javadoc.pages.taltech.ee/v2/materials/oop/records)
- [Erindid](https://javadoc.pages.taltech.ee/v2/materials/exceptions/introduction)

## Ülesanne
Kujuta ette, et arendad infosüsteemi, mis haldab erinevaid koole ja nende andmeid. Süsteemi eesmärk on võimaldada koolide lisamist, nende kohta info talletamist ning koolide omavahelist võrdlemist ja järjestamist.

Süsteemis on eri tüüpi koole, millel on erinev prioriteet ja omadused. Näiteks ülikoolid on kõrgema prioriteediga kui põhikoolid ning põhikoolid omakorda kõrgema prioriteediga kui algkoolid. Lisaks kooli tüübile mõjutavad järjestust ka muud omadused, näiteks õpilaste arv ja kooli asukoht.

Üheks oluliseks ülesandeks on määrata koolidele loomulik järjestus. Selleks tuleb realiseerida `Comparable` liides ja kirjutada korrektne `compareTo` meetod, mis võimaldab kahte `School` objekti omavahel võrrelda.

Järjestamine peab toimuma mitme kriteeriumi alusel ning kui ühe kriteeriumi põhjal on koolid võrdsed, tuleb edasi liikuda järgmise võrdluse juurde.

## Record `Location`

Asukoht: `ee.taltech.iti0202.sorting.location`

`Location` hoiab infot riigi ja linna kohta.

## Record `Student`

Asukoht: `ee.taltech.iti0202.sorting.student`

`Student` klass esindab ühte õpilast ning hoiab infot tema nime kohta. Nimi ei tohi olla `null` ega tühi ning hinne 
peab jääma vahemikku 0 kuni 5. Vigase sisendi korral tuleb visata ` IllegalArgumentException`.

## Klass `School`

Asukoht: `ee.taltech.iti0202.sorting.schools`

`School` klassil on staatiline muutuja, mis hoiab listi koolidest. Koolid lisatakse sinna listi kohe loomisel.
Koolil on veel nimekiri kõikidest õpilastest, kes seal koolis on. Koolil on nimi ja asukoht `Location` klassiga.
Sellel klassil on ka alamklassid `University`, `SecondarySchool` ja `PrimarySchool`, mida näete peale selle klassi osa.


- `protected School(String name, Location location)` - konstruktor. Parameetriteks kooli nimi ja asukoht. Kooli loomisel peab selle lisama koolide nimekirja.
- `public void addStudent(Student student)` - meetod õpilaste lisamiseks kooli. Õpilast ei saa lisada kooli, kui ta juba on seal koolis.
Õpilane ei saa olla `null`, vigase sisendi korral tuleb visata `IllegalArgumentException`.
- `public String getName()` - tagastab kooli nime.
- `public Location getLocation()` - tagastab kooli asukoha.
- `public List<Student> getStudents()` tagastab nimekirja õpilastest koolis.


- Comparable `compareTo(School o)` meetod on klassi põhine, mis määrab, kuidas School objektid omavahel vaikimisi võrreldakse. 
See tähendab, et võrdlusloogika on defineeritud klassi enda sees ning seda kasutatakse näiteks siis, kui järjendit sorteeritakse ilma `comparator`’ita. 
Võrdlemine toimub järgmiste reeglite järgi:
 - 1. `University` on kõrgeima prioriteediga, seejärel `SecondarySchool` ning kolmandana `PrimarySchool` (`University`>`SecondarySchool`>`PrimarySchool`)
 - 2. Kui klassid on samad, on kõrgema pririteediga kool, kus on rohkem õpilasi.
 - 3. Kui õpilaste arv on sama, siis võrreldakse asukoha riigi nime järgi tähestikuliselt.
 - 4. Kui riigi nimed on samad, võrreldakse asukoha linna nime järgi tähestikuliselt.
 - 5. Viimasena võrreldakse kooli nime järgi tähestikuliselt.


- Comparator `Comparator<School> SCHOOL_COMPARATOR` meetod, on objekti põhine võrdlusstrateegia, mis on eraldi objektina 
defineeritud ning mida saab vajadusel sorteerimisel kaasa anda. 
See ei määra klassi loomulikku järjestust, vaid võimaldab koolide võrdlemist konkreetse loogika alusel väljastpoolt klassi.
`Comparator` sorteerib koole sama loogika alusel nagu meetod `compareTo` ehk tüübi prioriteedi, õpilaste arvu, riigi, 
linna ja kooli nime järgi.


- `Comparator<School> GRADE_FULL_COMPARATOR` määrab koolide järjestuse, võttes arvesse kõiki õpilaste hinnetega seotud näitajaid. 
Võrdlemine toimub järgmiste reeglite järgi:
- 1. `University` on kõrgeima prioriteediga, seejärel `SecondarySchool` ning kolmandana `PrimarySchool` (`University`>`SecondarySchool`>`PrimarySchool`)
- 2. Kui klassid on samad, on kõrgema pririteediga kool, kus mediaan on kõrgem.
- 3. Kui kooli mediaan on sama, siis võrreldakse õpilaste keskmise järgi, kõrgem eespool.
- 4. Kui kooli keskmised on samad, võrreldakse kooli parima hinde järgi.
- 5. Viimasena võrreldakse kooli nime järgi tähestikuliselt.


- `Comparator<School> SCHOOL_NAME_COMPARATOR` sorteerib koole ainult nime järgi tähestikuliselt.
- `Comparator<School> MEDIAN_GRADE_COMPARATOR` sorteerib koole mediaani alusel kahanevas järjekorras.
- `Comparator<School> BEST_STUDENT_COMPARATOR` sorteerib koole parima hinde alusel kahanevas järjekorras.
- `Comparator<School> BY_AVERAGE_GRADE` sorteerib koole keskmise hinde alusel kahanevas järjekorras.

- `public static void addSchool(School school)` - meetod kooli lisamiseks koolide nimekirja. Kooli ei saa lisada kui kool juba on koolide nimekirjas.
- `public static void clearSchools()` - meetod koolide nimekirja tühjendamiseks.
- `public static List<School> getSchools()` - meetod koolide nimekirja tagastamiseks sorteeritult.

## Alamklass `University`

Pakk: `ee.taltech.iti0202.sorting.schools`

`School` klassi alamklass.

## Alamklass `SecondarySchool`

Pakk: `ee.taltech.iti0202.sorting.schools`

`School` klassi alamklass.

## Alamklass `PrimarySchool`

Pakk: `ee.taltech.iti0202.sorting.schools`

`School` klassi alamkass.

## Mall
Ülesande malli leiate selle lehe algusest.