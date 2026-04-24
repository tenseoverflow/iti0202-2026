# PR12 - Behavioral Patterns

Kaust Git-is: `PR/PR12BehavioralPatterns`         
Pakk: `ee.taltech.iti0202`

## Sissejuhatus
 
Sel nädalal jätkame disainimustritega. 
Kui eelmisel nädalal tutvusime loovmustritega, siis antud nädala teemaks on käitumismustrid.
Käitumusmustrid tegelevad sellega, kuidas objektid omavahel suhtlevad ja koostööd teevad.
Iga järgneva mustri eesmärk on kirjeldada kindlat viisi, kuidas vastutused ja tegevused objektide vahel jaotada.
Tulemusena muutub süsteem paindlikumaks, lihtsamini laiendatavaks ja kergemini hallatavaks.

Erinevalt loovmustritest, mida GoF raamatu järgi on viis tükki, siis käitumismustreid on 11 tükki.
Sellest tulenevalt tutvume ainult nelja enimkasutatava mustriga, milleks on:
- Strategy
- Observer
- Command
- State

Esimesed kaks läbime siin PR ülesandes veebipoe maksesüsteemi ja tellimuste näitel. 
Viimased kaks mustrit võtame ette EX ülesandes.

## Strateegia muster (_Strategy pattern_)

Strateegia mustri eesmärk on kapseldada erinevad algoritmid või käitumised ning teha need omavahel vahetatavaks _runtime_ ajal.
Kontekst ei pea teadma, millist konkreetset implementatsiooni kasutatakse, vaid saab seda valida jooksvalt.     
See muudab süsteemi paindlikumaks, kuna uusi strateegiaid saab lisada ilma olemasolevat koodi muutmata.
Tuleb vaid luua uus klass, mis realiseerib vajaliku algoritmi või käitumise liidese.
Seda mustrit kasutatakse sageli olukordades, kus objektide käitumine võib sõltuda kontekstist või kasutaja valikust, ning kus soovitakse järgida avatud/suletud põhimõtet.

Strateegia muster võib meenutada kümnendal nädalal õpitud sõltuvuste süstimise (_dependency injection_)
mustrit.
Peamine erinevus on eesmärgis: Strategy rõhutab algoritmi dünaamilist vahetamist _runtime_ ajal,
kuid DI eesmärk on vähendada sõltuvusi ja parandada testitavust.
Tehniliselt kasutab Strategy DI-d, kuid lisab võimekuse käitumist paindlikult muuta.

### Ülesanne

Pakid: `ee.taltech.iti0202.cart`, `ee.taltech.iti0202.payment`

Teie ülesandeks on realiseerida veebipoe ostukorvi maksesüsteem.        
Veebipoodides on tavaks, et tellimuse eest saab maksta erinevaid makseviise kasutades, nagu näiteks pangaülekanne, PayPal jne.
Igal makseviisil on oma loogika taga, alustades valideerimisest kuni makse läbiviimiseni.

Teile on valmiskujul ette antud _record_ klassid `Item` ja `PaymentResult`, mis tähistavad ostukorvis olevat toodet ning makse tulemust.

Pakist `ee.taltech.iti0202.payment.strategy` leiate `PaymentStrategy` liidese, mis tähistab makseviisi ning meetodeid, mida kõik makseviisid peavad implementeerima.
Meie veebipood toetab nelja makseviisi: Pangaülekannet (`BankTransferPayment`), krediitkaarti (`CreditCardPayment`), krüptovaluutat (`CryptoPayment`) ning PayPal-i (`PayPalPayment`).      
Teie eest on juba valmis tehtud `CryptoPayment` klass, et saaksite tutvuda, mida `processPayment()` meetod tegema peaks.        
Teie ülesandeks on lõpuni kirjutada ülejäänud kolme makseviisi strateegia `processPayment()` meetod.
Selle meetodi eesmärk on valideerida, kas ette antud andmed on korrektsed ning siis makse läbi viia (simuleeritult).
Abivahenditena võite kasutada ette antud abimeetodeid, mis igal strateegial on olemas - tutvuge nendega!      
Iga strateegia makse meetod käitub osaliselt erineval kujul:
- `BankTransferPayment` puhul peab läbima järgmisi tegevusi:
  - Valideerima IBAN aadressi
    - Kui IBAN pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid IBAN format"`
  - Valideerima kasutaja omaniku nime
    - Kui kasutaja pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid account holder name"`
  - Tagastama eduka `PaymentResult`-i järgmises formaadis:
    - `"Bank transfer of %.2f€ initiated to %s (%s). Processing time: 1-3 business days"`
    - _Placeholder_'ite asemel peavad olema: Maksesumma, obfuskeeritud IBAN, panga nimi.
