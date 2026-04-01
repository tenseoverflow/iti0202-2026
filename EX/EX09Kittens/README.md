# EX09 - Kittens

Ülesande kaust: `EX/EX09Kittens`     
Pakk: `ee.taltech.iti0202.kittens`

## Sissejuhatus

Antud ülesande eesmärk on kinnistada PR ülesandes õpitut, täpsemalt siis kordame kõike mis on Java Stream API-ga seotud.

## Kasulikud lingid

1) [Javadoc stream](https://javadoc.pages.taltech.ee/java_other/stream.html).
2) [Collecting Stream Elements into a List](https://www.baeldung.com/java-stream-to-list-collecting)
2) [Javadoc LocalDate](https://javadoc.pages.taltech.ee/java_other/date-time.html)
3) [LocalDate](https://www.javatpoint.com/java-localdate)
4) [Period](https://www.baeldung.com/java-period-duration)
5) [Functional interfaces Javadoc](https://javadoc.pages.taltech.ee/java_other/lambda.html#funktsionaalne-liides)
6) [Ujukomaarvudest Javadocis](https://javadoc.pages.taltech.ee/java_lang/data_types/numeric-types.html#biginteger-ja-bigdecimal-klassid)

## Ülesanne

**NB!** Tuleb ka LX lisaülesanne, kust saab rohkem teada streamidest.

Ülesandeks on kirjutada programm, mis teeb kassipoegade peal statistikat.
Järgnevalt loetletud klassid on teie eest juba valmis tehtud:

- `Gender` - Tähistab kassipoja sugu.
- `Kitten` - Tähistab kassipoega ennast.
    - **NB!** Antud klassis peate määrama `wallet` atribuudi tüübi, `int` selleks kohe kindlalt ei sobi.
    - Siinkohal tuleb meeles pidada, mis andmetüüpe kasutatakse, kui tegemist on rahaga!
- `FreeHealthheckCriteria` - Tähistab kriteeriume, mille järgi otsustatakse, mis kassipojad on lubatud tasuta
  tervisekontrolli.
- `HttpException` - Erind, mis tõstatatakse, kui HTTP-päringuga läks midagi valesti.
- `Response` - HTTP-päringu vastus.

___

Teie peate realiseerima klassi `KittenStatistics`.

**NB! Absoluutselt iga klassi KittenStatistics meetod peab olema realiseeritud kasutades stream'e!
Kui kasvõi ühes on meetodis on kasutatud for/while tsüklit või mõnda muud lahenduskäiku,
saate kogu ülesande eest automaatselt 0 punkti.**

Hoidke meeles järgmised funktsionaalprogrammeerimise põhimõtted:

1) [Immutability](https://www.turing.com/kb/introduction-to-functional-programming#immutability)
2) [Pure functions](https://www.geeksforgeeks.org/functional-programming-pure-and-impure-functions/)
3) [Lazy evaluation (ja kuidas Supplier liides aitab seda saavutada)](https://www.codemotion.com/magazine/backend/lazy-java/)

___

### Klass `KittenStatistics`

`public static Optional<Kitten> findById(List<Kitten> kittens, Long id)` - Tagastab kassipoja, kes vastab antud `id`-le

`public static List<Kitten> findKittensByGender(List<Kitten> kittens, Gender gender)` - Tagastab kõik kassipojad, kes on
antud soost.

`public static Map<Long, Kitten> convertToIdKittenMap(List<Kitten> kittens)` - tagastab Mapi, kus võti on kassi id ja
väärtus on kass ise

`public static List<Kitten> sortKittensYoungerFirst(List<Kitten> kittens)` - Tagastab nimekirja kassipoegadest, mis on
sorteeritud vanuse järgi kasvavas järjekorras

`public static Optional<Kitten> findOldestKitten(List<Kitten> kittens)` - Tagastab nimekirjast kõige vanema kassipoja

`public static List<Kitten> findKittensBornOnDayOfWeek(List<Kitten> kittens, DayOfWeek dayOfWeek)` - leiab kõiki kasse,
kes sündisid nt reedel, olenemata aastast ja kuust

`public static List<Kitten> findKittensBornInMonth(List<Kitten> kittens, Month month)` - leiab kõiki kasse, kes sündisid
nt aprillis, olenemata päevast ja aastast

`public static Set<Kitten> findKittensBornBetween(List<Kitten> kittens, LocalDate minBirthDate, LocalDate maxBirthDate)` -
min ja max on kaasa arvatud

`public static List<Integer> calculateKittensAgesInFullYear(List<Kitten> kittens)`

1) tuleb leida vahet kasside sünniaja ja tänase kuupäeva vahel
2) kui vahe on näiteks 7y 11m 15d, siis peatakse kass 7 aastaseks
3) tänase kuupäeva leidmiseks kasuta LocalDate.now()
4) kutsu LocalDate.now() välja nii vähe kordi kui võimalik!

`public static List<Kitten> findKittensEligibleForFreeHealthCheckup(List<Kitten> kittens, Supplier<Response<FreeHealthcheckCriteria>> httpRequestExecutor)`

Tuleb leida neid kasse, kellele peab pakkuma tasuta terviseülevaatust.
Filtreerimine toimub FreeHealthcheckCriteria kriteeriumite järgi.
Oletame, et httpRequestExecutor on funktsioon, mis pärib need kriteeriumid internetist, nt Tervisekassa APIst.
Järelikult see päring võtab võrreldatavasti palju aega. Seetõttu päringut tuleb teha nii vähe kordi kui võimalik. Muidu,
kui meil on 100 või 1000 kassi, siis tekkivad järgmised probleemid:

1) programm läheb eriti aeglaseks
2) päringute arv võib olla limiteeritud API omanike poolt
3) iga päring võib maksta raha

Kuna httpRequestExecutor teeb http päringu, siis see peab tagastama `Response<FreeHealthcheckCriteria>` objekti.
Vastavalt staatusele tehke järgmist:
Kui `httpStatus == 200`, siis päring õnnestus ja Response bodys on meie soovitud `FreeHealthCheckCriteria` objekt -
selle järgi filtreerige kassid.
Kui `httpStatus != 200`, siis päring ebaõnnestus ja tuleb visata HttpException vastava veakoodiga.

`public static List<Kitten> sortKittensRichestFirst(List<Kitten> kittens, ??? maxLimit)`
tagastab kasse sorteeritud rikkuse järgi
ei arvesta kasse, kes on rikkamad, kui `maxLimit`. Küsimärkide asemele pange sama tüüp, mis valisite kassi "wallet"
väljaks.

- **NB!** Mallis on küll andmetüübiks `int` pandud, kuid see tuleks ära asendada

`public static ??? calculateTotalWealthOfUpToThreeRichestKittens(List<Kitten> kittens)`
summeerib kuni kolme rikkaima kassi raha. Küsimärkide asemele pange sama tüüp, mis valisite kassi "wallet" väljaks.

- **NB!** Mallis on küll andmetüübiks `int` pandud, kuid see tuleks ära asendada