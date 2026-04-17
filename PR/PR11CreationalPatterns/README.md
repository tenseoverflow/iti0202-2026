# PR11 - Creational Patterns

Kaust Git-is: `PR/PR11CreationalPatterns`       
Pakk: `ee.taltech.iti0202.notification`

## Sissejuhatus

Järgnevate nädalate eesmärk on teha tutvust erinevate disainimustritega, mis võimaldavad koodi paremini strukturiseerida.
Disainimustrid tulenevad "Gang of Four" ehk E. Gamma, J. Vlissides, R. Johnson ja R. Helm 1994. aasta raamatust **"Design Patterns: Elements of Reusable Object-Oriented Software"**.

Sellel nädalal keskendume loovmustritele (_creational patterns_).
Loovmustrid vastutavad selle eest, kuidas objekte luuakse.
Sisuliselt iga järgnev muster kirjeldab kindlat ühtset viisi, kuidas objekti looma peaks.
Tulemusena väheneb koodi kompleksus ning võimalik ebaühtsus.

Antud ülesande raames käsitleme järgmisi mustreid:
- Builder
- Factory
- Factory Method

Kõik kolm mustrit on realiseeritud ühe tervikliku teavitussüsteemi raames.
Esmalt ehitame _Builder_ mustri abil e-kirja objekti, seejärel kasutame _Factory_ mustrit sõnumikanalite loomiseks ning lõpuks seome kõik kokku _Factory Method_ mustriga klientklassides.

### Kasulikud lingid

- [Factory](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/creational/factory)
- [Factory Method](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/creational/factory-method)
- [Builder](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/creational/builder)

## 1. _Builder_ muster

Pakk: `ee.taltech.iti0202.notification.message`

_Builder_ mustri eesmärk on muuta objekti loomine paindlikumaks.
See on kasulik, kui objektil on väga palju valikulisi parameetreid, mis muidu nõuaks "teleskoop-konstruktori" võtte kasutamist (ehk palju eri-arvuliste parameetritega konstruktorite kasutusele võttu) või `null`-väärtuste kasutamist.
Ehitaja võtab kohustuslikud parameetrid sisse kas läbi konstruktori või etapiliselt meetodite kaudu, kuid viimase puhul peab siis lõpliku objekti luues (tavaliselt `.build()` meetod) kontrollima, et vajalikud elemendid oleksid olemas.

### Ülesanne

Teie ülesandeks on lõpuni kirjutada `Email` klass ning selle klassi sees olev `Builder` klass.
E-mail koosneb üksikutest kohustuslikest väljadest ning paljudest valikulistest väljadest.
Kõiki neid ei tasu klassi konstruktorisse panna, selle asemel kasutatakse `builder` mustrit ehk objekt ehitatakse etapiliselt valmis ning lõpuks tagastatakse objekt ainult vajalike andmetega.

Klassi konstruktor on privaatne ning sellel on ainsaks parameetriks samas klassis olev `Builder` klass.
Kirjutage lõpuni `Email` klassi konstruktor, võttes andmed argumendina saadud `Builder` objektist.

Kirjutage lõpuni `Builder` klass.
Meetodid `validateEmail(String email)` ja `to(String email)` on teie eest juba ette tehtud.
Meetod `build()` peaks kontrollima, et kõik vajalikud väljad oleksid täidetud.
Kui `to`, `subject` või `body` on tühjad, siis tuleks tõstatada `IllegalStateException`.

`Email` klassis on staatiline meetod `builder()`, mis peaks tagastama uue `Builder` objekti.

## 2. _Factory_ muster

Pakk: `ee.taltech.iti0202.notification.channel`

Kuigi antud kontseptsioon ei kuulu ametlikult "Gang of Four" mustrite alla, siis see annab hea aluse tehase üldisemale mõistele.
Tehase mustri eesmärk on luua eraldi klass staatilise meetodiga, mis vastutab objekti loomise eest vastavalt parameetritele.
See on kasulik olukorras, kus meil võib olla mitu erinevat alamklassi.
Selle asemel, et kasutaja ise käsitsi neid objekte loob, vastutab selle eest tehas, mis saadud info kohaselt loob vajalikust alamklassist uue instantsi.

### Olemasolevad klassid

Teile on ette antud liides `MessageChannel` ning selle implementatsioonid `EmailChannel` ja `SmsChannel`.
Need kanalid kasutavad Java sisseehitatud `Logger` klassi sõnumite logimiseks — tutvuge nende klassidega, sest EX ülesandes tuleb teil endal logijat kasutada.

### Ülesanne

