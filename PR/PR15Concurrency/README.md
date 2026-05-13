# PR15 - Concurrency

Kaust Git-is: `PR/PR13SiS`         
Ülesande mall on leitav siit: [GitLab link](https://gitlab.cs.taltech.ee/iti0202-2026/templates-public/-/tree/main/PR/PR15Concurrency)        
Pakk: `ee.taltech.iti0202.sis`

## Kasulikud materjalid

- [Sissejuhatus konkurrentsusesse](https://javadoc.pages.taltech.ee/v2/materials/concurrency/introduction)
- [Lõimed](https://javadoc.pages.taltech.ee/v2/materials/concurrency/threads)
- [Sünkroneerimine ja tõrkeolukorrad (Race condition)](https://javadoc.pages.taltech.ee/v2/materials/concurrency/synchronization)
- [Deadlock](https://javadoc.pages.taltech.ee/v2/materials/concurrency/deadlock)
- [Atomaarsed muutujad](https://javadoc.pages.taltech.ee/v2/materials/concurrency/atomic)
- [wait/notify ja BlockingQueue](https://javadoc.pages.taltech.ee/v2/materials/concurrency/blocking-queue)
- [ExecutorService ja lõimede puulid](https://javadoc.pages.taltech.ee/v2/materials/concurrency/executor-service)

Hiljem kui antud teema tundus huvitavana ning tahate rohkem õppida selle kohta, siis on soovituslik läbi lugeda järgnev raamat:
- [Java Concurrency in Practice](https://jcip.net)

## Sissejuhatus

Selle nädala harjutusülesande eesmärk on anda ülevaade konkurrentsusest ning mitmelõimeliste programmide arendusest.
Ülesanne on jaotatud viieks väikeseks ülesandeks, kuid need kõik jagavad sama domeeni, milleks on pakisaate teenus.
Süsteemi saabuvad tellimused, töötajad töötlevad neid, laoseisu jälgitakse erinevates ladudes ning tulemused koondatakse.
Iga ülesanne katab mingit kindlat alustõde või probleemi ning kõige viimane ülesanne seob kõik omavahel kokku.

## Domeen (`Order.java`)

`Order` tähistab tellimust, mis koosneb järgmistest andmetest:
- `orderId` - tellimuse ID
- `item` - kaup, mis on tellimusega seotud
- `quantity` - kauba kogus tellimuses

See klass on teile valmis kujul ette antud ning seda te muutma ei peaks.

## 1. ülesanne - Lõimed ja tõrkeolukorrad

Pakk: `ee.taltech.iti0202.concurrency.inventory`        
Failid: `Inventory.java`

### Inventory

`Inventory` jälgib iga kauba kogust.
- `addStock(String item, int qty)` - lisab toote lattu koos ette antud kogusega. Kui toode on juba laos siis suurendatakse kogust.
- `tryRemoveStock(String item, int qty)` - Eemaldab ette antud tootest `qty` arv eksemplare.
- `getStock(String item)` - Tagastab antud toote laoseisu

Teile on klass ette antud valmis, aga vigasel kujul.
Selles koodis esineb nähtus nimega _race condition_, ehk olukord, kus kaks või enam lõime loevad sama välja väärtust samal hetkel,
muudavad seda kumbki eraldi ja kirjutavad oma tulemuse tagasi.
Üks muudatus läheb seetõttu kaotsi ilma ühegi vea või erandita.

Teie ülesanne on see kood tööle saada sedasi, et kõik muudatused saaksid korralikult registreeritud.

Enne koodi parandamist tutvuge ja käivitage korra klassis olev `main`-meetod, et tutvuda _race condition_'i olemusega.
Samuti demonstreeritakse seal lõimede loomist ja algelisi operatsioone nendega (`start` ja `join`).

## 2. ülesanne - _deadlock_

Pakk: `ee.taltech.iti0202.concurrency.warehouse`        
Failid: `TransferWorker.java`, `Warehouse.java`

_Deadlock_ on olukord, kus kaks lõime hoiavad kumbki lukku, mida teine vajab.
Lõim A hoiab lukku 1 ja ootab lukku 2.
Lõim B hoiab lukku 2 ja ootab lukku 1.
Selle tulemusena kumbki lõimedest ei saa oma tööga jätkata ning tekib ummikseis.

Antud ülesannet tuleks teha järgnevalt:
1. Kirjutage lõpuni `TransferWorker` klass
2. Käivitage `Warehouse` klassi `main`-meetod, et näha _deadlock_ olukorra teket
3. Parandage `Warehouse` klassi `transferTo` meetod, et sellist ummikseisu enam ei tekiks

### TransferWorker

`TransferWorker` on lõim, mis korduvalt kannab laoseisu kahe lao vahel üle.
- Konstruktor:
  - `Warehouse from` - Ladu, kust tooteid võtta
  - `Warehouse to` - Ladu, kuhu tooted lähevad
  - `int amount` - toodete kogus, mis iga saadetisega saadetakse
  - `int repeatCount` - korduste arv
- `run()` - `Thread` klassi ülekirjutatav meetod, mis kasutab ühe lao `transferTo` meetodit, et tooteid teise lattu üle viia `repeatCount` korda.

Kirjutage antud klass lõpuni.

### Warehouse

`Warehouse` tähistab füüsilise lao asukohta.
Kui olete `TransferWorker` klassi valmis kirjutanud, käivitage siin olev `main` meetod.
Seal luuakse kaks `TransferWorker`-i instantssi ning proovitakse vastastikku hakata saadetisi tegema.
Tulemusena peaks programm hanguma.

Teie ülesandeks on teha korda `transferTo` meetod, et seisakut ei tekiks ning programm jõuaks oma tööga lõpuni.
Nüüd `main`-meetodit käivitades peaks programm tööga edukalt lõpuni jõudma ning kummagi laoseis peaks olema `1000`.

## 3. ülesanne - _Producer-Consumer_ muster

Pakk: `ee.taltech.iti0202.concurrency.queue`        
Failid: `BufferItem.java`, `OrderBuffer.java`, `OrderSubmitter.java`, `OrderHandler.java`

Selle ülesande eesmärk on tutvuda lõimede koordineerimise põhimõttega läbi `wait/notify` käskude.

_Producer-Consumer_ muster eraldab töö loomise kiiruse töö tegemise kiirusest.
Nende vahele paigutatakse piiratud mahuga puhver:
kui see täitub, peavad tootjad ootama, kuni tarbijad selle tühjendavad;
kui see tühjeneb, peavad tarbijad ootama, kuni tootjad selle uuesti täidavad.

### BufferItem

Valmis kujul ette antud liides mis sisaldab endas kahte `record`-klassi:
- `OrderItem` tähistab tellimust, mis sisestatakse puhvrisse
- `Stop` tähistab stopp-signaali, mis annab lõimedele märku, et töö lõpetada.

### OrderBuffer

Kirjutage lõpuni `OrderBuffer` klass.
`OrderBuffer` on piiratud mahuga _thread-safe_ puhver, mis sisaldab `BufferItem` elemente.

- Konstruktor võtab argumendiks `int capacity` - määrab puhvri suuruse
- `submit(BufferItem item)` - Lisab elemendi puhvrisse, blokeerub (jääb ootele), kui puhver on täis.
- `take()` - eemaldab ja tagastab puhvrist esimese elemendi, blokeerub, kui puhver on tühi

### OrderSubmitter

Kirjutage lõpuni klass `OrderSubmitter`.
`OrderSubmitter` on tootja, mis mähib iga tellimuse `BufferItem.OrderItem` objekti sisse ja lisab selle puhvrisse.
Lõpetuseks saadab puhvrile `BufferItem.stop` tüüpi objekti, mis annab märku töö lõppemisest.

- Konstruktor võtab argumentidena `OrderBuffer buffer` (kasutusel olev puhver) ja `List<Order> orders` (nimekiri tellimustest)
- `run()` - `Runnable` liidesest pärinev meetod. Lisab iga tellimuse mähituna puhvrisse. Pärast kõigi tellimuste lisamist lisab ühe uue `BufferItem.Stop()` elemendi, et anda tarbijale märku lõpetamiseks.

### OrderHandler

Kirjutage lõpuni klass `OrderHandler`.
`OrderHandler` on tarbija, mis võtab puhvrist tellimusi ning salvestab need `handledOrders` nimekirja.

- Konstruktor võtab argumendiks `OrderBuffer buffer` ehk puhver kust andmed tulevad
- `run()` meetod võtab tellimusi puhvrist.
  - `OrderItem` puhul lisatakse seal olev tellimus `handledOrders` nimekirja
  - `Stop` puhul peatatakse tarbija töö.
- `getHandledOrders()` tagastab kõik tellimused, mis on läbi töötatud (v.a `Stop` tellimus)

_Märkus: tarbija ei saa ise oma tööd lõpetada._
_`OrderHandler.run` on `while (true)` tsükkel ümber `buffer.take()` kutse, mis_
_blokeerub lõputult, kui puhver on tühi. Kui tootja ei saada kunagi `Stop`-i,_
_jääb tarbija lõim ootele `wait()` meetodisse ja programm hangub — JVM ei välju,_
_sest tarbija on _non-daemon_ lõim, millel pole mingit võimalust teada, et_
_tootja on töö lõpetanud. Süsteemi korrektseks sulgemiseks tuleb saata täpselt_
_üks `Stop` iga tarbija kohta._

_Kui ühe puhvriga töötab mitu tarbijat (selles ülesandes seda olukorda ei teki,_
_aga hea teada), tuleb saata `Stop` igaühe jaoks eraldi — iga tarbija tarbib nendest_
_ühe ja lõpetab oma töö. Ühe tarbija puhul piisab ühest `Stop`-ist._

## 4. ülesanne - Paralleelne tellimuste töötlemine

Pakk: `ee.taltech.iti0202.concurrency.dispatcher`        
Failid: `OrderProcessor.java`, `OrderTask.java`, `OrderDispatchService.java`

Selle ülesande eesmärk on tutvuda puulimise põhimõttega.
Lõimede käsitsi loomine ja hävitamine on ressurssimahukas operatsioon.
Selle asemel saame luua teatud suurusega lõimede kogumi. Ülesanded jaotatakse automaatselt lõimede vahel ära ning nende loomise/hävitamise asemel vanu lõimesid taaskasutatakse.

### OrderProcessor

Ette antud funktsionaalne liides ühe meetodiga - `process()`

### OrderTask

Kirjutage lõpuni `OrderTask` klass.
`OrderTask` mähib tellimuse `Callable<Boolean>` objekti sisse. 
`Callable` on sisuliselt `Runnable`, erinevus seisneb selles, et `Callable`-ile saab määrata tagastustüübi.
`Runnable` tagastab ainult `void` tüüpi.

- Konstruktor võtab argumentidena:
  - `Order order` - Tellimus, mida läbi viiakse
  - `OrderProcessor processor` - Töötleja
  - `int maxRetries` - mitu korda läbikukkunud tellimust uuesti töödelda.
- `call()` - töötleb tellimust läbi `OrderProcessor`-i. Tagastab `true`, kui töötlemine oli edukas.
  Ebaõnnestumise puhul proovitakse uuesti töödelda kuni `maxRetries` korda.
  Tagastab `false` kui kõik katsed ebaõnnestusid.

### OrderDispatchService

Kirjutage lõpuni klass `OrderDispatchService`.
`OrderDispatchService` saadab tellimuste loendi lõimede puuli töötlemiseks ja kogub tekkinud `Future` objektid kokku.

- Konstruktor võtab argumendina `OrderProcessor`-i. Lisaks loob sisemiselt fikseeritud suurusega lõimekogumi (`THREAD_POOL_SIZE`).
- `submitOrders(List<Order> orders>` - lisab iga tellimuse `OrderTask`-ina puuli, tagastab `Map<String, Future<Boolean>>` tüüpi objekti tulemusena, kus võtmeks on tellimuse id.
- `shutdown()` - sulgeb puuli ning ootab, et kõik käimasolevad tööd lõpetaksid.

Mängige ringi ka `THREAD_POOL_SIZE` suurusega ning võrrelge tulemusi.