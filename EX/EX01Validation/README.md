# EX01 - Validation

Ülesande kaust: `EX/EX01Validation`   
Ülesande mall on leitav
siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/EX/EX01Validation)   
Pakk: `ee.taltech.iti0202.validation`

## Sissejuhatus

Ülesande lahendamiseks on soovituslik võtta ette aines ``ITI0102 - Programmeerimise algkursus`` analoogselt tehtud
ülesanne (EX03 - Validation).
Eesmärk on tekitada nii-öelda võrdlusmoment Pythoni ja Java vahel.

Keelatud on kasutada java.util.* teeke ning StringBuilder/Buffer klasse.

## Kasulikud lingid

- [Andmetüübid](https://javadoc.pages.taltech.ee/v2/category/andmetüübid-ja-operaatorid)
- Sõne:
    - [Python ja Java võrdlus](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/string)
    - [Sõne Javas](https://javadoc.pages.taltech.ee/v2/materials/java-intro/types/string_char_types)
    - [Sõne klassist ning meetodid](https://docs.oracle.com/en/java/javase/25/docs//api/java.base/java/lang/String.html)
- Muutuja:
    - [Python ja Java võrdlus](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/variable-and-primitive)
    - [Muutuja Javas](https://javadoc.pages.taltech.ee/v2/materials/java-intro/variables)
- Meetod:
    - [Python ja Java võrdlus](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/oop-method)
    - [Meetod Javas](https://javadoc.pages.taltech.ee/v2/category/meetod)
- Tingimuslause:
    - [Python ja Java võrdlus](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/if-statement)
    - [Tingimuslause Javas](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/if-statement)
- Tsükkel:
    - [Python ja Java võrdlus](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/loops)
    - [for-tsükkel](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/for-loop)
    - [while-tsükkel](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/while-loop)
    - [forEach](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/for-loop#for-each-tsükkel)

## Ülesanne

Java fail pakis: `PasswordValidator.java`

Järgnevas ülesandes kirjutame koodi, mille ülesandeks on valideerida sisendina antud parooli.

Meetod `public boolean isCorrectLength(String password)` kontrollib, kas argumendina ette antud parool on sobiva
pikkusega. Meetod tagastab tõeväärtuse `true`, kui parooli pikkus on vahemikus 8-64 sümbolit, `false`, kui parool on
lühem kui 8 või pikem kui 64 sümbolit.

Meetod `public boolean includesUppercase(String password)` kontrollib, kas argumendina ette antud parool sisaldab
vähemalt ühte suurt tähte. Meetod tagastab tõeväärtuse `true`, kui parool sisaldab vähemalt ühte suurt tähte, `false`
kui ei sisalda.

Meetod `public boolean includesLowercase(String password)` kontrollib, kas argumendina ette antud parool sisaldab
vähemalt ühte väiksest tähte. Meetod tagastab tõeväärtuse `true`, kui parool sisaldab vähemalt ühte väikest tähte,
`false` kui ei sisalda.

Meetod `public boolean includesSpecial(String password)` kontrollib, kas argumendina ette antud parool sisaldab vähemalt
ühte erimärki (nt `¤%&/_:?+`). Tühik on samuti erimärk.

Meetod `public boolean includesNumber(String password)` kontrollib, kas argumendina ette antud parool sisaldab vähemalt
ühte numbrit. Meetod tagastab tõeväärtuse `true`, kui parool sisaldab vähemalt ühte suurt tähte, `false` kui ei sisalda.

Meetod `public boolean isDifferentFromOldPassword(String oldPassword, String newPassword)` kontrollib, kas argumendina
ette antud uus parool on piisavalt erinev argumendina ette antud vanast paroolist. Vana parool ei tohi sisaldada 50% või
suuremat osa uuest paroolist, ehk nende pikim järjestikune kattuv osa ei tohi moodustada 50% või rohkem uuest paroolist.
Samuti tuleb reeglit kontrollida tagurpidise vana parooliga, ning tõusutundetuse vastu. Meetod tagastab tõeväärtuse
`true`, kui parool on piisavalt erinev vanast paroolist, `false` kui ei ole.

<details>
<summary><strong>Näited</strong></summary>
<hr>

```java
PasswordValidator validator = new PasswordValidator();
System.out.println(validator.isDifferentFromOldPassword("shirt", "short")); // -> true, sest kattuvad alamsõned "sh" ja "rt" ei ole pikemad kui 50% uuest paroolist
System.out.println(validator.isDifferentFromOldPassword("ball", "basketball")); // -> true, sest kuigi 'ball' on kogu vana parool, on see vähem kui 50% uuest paroolist
System.out.println(validator.isDifferentFromOldPassword("dogpassword", "passwordcat")); // -> false, sest vana parool sisaldab alamsõne "password", mis moodustab rohkem kui 50% uuest paroolist
System.out.println(validator.isDifferentFromOldPassword("password123", "DrOwN450")); // -> false, sest vana parool sisaldab alamsõne "DrOw", mis moodustab 50% uuest paroolist
```

<hr>
</details>

<details>
<summary><strong>Vihje</strong></summary>
<hr>
Esimesena võib tunduda mõistlik selline lahendus, kus hakkaks erinevaid alamsõnesid (osa paroolist) kontrollima ja võrdlema teise sõnega ja sedasi leiaks kõige pikema ühise alamsõne. 
See annab õige vastuse, aga on antud juhul väga keeruline ja liigne kontrollimine.

<br>
Võime proovida mõelda pigem nii, et kuna funktsioon peab tagastama kas `true` või `false`, siis kuskile saab piiri tõmmata, kustmaalt edasi pole põhjust kontrollida. 
Näiteks, kui funktsioon peaks kontrollima, kas arv on suurem kui 50, siis pole vaja eraldi kontrollida võrdlust 50-ga, 49-ga, 48-ga jne.
Või vastupidi pole vaja kontrollida võrdlusi 50-ga, 51-ga, 52-ga jne.
Siin ülesandes võib mõelda nii, et kui kattuvus on suurem-võrdne kui 50%, siis on tulemus `false`, muul juhul `true`.
Meil pole vaja kontrollida kattuvust 10%, samuti pole põhjust eraldi kontrollida kattuvust 55%, 60% jne.
Seega, kui tuvastame, et kattuvus on 50%, siis oleme rahul (isegi kui see on tegelikult 75% või isegi 100%).

<br>
Kuidas kontrollida kattuvust? 
Võtame ühe osa (mille pikkus oleks 50%) ja kontrollime, kas see sisaldub teises sõnes. 
Sedasi teeme iga positsiooni kohta. 
Kui üks sõne on ABCDEF, siis sellest peaksime otsima vähemalt 3 tähe pikkust sõne. 
Seega kontrollime järjest, kas ABC, BCD, CDE, DEF sisaldub teises sõnes. Kui üks neist leidub, on sõnede kattuvus vähemalt 50%. 
Kui ükski ei leidu, siis ei ole.
<hr>
</details>
<br>

Meetod `public boolean isNameInPassword(String password, String name)` kontrollib, kas argumendina ette antud parool
sisaldab argumendina ette antud nime. Nime sisaldumist tuleb kontrollida ka tagurpidi ning ka tõusutundetuse vastu.
Sisendina saadud nimi sisaldab tühikuga eraldatud ees- ja perekonnanime. Mõni nimi võim sisaldada sidekriipsu (`-`),
sellisel juhul peaks igat sellist nime osa eraldi kontrollima. Meetod tagastab tõeväärtuse `true`, kui mingi nimeosa on
paroolis, `false` kui ei sisalda.

Meetod `public boolean isBirthdayInPassword(String password, String birthDate)` kontrollib, kas argumendina ette antud
parool sisaldab argumendina ette antud kuupäeva osi. Sünnikuupäev on formaadiga "`dd.mm.yyyy`", kus "dd" tähistab
kahekohalist kuupäeva (01, 02, .. 31), "mm" tähistab 2-kohalist kuud (01, 02, .., 12) ja "yyyy" tähistab 4-kohalist
aastaarvu (0001, 0002, ..., 2022, 2023, ..., 3000, ...). Meetod kontrollib, kas paroolis sisaldub tervenisti
sünnikuupäev või -kuu või sünniaasta kaks viimast numbrit. Samuti kontrollib meetod, kas terve neljakohaline aastaarv
sisaldub paroolis tagurpidi. meetod tagastab tõeväärtuse ``true``, kui parool sisaldab mõnda sünnipäeva osa, ``false``
kui ei sisalda.

Meetod `public boolean isPasswordValid(String newPassword, String oldPassword, String name, String birthDate)`
kontrollib, kas argumendia ette antud uus parool läbib valideerimise kõigi varasemalt kirjutatud reeglite põhjal.
Kusjuures nime ja sünnipäeva kontrolli puhul peavad eelnevad meetodid tagastama väära tulemuse (ehk siis parool ei tohi
sisaldada kasutaja nime osa ning ei tohi sisaldada kasutaja sünnipäeva osa). Meetod tagastab tõeväärtuse ``true`` kui
parool läbib valideerimise, ``false`` kui mitte. Siin meetodis peaks kasutama kõiki varasemalt kirjutatud meetodeid.

### Ülesande mall

Ülesande malli leiate selle lehe algusest.
