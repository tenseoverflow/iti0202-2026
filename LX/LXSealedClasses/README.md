# LX - Sealed Classes

Ülesande kaust: `LX/LXSealedClasses`    
Pakk: `ee.taltech.iti0202.sealed`

## Sissejuhatus

Suletud klassid/liidesed (_sealed classes/interfaces_) piiravad, millised klassid saavad seda klassi laiendada/implementeerida. 
Lubatud tüübid loetletakse `permits` klausliga ning kõik muud implementatsioonid lükkab kompilaator tagasi.

Kuna kõik võimalikud alamtüübid on kompileerimise ajal teada, saab `switch` avaldis nende üle olla **ammendav**. 
See tähendab, et kompilaator kontrollib, et kõik lubatud tüübid oleksid kaetud, ja seetõttu `default` haru pole vaja juurde lisada. 
Kui hiljem lisatakse uus lubatud tüüp, ei kompiileeru olemasolev `switch`-avaldis enne, kui uus tüüp on käsitletud.

Selles ülesandes esindab `Payment` seda suletud liidest. 
Ülesandeks on lisada `Payment` liidesele `sealed` märksõna ning implementeerida `PaymentValidator`, `FeeCalculator` ja `PaymentProcessor` klassid, mis kasutavad mustrite sobitamist (`switch` with pattern matching).

## Kasulikud lingid

- [Sealed klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/sealed-classes)
- [Record klass](https://javadoc.pages.taltech.ee/v2/materials/oop/records)
- [Switch avaldis](https://javadoc.pages.taltech.ee/v2/materials/java-intro/control-flow/switch#switch-avaldis)
- [Liidesed](https://javadoc.pages.taltech.ee/v2/materials/oop/abstraction/interfaces)
- [BigInteger ja BigDecimal](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/big-numbers)
- [Muutumatud kollektsioonid](https://javadoc.pages.taltech.ee/v2/materials/datastructures/collections-class#muutumatud-kollektsionid)

## Ülesanne

### Liides `Payment`

Pakk: `ee.taltech.iti0202.sealed.payment`

`Payment` on liides, mis esindab makset. 
Mallina on liides antud ilma `sealed` märksõna ja `permits` klauslita, need tuleb ise lisada. 
Lubatud implementatsioonid on `CreditCardPayment`, `BankTransferPayment` ja `CryptoPayment`.

- `BigDecimal amount()` - tagastab makse summa.

### Record `CreditCardPayment`

Pakk: `ee.taltech.iti0202.sealed.payment`

Esindab krediitkaardimakset. Antud klass on valmis kujul ette antud.

Väljad: `cardNumber`, `cardHolder`, `expiryDate`, `cvv`, `amount`.

### Record `BankTransferPayment`

Pakk: `ee.taltech.iti0202.sealed.payment`

Esindab pangaülekande makset. Antud klass on valmis kujul ette antud.

Väljad: `iban`, `recipientName`, `reference`, `amount`.

### Record `CryptoPayment`

Pakk: `ee.taltech.iti0202.sealed.payment`

Esindab krüptomakset. Antud klass on valmis kujul ette antud.

Väljad: `walletAddress`, `currency`, `amount`.

### Sealed liides `PaymentResult`

Pakk: `ee.taltech.iti0202.sealed.processor`

`PaymentResult` on suletud liides, mis esindab makseprotsessi tulemust. Antud klass on valmis kujul ette antud.

Sellel on kaks lubatud alamtüüpi, mis on ka valmis kujul ette antud:
- `PaymentResult.Success` - salvestab makse, arvutatud tasu ja kogusumma.
- `PaymentResult.Failure` - salvestab makse ja ebaõnnestumise põhjuse.

### Klass `PaymentValidator`

Pakk: `ee.taltech.iti0202.sealed.validator`

Valideerib makseid nende tüübi järgi, kasutades mustrite sobitamise `switch`-avaldist. 
Kuna `Payment` on sealed, on `switch` ammendav ilma `default` haruta.

- `public boolean validate(Payment payment)` - valideerib makse vastavalt tüübile:
  - **CreditCardPayment**: ükski väli ei tohi olla `null`; kaardi number peab olema täpselt 16 numbrit; omaniku nimi ei tohi olla tühi; aegumiskuupäev peab vastama formaadile `MM/YY` (nt `12/26`); CVV peab jääma vahemikku 100–999; summa peab olema positiivne.
  - **BankTransferPayment**: IBAN peab olema pikkusega 15–34 tähemärki; saaja nimi ei tohi olla `null` ega tühi; summa peab olema positiivne.
  - **CryptoPayment**: rahakoti aadress ei tohi olla `null` ega tühi; valuuta peab olema üks toetatud valuutadest (`BTC`, `ETH`, `USDT`); summa peab olema positiivne.

_Vihje: soovitatav oleks luua privaatsed abimeetodid nende kontrollimiseks._

### Klass `FeeCalculator`

Pakk: `ee.taltech.iti0202.sealed.fee`

Arvutab tehingutasud vastavalt maksetüübile, kasutades mustrite sobitamise `switch`-avaldist.

- `public BigDecimal calculate(Payment payment)` - arvutab tasu vastavalt tüübile. Kõik tasud ümardatakse 2 komakohani (`HALF_UP`).
  - **CreditCardPayment**: 1,5% summast + €0,30 fikseeritud tasu.
  - **BankTransferPayment**: €0,50 fikseeritud tasu; summade puhul, mis on €1000 või rohkem, on ülekanne tasuta.
  - **CryptoPayment**: 0,5% summast + võrgutasu valuuta järgi (BTC: €2,50; ETH: €1,00; muu: €0,50).

### Klass `PaymentProcessor`

Pakk: `ee.taltech.iti0202.sealed.processor`

Ühendab valideerimise, tasude arvutamise ja maksete käitlemise.

- `public PaymentResult process(Payment payment)` - käitleb makse:
  - Kui makse on kehtiv, arvutab tasu ja kogusumma (summa + tasu), salvestab makse töödeldud maksete nimekirja ning tagastab `PaymentResult.Success`.
  - Kui makse on kehtetu, tagastab `PaymentResult.Failure`.

- `public List<Payment> getProcessedPayments()` - tagastab muutumatu nimekirja kõigist edukalt töödeldud maksetest sisestamise järjekorras.

## Mall

Ülesande malli leiate selle lehe algusest.
