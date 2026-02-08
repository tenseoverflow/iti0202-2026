# PR02 - Data Structures

Ülesande kaust: `PR/PR02DataStructures`         
Pakk: `ee.taltech.iti0202.datastructures`

## Sissejuhatus

Antud ülesande eesmärk on teha tutvust erinevate andmetüüpide ja -struktuuridega, mida leidub Javas.

## Ülesanne

Realiseerige järgnevad meetodid.

### findLongestWord

Antud on sõne, mis on justkui kirjavahemärkideta lause. Sinu ülesanne on leida lausest pikim sõna.
Kui selliseid sõnu on mitu, siis tagasta see, mis on tähestikulises järjekorras eespool.

Kasuks võivad
tulla [for-tsükklid](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/for-loop#for-each-tsükkel)
ja [sõnede tükeldamine](https://javadoc.pages.taltech.ee/v2/materials/java-intro/types/string_char_types#sõnede-tükeldamine).

### wordCount

Koosta meetod, mis saab sisendiks järjendi sõnedest ning
tagastab [Mapi](https://javadoc.pages.taltech.ee/v2/materials/datastructures/maps),
kus on olemas võti-väärtus paarid kõikide sõnade esinemissagedustega.

Map töötab nagu sõnastik Pythonis. Vaata Mapi ja sõnastiku
võrdlust [siit](https://javadoc.pages.taltech.ee/v2/materials/python-vs-java/map).

### onlyEvenWords

Koosta meetod, mis võtab sisendiks listi sõnedest ning tagastab uue listi sõnedest.
Tagastatavad sõned valitakse järgnevalt:

- kui sõne esineb listis teist, neljandat, kuuendat jne korda, siis lisa sõne tulemusse (listi).
- kui sõne esineb listis esimest, kolmandat, viiendat jne. korda, siis jäta sõne vahele.

Väljundis pole sõnede järjekord oluline.

Listide kohta saad lugeda [siit](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists).

### filterDuplicates

Koosta meetod, mis eemaldab korduvad sõned antud listist.
Väljundis pole sõnede järjekord oluline.

Listide kohta saad lugeda [siit](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists).       
Kasuks võivad tulla ka setid, mille kohta saad
lugeda [siit](https://javadoc.pages.taltech.ee/v2/materials/datastructures/sets).

### filterDuplicatesPreserveOrder

Koosta meetod, mis eemaldab korduvad sõned antud listist.
Väljundis peab sõnede järjekord olema sama nagu antud listis.

Listide kohta saad lugeda [siit](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists).

### getNthBookFromStack

Koosta meetod, mis tagastab n-nda raamatu raamatute kuhjast.
Täpsem kirjeldus javadoc'is.
Siin ülesandes on vaja
kasutada [Stack](https://javadoc.pages.taltech.ee/v2/materials/datastructures/queue-stack#stack-ehk-pinu)
andmestruktuuri.       
Lisaks loe ka [Deque](https://javadoc.pages.taltech.ee/v2/materials/datastructures/queue-stack#deque) kohta.

### whoIsLastClient

Koosta meetod, mis tagastab, millist klienti teenindati viimasel minutil, kui viimasel minutil ei teenindatud ühtegi
klienti siis tagastada `null`.
Täpsem kirjeldus javadoc'is.
Siin ülesandes on vaja
kasutada [Queue](https://javadoc.pages.taltech.ee/v2/materials/datastructures/queue-stack#queue-ehk-järjekord)
andmestruktuuri.      
Lisaks loe ka [Deque](https://javadoc.pages.taltech.ee/v2/materials/datastructures/queue-stack#deque) kohta.

### formatWithStringBuilder

Koosta meetod, mis võtab sisendiks järjendi sõnedest ning liidab nad kokku üheks sõneks.
Iga sõne vahele peab tekkima sidekriips ("-").
Näide: ["dom", "ilk", "89o"] -> "dom-ilk-89o".

NB: Siin ülesandes peab kasutama StringBuilder-it

StringBuilderi kohta saate rohkem
õppida [ametlikust dokumentatsioonist](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html), [GFG](https://www.geeksforgeeks.org/stringbuilder-class-in-java-with-examples/)
ja [stackoverflowist, kus seletatakse miks seda kasutama peaks](https://stackoverflow.com/questions/69576641/why-would-you-use-a-stringbuilder-method-over-a-string-in-java).      
Lisaks leidub StringBuilder-i kohta infot
ka [JavaDocist](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/stringbuilder).

### Student Grades

See osa koosneb kolmest funktsioonist.

`addStudent(String studentInfo)`
Meetod salvestab tudengi nime ja tema hinde. Sisendiks on õpilase info kujul: `nimi:hinne:hinne:...`.
Kui tudengi hinne ei ole number vahemikus 0-5, siis seda ei salvestata.

`getStudentGrades(String name)`
Meetod tagastab tudengi hinnete listi, mis eelnevalt on salvestatud. Kui tudengit ei ole, tagasta tühi list.

`getStudentNameWithLargestGradeSum()`
Meetod tagastab sellise tudengi nime, kelle hinnete summa on suurim.
Juhul, kui on mitu tudengit suurima summaga, tagasti viimane.

Siin tasuks uurida [Map ehk kujutis](https://javadoc.pages.taltech.ee/v2/materials/datastructures/maps) peatükki
javadocis.
Lisaks võite vihjeid
saada [antud](https://javadoc.pages.taltech.ee/v2/materials/datastructures/maps#mitme-väärtuse-hoidmine-ühe-võtme-all)
alapeatükist.

## Mall:

Ülesande malli leiate selle lehe algusest.