- `CreditCardPayment` puhul peab läbima järgmisi tegevusi:
  - Valideerima kaardinumbrit
    - Kui kaardinumber pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid card number"`
  - Valideerima kontrollkoodi ehk CVV-d
    - Kui CVV pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid CVV code"`
  - Kontrollima, kas kaart on aegunud
    - Kui kaart on aegunud, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Card has expired or invalid expiry date"`
  - Valideerima omaniku nime
    - Kui omaniku nimi pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid cardholder name"`
  - Tagastama eduka `PaymentResult`-i järgmises formaadis:
    - `"Payment of %.2f€ processed successfully using card %s"`
    - _Placeholder_'ite asemel peavad olema: Maksesumma, obfuskeeritud kaardinumber.
- `PayPalPayment`
  - Valideerima kasutaja e-mail aadressi
    - Kui e-mail aadress pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid PayPal email address"`
  - Valideerima kasutaja parooli
    - Kui parool pole valiidne, tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Invalid password"`
  - Tagastama eduka `PaymentResult`-i järgmises formaadis:
    - `"PayPal payment of %.2f€ processed successfully for %s"`
    - _Placeholder_'ite asemel peavad olema: Maksesumma, obfuskeeritud e-mail aadress.

Ning kõikide makseviiside ühine osa on:
- Kontrollida, kas makstav summa on suurem kui 0
  - Vastasel juhul tuleb tagastada `PaymentResult` järgneva sõnumiga: `"Amount must be greater than zero"`
- Genereerida ülekande id (`generateTransactionId()`)
- Andmete obfuskeerimine (_masking_)


Klass `ShoppingCart` on antud teile ette poolikul kujul.
See klass tähistab kasutaja ostukorvi.
Ostukorvil on tooted, mis sinna sisse on pandud, ning makse strateegia ehk makseviis, mida kasutada ostukorvi eest tasumiseks.
Samuti on võimalik siin alustada _checkout_ protsessi ehk oma ostukorvi eest maksta.
Teie ülesandeks on lõpuni kirjutada järgmised meetodid:
- `void setPaymentStrategy(PaymentStrategy paymentStrategy)` - Määrab ära, millist makseviisi kasutada ostukorvi eest tasumiseks.
- `PaymentResult checkout()` - Viib läbi ostukorvi eest tasumise, kasutades eelnevalt ette antud makseviisi.
  - Kui ostukorvi sisu on tühi, tuleb tõstatada `IllegalStateException` sõnumiga `"Cannot checkout with empty cart"`
  - Kui makseviisi pole määratud, tuleb tõstatada `IllegalStateException` sõnumiga `"Payment strategy not set. Please select a payment method."`

Kui tulevikus on soov uusi makseviise lisada, piisab ainult uue strateegia alamklassi loomisest.

### Ostukorvist tellimuseks

Nüüd, kui ostukorvi maksesüsteem on valmis, ühendame selle tellimuste süsteemiga.
Eduka makse tulemusena peaks ostukorv muutuma tellimuseks, mida saab hiljem jälgida.

Kirjutage lõpuni `ShoppingCart` klassist järgmine meetod:
- `Order placeOrder()` - Viib läbi makse ja loob tellimuse.
  - Kutsub välja `checkout()` meetodit, et makse teostada
  - Kui makse ebaõnnestub (st `PaymentResult.success()` on `false`), tuleb tõstatada `IllegalStateException` sõnumiga `"Payment failed: "` + makse sõnum
  - Eduka makse korral luuakse uus `Order` objekt ostukorvi toodetega ja makse tulemusega
  - Pärast tellimuse loomist tühjendatakse ostukorv
  - Tagastatakse loodud tellimus

