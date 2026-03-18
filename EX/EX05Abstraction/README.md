# EX05: Abstraction

Kaust Gitis: `EX/EX05Abstraction`  
Pakk: `ee.taltech.iti0202.abstraction`

## Sissejuhatus

Selle nädala teemaks on abstraktsioon. Uurime, milliseid tööriistu pakub
Java abstraktsete konstruktsioonide loomiseks.

## Kasulikud lingid

- [Abstraktsioon](https://javadoc.pages.taltech.ee/v2/category/abstraktsioon)
    - [Sissejuhatus abstraktsiooni](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/introduction)
    - [Kompositsioon](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/composition)
    - [Abstraktsed klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/abstract-classes)
    - [Liidesed](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/interfaces)
    - [Abstraktne klass vs liides](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/abstract-vs-interface)
- [Record klass](https://javadoc.pages.taltech.ee/v2/materials/oop/records)
- [Pärilikkus ja polümprfism](https://javadoc.pages.taltech.ee/v2/category/pärilikkus-ja-polümorfism)
    - [Sissejuhatus pärilikkusesse](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/inheritance)
    - [Alamklass](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/subclass)
    - [super võtmesõna](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/super-keyword)
    - [Polümorfism](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/polymorphism)
    - [Tüübiteisendus pärilikkuse taustal](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/casting)
- [Enum - konstantide kogumik](https://javadoc.pages.taltech.ee/v2/materials/oop/enum)
- [Comparable](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/comparable)

## Ülesande kirjeldus

Kujuta ette, et sa töötad ühes ettevõttes, mis pakub teistele
ettevõtetele andmesalvestuse teenust. Juhime oma tähelepanu just
andmesalvestusele. Andmete kättesaamine meie skoopi ei kuulu.

Üldine tööalgoritm on järgmine:

- Klient saadab oma _credential_-id koos andmetega, mida on vaja salvestada.
- Sõltudes antud _credential_-idest valitakse õige _Storage_, kuhu andmed salvestatakse.
- Andmeid kontrollitakse _Scanner_-iga. Kui leitakse, et andmed on
  vigased või sisalduvad viirust, visatakse erand.
- Andmeid sorteeritakse prioriteedi järgi. Prioriteetsemaid andmeid salvestatakse
  esimestena.
- Andmeid krüpteeritakse _Encryptor_-iga.
- Andmeid salvestatakse _Storage_-sse.

Selle funktsionaalsuse eest vastutab _Service_ klass. Kood on ette antud.

### Klass `Service`

Asukoht: `ee.taltech.iti0202.abstraction`

Pane tähele, et siin implementeeritud algoritm on abstraktne. Ta ei sõltu
sellest, mis _Storage_-i, _Scanner_-i ja _Encryptor_-i kombinaatsioon tekib
ja kuidas nemad on individuaalselt implementeeritud. Üldiselt ta alati
teeb samu samme, vaatamata sellele, mida konkreetselt teeb _Storage_,
_Scanner_ või _Encryptor_.

Sellist efekti saavutatakse Javas kasutades liideseid (_Interface_) ja
abstraktseid klasse (_Abstract Class_). Varsti vaatame neid lähemalt!

Veel üks huvitav asi selle klassi puhul on see, et _Storage_-i, _Scanner_-i
ja _Encryptor_-i valikut teevad meie eest nn _Factory_-id. See on üks
levinumatest koodi disaini mustritest.

Läheme aga edasi ja räägime salvestatavatest andmetest.

### Klass `Priority`

Asukoht: `ee.taltech.iti0202.abstraction.data`

See on _enum_, mida kasutatakse andmete prioriteedi määramiseks.

### Klass `Data`

Asukoht: `ee.taltech.iti0202.abstraction.data`

Pane tähele, et tegemist ei ole tavalise klassiga. See on _Record_ klass,
mida tähistab `record` _keyword_.
Tema erineb tavalisest klassisist selle poolest, et:

- Selle põhimõte on andmete hoidmine.
- Kõik väljad on vaikimisi `final`.
- _Record_-ite puhul Java genereerib automaatselt konstruktorit, kõikide
  väljade _getter_-eid ja `equals()`, `hashCode()` ja `toString()`meetodeid.

Siin on sul vaja implementeerida 3 meetodit.

`public static Data create(final String name, final String owner, final String content)`
loob uue _Data_ _record_-i, mille _id_ genereeritakse suvaliselt,
_createdAt_ on _record_-i loomise _timestamp_ ja _priority_ pannakse `LOW`.

`public static Data create(final String name, final String owner,
                              final String content, final Priority priority)`
on sama, mis eelmine, lihtsalt nüüd lisatakse võimalus kontrollida, mis
prioriteedi panna.

ja `public int compareTo(final Data other)`. See meetod tekib seetõttu, et
meie _Data_ _record_ implementeerib `Comparable` liidest. Seda hakatakse
kasutama siis, kui _Service_ klass kutsub välja `sort` meetodit. Selgitus
liideste kohta on allpool. Hetkel on aga ainult vaja teada, et
meetod peab tagastama 0, kui mõlemal _record_-il on sama prioriteet, -1,
kui selle _record_-i prioriteet on kõrgem, kui `other` _record_-i oma,
ja 1 vastasel juhul.

### Liides `Scanner`

Asukoht: `ee.taltech.iti0202.abstraction.scanner`

`interface` _keyword_ on liidese indikaator. Koodi on siin vähe. Tavaliselt
ongi liidestes vähe koodi. Nende põhimõte on defineerida nn lepingut või
eeskirja või reeglit, mida peavad järgima kõik klassid, mis seda
implementeerivad. Igal sellisel klassil kindlasti peab olema `scan` meetod,
mis kindlasti saab sisendiks ühe _Data_ _record_-i ja kindlasti tagastab
`boolean` väärtuse.

### Abstraktne klass `BaseScanner`

Asukoht: `ee.taltech.iti0202.abstraction.scanner`

Nagu alguses mainitud teiseks võimaluseks, kuidas teha oma koodi
abstraktsemaks, on abstraktsed klassid. Siin seda määrab `abstract`
_keyword_. Võrreldes liidesega on aga abstraktsel klassil veidi
teistsugune idee. Teda kasutatakse rohkem koodi duplitseerimise vältimiseks
tihedalt seotud klasside puhul.

Näiteks siin on tegemist _Scanner_-itega. Ükskõik, mis _Scanner_ on
valitud, tema põhiülesanne on leida probleeme ja viiruseid andmetes.
Loomulikult om erinevate _Scanner_-ite implementatsioonid erinevad,
aga neil on mõned osad, mis katuvad. Need saab panna siia abstraktsesse
klassi.

Enne oma töö algust peab _Scanner_ kontrollima, kas antud _Data record_ on
`null` või kas mingi _record_-i väli on `null`. Kui on nii, siis saab
kohe tagastada `false`. Muul juhul, aga kutsutakse välja `doScan`
meetod, mis on aga abstraktne ja mida implementeerivad kõik _BaseScanner_-it
laiendavad klassid.

Siin on vaja implementeerida ka `containsSimpleThreats(final Data data)`
meetod. Tagastab `true`, kui _record_-i _owner_ on "hacker" (case
insensitive check), _record_-i _name_ on "malware" (case insensitive
check) või kui _content_ sisaldab sõna "virus".

Nüüd tulevad konkreetsed implementatsioonid.

### Klass `ThreatScanner`

Asukoht: `ee.taltech.iti0202.abstraction.scanner`

See ainult kutsub välja `containsSimpleThreats`. Tagastab `true`, kui
antud _record_ ei sisalda mingeid _threats_.

### Klass `AdvancedThreatScanner`

Asukoht: `ee.taltech.iti0202.abstraction.scanner`

Nii nagu _ThreatScanner_ kontrollib, et lihtsaid _threats_ ei ole. Lisaks
sellele teeb kindlaks, et _content_-i pikkus on vähem kui
`MAX_CONTENT_LENGTH` ja _content_ ei sisalda sõnu listist
`BLACKLISTED_TERMS`.

### Klass `ScannerFactory`

Asukoht: `ee.taltech.iti0202.abstraction.scanner`

Otsustab, mis _Scanner_-it kasutab _Service_. Kui _Service_ töötab
_production_ režiimis, siis kasutatakse hästi testitud _ThreatScanner_-it.
_Development_ keskkonnas aga mängivad arendajad _AdvancedThreatScanner_-iga.

Nüüd tuleb jutt _Encryptor_-ist.

### Liides `Encryptor`

Asukoht: `ee.taltech.iti0202.abstraction.encryptor`

Liides, mis kirjeldab, mida ja mis kujul oskavad kõik _Encryptor_-id.

### Klass `CustomEncryptor`

Asukoht: `ee.taltech.iti0202.abstraction.encryptor`

Klass, mis implementeerib _Encryptor_ liidest. Siin on sul vaja
implementeerida `public String encrypt(final Data data)` meetod.
Alguses ta kleebib kokku _Data record_-i väljad kõik väljad kasutades
"::" _separator_-ina. Tuleb välja _String_ kujul
"id::name::owner::content::createdAt::priority".

Siis selle sõne igale _character_-ile rakendatakse Caesari šiffer,
kus nihe on 3. Näiteks, kui esimene _character_ on "A", mille väärtus
on ASCII tabelis 65, sellest saab 68, mis vastab tähele "D".

Saadud tulemusele rakendatakse _Base64 encoding_ ja seda tagastatakse.

All on ka olemas `decrypt` meetod, millega hiljem kontrollitakse
`encrypt`-i korrektsust.

### Klass `EncryptorFactory`

Asukoht: `ee.taltech.iti0202.abstraction.encryptor`

Kuna on olemas ainult 1 _Encryptor_-i konkreetne implementatsioon,
seda lihtsalt tagastatakse siin.

Ja lõpuks on _Storage_-id.

### Liides `Storage`

Asukoht: `ee.taltech.iti0202.abstraction.storage`

Liides, mis defineerib, et igasse _Storage_-sse saab andmed üles laadida.

### Klass `AwsStorage`

Asukoht: `ee.taltech.iti0202.abstraction.storage`

Salvestab andmeid _Map_-i. Iga uus võti on kujul "aws-object-{number}",
kus _number_ on alguses 0 ja kasvab ühe võrra iga uue objekti lisamisel.
Väärtuseks on antud _String_ `data`. Näiteks, "aws-object-201239" ->
"(String) the end of this ex is near".

### Klass `SftpStorage`

Asukoht: `ee.taltech.iti0202.abstraction.storage`

Salvestab andmeid _Map_-i. Pärast 30 väljakutset moodustab järgmise
struktuuri:

"uploads1" -> "file-1.dat" -> _data1_  
"uploads1" -> "file-2.dat" -> _data2_  
.........  
"uploads1" -> "file-10.dat" -> _data10_  
"uploads2" -> "file-11.dat" -> _data11_  
.........  
"uploads2" -> "file-20.dat" -> _data20_  
"uploads3" -> "file-21.dat" -> _data21_  
.........  
"uploads3" -> "file-30.dat" -> _data30_  
"uploads4" -> "file-31.dat" -> _data31_  
.........  
"uploads4" -> "file-33.dat" -> _data33_

Ehk siis luuakse _directory_ nimega "uploads{number}". Maksimaalselt
ühte _directory_-sse mahub 10 faili. Kui üks on täis, on vaja luua
järgmist, jne.

### Klass `WebDavStorage`

Asukoht: `ee.taltech.iti0202.abstraction.storage`

Siin salvestatakse andmeid _xml_ formaadis. On antud `formatString`,
mida on vaja täiendada. `content` _tag_-ide vahele on vaja panna
antud _String data_. `timestamp` _tag_-ide vahele on vaja panna
_LocalDateTime_ objekt, mis näitab aega sellel hetkel. Siis moodustatud
_xml_ dokument on vaja lisada `storedDocuments`-i lõppu.

### Klass `StorageFactory`

Asukoht: `ee.taltech.iti0202.abstraction.storage`

`getStorage` tagastab _AwsStorage_-i, kui `credentials` sisaldab
"accessKeyId", "secretAccessKey" ja "bucketName".  
Tagastab _SftpStorage_-i, kui `credentials` sisaldab "host", "port",
"username", "password" ja "remotePath".  
Ja tagastab _WebDavStorage_-i, kui `credentials` sisaldab "url",
"username", "password" ja "folderPath".

Muul juhul viskab _IllegalStateException_-i.

Ja lõpuks on _Main_ klass, mis näitab, kuidas kogu see süsteem töötab.
Soovitan ka läbi lugeda kommentaarid _Main_ klassis. Nemad räägivad
ideedest, millel põhineb selle süsteemi disain.

### Klass `ee.taltech.iti0202.exam.Main`

Pakk: `ee.taltech.iti0202.abstraction`

See klass demonstreerib, kuidas süsteemi komponendid (_Storage_, _Scanner_, _Encryptor_ ja _Factory_-d) omavahel
ühendatakse ning pannakse _Service_ klassi.