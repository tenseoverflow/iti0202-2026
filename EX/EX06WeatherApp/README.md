# EX06 - Weather App

Ülesande kaust: `EX/EX06WeatherApp`      
Pakk: `ee.taltech.iti0202.weatherapp`

## Kasulikud lingid

- [Geneerilised tüübid (generics)](https://javadoc.pages.taltech.ee/v2/category/geneerilised-tüübid-generics)
  - [Sissejuhatus geneerilistesse tüüpidesse](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/introduction)
  - [Geneerilised klassid](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/generic-classes)
  - [Geneerilised liidesed](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/generic-interfaces)
  - [Tüübiparameetri piirangud](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/bounded-type-parameters)
  - [Wildcards](https://javadoc.pages.taltech.ee/v2/materials/oop/generics/wildcards)
- [var - tüübi tuletamine](https://javadoc.pages.taltech.ee/v2/materials/oop/var)
- [Record klass](https://javadoc.pages.taltech.ee/v2/materials/oop/records)
- [Abstraktsioon](https://javadoc.pages.taltech.ee/v2/category/abstraktsioon)
- [Pärilikkus ja polümorfism](https://javadoc.pages.taltech.ee/v2/category/pärilikkus-ja-polümorfism)

## Sissejuhatus

Selle nädala EX ülesanne keskendub materjali kordamisele, mis viimase
kuue nädala jooksul läbinud oleme. Seda teeme ilmaprognoosi rakenduse
loomise näitel.

## Rakenduse üldine arhitektuur

Siin ülesandes kasutame heksagonaalset arhitektuuri, mis on ka tuntud
portide ning adapterite arhitektuuri nime all.

Selle ideeks on, et rakendusel on olemas tuum, mis teeb kõige
olulisemat ning keerulisemat asja. Selle ülesande puhul on see
`ForecastSystem`. Tuumal on olemas sisend- ning väljundpordid. Kogu
suhtlus välise maailmaga käib ainult läbi portide. Tuum ootab sisendit
läbi sisendportide ühes kindlas formaadis ning tagastab oma töö
tulemust ainult läbi väljundpordi ühes kindlas formaadis.

On arusaadav, et need formaadid, mida tuum ootab ning tagastab, on
tuuma jaoks kõige mugavamad. Kuid need ei pruugi olla kõige mugavamad
kasutajate jaoks. Siin tulevad mängu adapterid, mis arhitektuuri mõttes
võivad olla paigutatud enne sisendporte ja-või pärast väljundpordi.
Nemad võtavad andmeid "imelikul" kujul ning teisendavad need nii, et
sobida arhitektuuri järgmise komponendi liidesega.

## Mis toimub tuumas?

Kui andmed satuvad sisendportidesse, siis teavitatakse nn agregaatorit,
mis koondab andmeid ühte kohta. Hiljem, kui kutsutakse välja
`ForecastSystem`-i meetod `forecast`, siis need andmed antakse edasi
`ForecastEngine`-ile, mis teeb rehkendusi, ning kirjutab oma töö
tulemuse väljundpordisse.

Agregaatori teavitamiseks meie kasutame Vaatleja (`Observer`)
disainimustri. Seda tihti kasutatakse sündmustepõhistes süsteemides
(_event-driven systems_). Sellest saate rohkem teada hiljem sellel
kursusel!

## Ülesande kirjeldus

Teie ülesandeks on realiseerida terve _pipeline_: andmete tekitamine,
nende teisendamine mugavamale kujule, andmete agregeerimine ning
lõpuks ilma ennustamine.

### Liides `Sensor`

Asukoht: `ee.taltech.iti0202.weatherapp.sensor`

Selleks, et ilma ennustada, on vaja erinevaid andmeid. Neid saab
anduritelt. On olemas `Sensor<T>` liides, mida teil on vaja
implementeerida.


### Klass `FahrenheitTemperatureSensor`

Asukoht: `ee.taltech.iti0202.weatherapp.sensor`

Klass `FahrenheitTemperatureSensor` võtab antud _sample_-i ning
teisendab ta Fahreheit ühikuteks. Tagastab `Integer`.

### Klass `OffsetPressureSensor`

Asukoht: `ee.taltech.iti0202.weatherapp.sensor`

Klass `OffsetPressureSensor` võtab antud _sample_-i ning
lahutab sellest 10_000. Tagastab `Integer`.

### Klass `ReversedStringHumiditySensor`

Asukoht: `ee.taltech.iti0202.weatherapp.sensor`

Klass `ReversedStringHumiditySensor` võtab antud _sample_-i, teeb
sellest `String` tüüpi objekti ning tagastab selle vastupidises
järjekorras. Näiteks, kui sisendiks on 50, siis tulemuseks on "05".

### Liides `Adapter`

Asukoht: `ee.taltech.iti0202.weatherapp.adapter`

Vaadates `InputPort` ja `Port` liideseid, mis asuvad pakis
`ee.taltech.iti0202.weatherapp.port`, saame teada, et tuuma sisendiks
peab olema `Measurement` tüüpi objekt. Vaadake see läbi
pakis `ee.taltech.iti0202.weatherapp.measurement`.

### Liides `Measurement`

Asukoht: `ee.taltech.iti0202.weatherapp.measurement`

On vaja luua adapterid, mis teisendavad andurite andmeid `Measurement`
objektideks. Meil on olemas väga üldine liides `Adapter`, mis saab
sisendiks mistahes tüüpi `I` objekti ning tagastab mistahes tüüpi `O`
objekti. Seda saame veidi kitsendada, kuna me teame, et sisendport
töötab ainult `Measurement` tüüpi objektidega.

### Liides `RawDataAdapter`

Asukoht: `ee.taltech.iti0202.weatherapp.adapter`

On olemas `RawDataAdapter` liides, mis laiendab (`extends`) `Adapter`
liidest. Osa `RawDataAdapter<I, O extends Measurement>` paneb kitsenduse
sellele, mida tohib tagastada `RawDataAdapter`-it implementeerivad
klassid:

### Klass `TemperatureAdapter`

Asukoht: `ee.taltech.iti0202.weatherapp.adapter`

`TemperatureAdapter` tagastab `TemperatureMeasurement`, teisendab
  temperatuuri fahrenheit ühikutest celsius ühikutesse.

### Klass `PressureAdapter`

Asukoht: `ee.taltech.iti0202.weatherapp.adapter`

`PressureAdapter` tagastab `PressureMeasurement`, liidab saadud
  sisendile 10_000 juurde.

### Klass `HumidityAdapter`

Asukoht: `ee.taltech.iti0202.weatherapp.adapter`

`HumidityAdapter` tagastab `HumidityMeasurement`, pöörab saadud
  stringi ümber ning konverteerib selle arvuks. Kui sisendiks on "05",
  siis see tagastab 50.

Põhimõtteliselt on need sensorite teisenduste pöördteisendused.

NB! Kuna `FahrenheitTemperatureSensor` ning `TemperatureAdapter`
mõlemad teevad täisarvude jagamist, siis ei pruugi adapteri teisendus
alati anda sama arvu, mis oli anduri sisendiks. Selline käitumine on
oodatud ning selle ülesande testid võtavad seda arvesse.

### Liides `Port`

Asukoht: `ee.taltech.iti0202.port`

Nüüd on andmed õigel kujul ning neid saab portidesse saata.
Sisendandmete saatmise eeskirja kirjeldavad `Port<T>` liides ning
selle kitendus `InputPort<T extends Measurement>` liides. Sisendpordi
klassil `InputPortImpl` on 2 peamist meetodit:

- `writeTo`, millega andmeid pordisse kirjutatakse. See meetod
  salvestab viimasena kirjutatud `Measurement` objekti.

- `readFrom`, mis tagastab viimasena salvestatud objekti.

### Liides `InputPort`

Asukoht: `ee.taltech.iti0202.port`

Lisaks sellele `InputPort` laiendab ka `Observable` liidest. Sellega
sisendpordile tuleb kaasa veel 2 meetodit:

- `registerObserver`, mis saab `Observer` tüüpi objekti ning salvestab
  seda. NB! Vaatlejat võib olla mitu tükki, kasutage sobivat
  andmestruktuuri.

- `notifyObserver`, mis kutsub välja `onDataAvailable` meetodit
  igal vaatleja objektil. Seda meetodit peab port ise välja kutsuma
  siis, kui ta uued andmed kätte saab.

Paneme tähele, et vaatluse all olev objekt ehk sisendport ei tea
mitte midagi sellest, mida vaatleja teeb. Pordi ülesandeks on
ainult teavitada vaatlejaid. Vaatlejad ise otsustavad, mis nad
sellega teevad.

### Liides `OutputPort`

Asukoht: `ee.taltech.iti0202.port`

Väljundpordiga on lugu palju lihtsam. `OutputPort` liides ütleb,
et väljundport ainult töötab `Forecast` tüüpi objektidega. Klassil
`OutputPortImpl` on ainult 2 meetodit: `writeTo` ning `readFrom`,
mis töötavad samamoodi nagu sisendpordil.

### Klass `SimplePortAaggregator`

Asukoht: `ee.taltech.iti0202.forecast.aggregator`

Järgmisena tuleb `SimplePortAaggregator` klass, mis implementeerib
`Aggregator` ning `Observer` liideseid. Tema ülesandeks on koondada
andmeid, kui ta saab teavitusi portidelt.

Selle meetodid:

- `SimplePortAggregator` - konstruktor, mis saab sisendiks 3 erinevat
  porti: õhu temperatuuri, niiskuse ning rõhu pordid. On mõistlik kohe
  konstruktoris agregaatori vaatlejana registreerida.

- `onDataAvailable` - seda meetodit kutsuvad välja pordid, kui nad
  uued andmed kätte saavad. Agregaator võtab andmed igast pordist.
  Kui vähemalt üks port tagastab `null`-i, siis see meetod ei tee midagi.
  Muul juhul agregaator loob uue `EngineInput` objekti ning salvestab
  selle listi.

- `getData` - tagastab koopia sellest `EngineInput` listist, mis
  hetkel agregaatoris salvestatud on ning teeb selle listi tühjaks.
  Näiteks, kui hetkel on agregaatoris 10 objekti, siis see tagastab
  listi nende objektidega ja pärast tagastamist on agregaatoris
  0 objekti.

### Abstraktne klass `SimplePortAaggregator`

Asukoht: `ee.taltech.iti0202.forecast.engine`

`ForecastEngine` on abstraktne klass, mis defineerib, kuidas peaks
töötama iga `ForecastEngine`-i konstruktor.

### Klass `NaiveForecastEngine`

Asukoht: `ee.taltech.iti0202.forecast.engine`

Seda klassi laiendab `NaiveForecastEngine`. Tema ainukeseks meetodiks
on `forecast`. See võtab agregaatorilt andmed. Kui saadud list on
tühi, siis meetod viskab `RuntimeException`-i. Muul juhul see arvutab
andmete aritmeetilise keskmise ehk väljundiks on `Forecast` tüüpi
objekt, mille sees on andmete põhjal saadud keskmine õhutemperatuur,
rõhk ja niiskus.

### Klass `ForecastSystem`

Asukoht: `ee.taltech.iti0202.forecast`

`ForecastSystem` on viimane klass selles ülesandes. Sellel on
konstruktor, mis saab `ForecastEngine`-i ning `OutputPort`-i.
Selle meetod `forecast` paneb _engine_-i tööle ning kirjutab selle
väljundi väljundpordisse.

Kui meil oleks veel _timer_, mis näiteks iga tunni tagant kutsuks
välja `ForecastSystem`-i `forecast` meetodit ning väljundport oleks
ise `Observable`, mis teavitaks kõiki kasutajaid, siis meil võiks
tekkida päris huvitav väike projekt!