Kirjutage lõpuni klass `ChannelFactory`, milles on staatiline meetod `getChannel(String type)`.
Vastavalt tüübi nimele (nt `"EMAIL"` või `"SMS"`) peab tehas tagastama õige `MessageChannel` instantsi.
Tüübi kontrollimine peaks olema _case-insensitive_ ehk `"email"`, `"Email"` ja `"EMAIL"` peaksid kõik toimima.
Kui sisendiks antakse tundmatu kanalitüüp, tuleb visata `IllegalArgumentException`.

### Mõtteharjutus

Oletame et peaksite lisama siia nüüd lisama uue kanali.
Või näiteks valideerima sisendeid, sisu jne., kuidas te läheneksite sellele probleemile?

Esimene variant oleks sama `ChannelFactory` klassi edasi kirjutada, lisades uue `if` või `switch` plokki ning sinna omakorda loogikat.
See aga tähendaks et antud klass vastutaks liiga paljude asjade eest korraga ning klassi peaks iga uue kanali lisandumisel muutma,
riskides juba olemasoleva toimiva koodi lõhkumisega.

Puhtam lahendus antud juhul oleks kasutada _Factory Method_ mustrit.

## 3. _Factory Method_ muster

Pakk: `ee.taltech.iti0202.notification.client`

_Factory Method_ muster kuulub "Gang of Four" ametlike disainimustrite hulka.
Selle mustri eesmärk on anda alamklassidele võimalus otsustada, millist objekti luua.
Erinevalt tavalisest tehase mustrist ei ole siin üht keskset klassi, mis teab kõiki võimalikke alamklasse, vaid iga alamklass ise otsustab, millise konkreetse instantsi ta loob.

See muudab süsteemi paindlikumaks, kuna uusi klasse saab lisada ilma olemasolevat koodi muutmata.
Tuleb vaid luua uus alamklass, mis realiseerib vajaliku tehasemeetodit.
Seda mustrit kasutatakse sageli olukordades, kus objektide loomine on osa suuremast algoritmist ning kus soovitakse järgida avatud/suletud põhimõtet ([_Open/Closed Principle_](https://javadoc.pages.taltech.ee/v2/materials/solid/ocp)).

### Olemasolevad klassid

Teile on ette antud abstraktne klass `Client`, millel on järgmised meetodid:

- `createChannel()` — abstraktne _factory method_, mida iga alamklass peab implementeerima. Tagastab uue `MessageChannel` instantsi.
- `validateRecipient(String recipient)` — abstraktne meetod adressaadi formaadi valideerimiseks.
- `formatMessage(String message)` — vaikimisi tagastab sõnumi muutmata kujul. Alamklassid saavad selle üle kirjutada, et sõnumit teisendada.

### Ülesanne

Kirjutage lõpuni meetod `sendNotification(String recipient, String message)` klassis `Client`.
See on nii-öelda šabloonmeetod ehk meetod, mis defineerib kindla algoritmi:
1. Valideeri adressaat (`validateRecipient`)
2. Vorminda sõnum (`formatMessage`)
3. Loo kanal (`createChannel`)
4. Saada sõnum loodud kanali kaudu (`channel.send()`)

Meetod peaks olema `final`, et alamklassid ei saaks algoritmi ennast muuta.

Järgnevates klassides peate kasutama ka regulaaravaldisi, et valideerida adressaate.
Mustreid ise kirjutama ei pea, kuid peate tutvuma, kuidas kasutada `Matcher` klassi.

### `EmailClient`

Kirjutage lõpuni klass `EmailClient`, mis laiendab `Client` klassi.

- `createChannel()` — tagastab uue `EmailChannel` instantsi.
- `validateRecipient(String recipient)` — kontrollib, et adressaat oleks kehtiv e-posti aadress.
- `formatMessage(String message)` — kasutab `Email.Builder` mustrit sõnumi struktureerimiseks. Ehitab `Email` objekti, lisades praeguse prioriteedi ja CC adressaadid, ning tagastab sõnumi HTML-kujul: `<html><body><p>sõnum</p></body></html>`.

Lisaks on klassis:
- `addCc(String email)` — lisab CC adressaadi (valideerib e-posti formaati).
- `setPriority(Priority priority)` — määrab prioriteedi järgnevatele sõnumitele.
- `getPriority()` — tagastab praeguse prioriteedi.
- `getCcRecipients()` — tagastab CC adressaatide koopia.

### `SmsClient`

Kirjutage lõpuni klass `SmsClient`, mis laiendab `Client` klassi.

- `createChannel()` — tagastab uue `SmsChannel` instantsi.
- `validateRecipient(String recipient)` — kontrollib, et telefoninumber algaks `+` märgiga ning sisaldaks ainult numbreid (nt `+37255512345`).
- `formatMessage(String message)` — eemaldab sõnumist kõik HTML-märgendid ning lühendab selle 160 tähemärgini. Kui sõnum on pikem kui 160 tähemärki, lisatakse lõppu `"..."`.