See meetod seob strateegiamustri vaatlejamustriga - makse tulemusena tekib tellimus, mille olekumuutusi saavad vaatlejad jälgida.

## Vaatleja muster (_Observer pattern_)

Vaatleja mustri eesmärk on luua üks-mitmele seos objektide vahel, kus ühe objekti seisundi muutumisel teavitatakse automaatselt kõiki temast sõltuvaid objekte.
Subjekt (_subject_) ei pea teadma, kes täpselt teda jälgivad ega mida nad teevad - ta lihtsalt teavitab kõiki registreeritud vaatlejaid (_observers_) muudatustest.         
See lahendab probleemi, kus paljud objektid (vaatlejad) peavad reageerima ühe objekti (subjekti) muutustele, ilma et tekiks tihe sõltuvus nende vahel.
Tulemusena on süsteem paindlikum ja järgib avatud/suletud põhimõtet - uusi vaatlejaid saab lisada ilma subjekti koodi muutmata.

Seda mustrit kasutatakse tihti sündmuste-põhistes süsteemides (_Event driven systems_), teavituste saatmisel või olukordades, 
kus mitmed komponendid peavad olema sünkroniseeritud ühe andmeallika muutustega.

### Ülesanne

Pakk: `ee.taltech.iti0202.order`

Jätkame eelmises ülesandes loodud veebipoe süsteemi edasiarendamist.        
Eduka makse tulemusena muudetakse ostukorv tellimuseks.
Tellimusega on seotud erinevad teenused, nagu näiteks teavitussüsteemid, laosüsteemid, analüütika jms.
Kui tellimuses staatus või mõni muu muudatus tehakse, peaksid kõik need süsteemid sellest teadlikud olema.

Pakis `ee.taltech.iti0202.order.observer` on erinevad vaatlejad, mis implementeerivad `OrderObserver` liidest.
`EmailNotifier` ja `SMSNotifier` on teavitusteenused, mis tellimuse staatuse muutusel annab sellest kliendile teada.
`InventorySystem` on laosüsteem.
Teie eest on valmis tehtud `EmailNotifier`, et saaksite tutvuda vaatleja ülesannete ja põhimõttega.

Kirjutage lõpuni `SMSNotifier` ja `InventorySystem`. Mõlema puhul peate lõpuni kirjutama `onOrderStatusChanged()` meetodi.
`SMSNotifier` puhul:
- Iga staatuse muutuse korral peab kliendile sõnumi välja saatma järgnevas formaadis:
```
[SMS]
To: {phoneNumber}
Message: {message}

```
Sõnumi jaoks on olemas abimeetod `String getSMSMessage(Order order, OrderStatus status)`        

`InventorySystem` puhul:
- Kui tellimus kinnitatakse (staatuseks saab `CONFIRMED`), siis tuleb tooted broneerida, et teised ei saaks neid tellida.
- Kui tellimus tühistatakse (staatuseks saab `CANCELLED`) ning tooteid pole veel välja saadetud, siis tagastatakse tooted lattu ning broneering tühistatakse.

Kirjutage lõpuni `Order` klassist järgmised meetodid:
- `void addObserver(OrderObserver observer)` - Lisab tellimusele vaatleja
  - Null vaatlejaid ega duplikaate ei tohi lisada
- `void removeObserver(OrderObserver observer)` - Eemaldab vaatleja tellimuselt
- `void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus)` - Teavitab kõiki vaatlejaid oleku muudatustest
- `void setStatus(OrderStatus newStatus)` - Määrab tellimusele uue staatuse ning teavitab kõiki vaatlejaid muudatusest.
  - Uus staatus ei tohi olla `null` ning üleminek peab valiidne olema
    - Kui staatus on `null`, visata `IllegalArgumentException` sõnumiga `"Status cannot be null"`
    - Kui üleminek pole valiidne, visata `IllegalStateException` sõnumiga `"Cannot transition from %s to %s"
  - Viimase kontrollimiseks saate kasutada `isValidTransition` abimeetodit.