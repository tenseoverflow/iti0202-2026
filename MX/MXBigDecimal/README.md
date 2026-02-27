# MX - BigInteger ja BigDecimal

Ülesande kaust: `MX/MXBigDecimal`    
Pakk: `ee.taltech.iti0202.bigdecimal`

## Sissejuhatus

Ülesandeks on kirjutada meetodid, kus tehakse ette antud arvutused kasutades BigDecimal-i ja BigInteger-i.

**Enamasti on funktisiooni parameetrid antud int või double väärtusega, ja kohati võivad need numbrid väga suured olla.
Siin tasuks meenutada, mis juhtub siis kui integer väärtus üle enda maksimaalse piiri läheb.**

## Kasulikud lingid

- [Andmetüübid](https://javadoc.pages.taltech.ee/v2/category/andmetüübid-ja-operaatorid)
- [Andmestruktuurid ja kollektsioonid](https://javadoc.pages.taltech.ee/v2/category/andmestruktuurid-ja-kollektsioonid)
- [Meetod Javas](https://javadoc.pages.taltech.ee/v2/category/meetod)
- [BigInteger ja BigDecimal](https://javadoc.pages.taltech.ee/v2/materials/useful-classes/big-numbers)

## Ülesanne

Realiseerige Klass ``BigNumber``:

`BigInteger multiplyBigInteger(int factor1, int factor2)` - Korruta 2 Integer väärtust ja tagasta korrutis
BigIntegerina.

`BigInteger divideBigInteger(BigInteger dividend, int divisor)` - Jaga BigInteger, Integer väärtusega ja tagasta tulemus
BigIntegerina.

`BigInteger addBigInteger(int add1, int add2)` - Liida 2 Integer väätust ja tagasta summa BigIntegerina.

`BigInteger subtractBigInteger(BigInteger minuend, int subtrahend)` - Lahuta Intger väärtus BigIntegeri väärtusest ja
tagasta vahe BigIntegerina.

`BigDecimal multiplyAndRoundBigDecimal(double value, int multiplier, int rounding)` - Korruta double väärtus int
väärtusega, ja ümarda nii mitu koma kohta kui on rounding väärtuses antud. Tagasta tulemus BigDecimalina.

`BigInteger factorial(int n)` - Tagasta n faktoriaal BigIntegerina.

`BigInteger power(int base, int exponent)` - Arvuta base astmes exponent ja tagasta tulemus BigIntegerina.

`boolean isSame(BigDecimal val1, BigDecimal val2, int rounding)` - Ümarda esimene ja teine BigDecimali väärtus nii mitu
koma kohta kui on antud rounding väärtuses. Ja peale seda tagasta, kas need 2 ümardatud väärtust on võrdsed.

`BigInteger fibonacci(int n)` - Leia n-is fibonacci arv ja tagasta see BigIntegerina. Mis on fibonacci arvud saab
lugeda [siit](https://www.mathsisfun.com/numbers/fibonacci-sequence.html).

`BigInteger lucas(int n)` - Leia n-is lucas' arv ja tagasta see BigIntegerina. Mis on lucas' arvud saab
lugeda [siit](https://brilliant.org/wiki/lucas-numbers/)
