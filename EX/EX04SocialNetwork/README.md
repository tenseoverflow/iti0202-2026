# EX04 - Social Network

Ülesande kaust: `EX/EX04SocialNetwork`       
Pakk: `ee.taltech.iti0202.socialnetwork`

## Sissejuhatus

Antud ülesande eesmärk on õpetada pärilikkuse ning polümorfismi põhimõtted.
Samuti on ülesanne ka näiteks kuidas strukturiseerida oma projekte.

## Kasulikud lingid

- [List ehk järjend](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists)
- [Set ehk hulk](https://javadoc.pages.taltech.ee/v2/materials/datastructures/sets)
- [Sissejuhatus pärilikkusesse](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/inheritance)
- [Alamklass](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/subclass)
- [_super_ võtmesõna](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/super-keyword)
- [Polümorfism](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/polymorphism)
- [Tüübiteisendus pärilikkuse taustal](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/casting)

## Ülesanne

Ülesanne on luua primitiivne sotsiaalvõrgustik, kus inimesed saavad gruppidega liituda ja sõnumeid saata.

**NB!** Osad klassid on mallis tühjaks jäetud ehk need peaksite ise teksti järgi realiseerima.

### Klass `User`

Asukoht: `ee.taltech.iti0202.socialnetwork.user`

Kirjeldab sotsiaalvõrgustiku kasutajat. Kasutajal on kaks omadust: nimi `(name, String)` ja vanus `(age, Integer)`.
Mõned kasutajad ei taha oma vanust avaldada ja seepärast ei ole see väli kohustuslik. Javas seda saab realiseerida
niimoodi, et objekti loomiseks on kaks konstruktorit.

- `public User(String name, Integer age)`
- `public User(String name)`

Kasutaja kohta peab olema võimalik neid omadusi teada saada. Selleks on vaja luua `getterid`.

- `public String getName()` - tagastab nime.
- `public Integer getAge()` - tagastab vanuse. Kui vanust ei ole teada, siis tagastab `null`'i.

- `public void addGroup(Group group)` - lisab grupi kasutaja gruppide hulka.
- `public void removeGroup(Group group)` - eemaldab grupi kasutaja gruppide hulgast.
- `public Set<Group> getGroups()` - tagastab kõik grupid, kus antud kasutaja parasjagu on.

#### int vs Integer

Vanuse jaoks valisime mitte `int` andmetüübi, vaid `Integer` ja sellel on põhjus. Nagu on mainitud, mõni kasutaja ei
taha oma vanust avaldada. Seega peab olema mõni väärtus, mille järgi saaks aru, et inimest kohta ei ole vanust teada.
Selleks väärtuseks valisime `null`'i.

Aga siiski, miks mitte `int`?

Vastus on lihtne: `int` ja teiste **primitiivsete** andmetüübide muutujad ei saa `null` väärtust omada. :)

```java
int a = null; // incompatible types
Integer b = null; // ok
```

What is `null` in Java: https://www.programcreek.com/2013/12/what-exactly-is-null-in-java/

Aga seda lahendust kasutame vaid selles ülesandes. Kuigi vanasti oli normaalne tagastada `null`'i, tänapäeval peetakse
seda pigem halvaks stiiliks.

Stop Returning Null in Java: https://www.codebyamir.com/blog/stop-returning-null-in-java

Järgmistes ülesannetes hakkame ikkagi tagastama `Optional` objekti, kui väärtus võib puududa.

Aga `null` ei kao Javast mitte kuhugi ja seepärast on oluline seda ka õppida.

### Klass `Message`

Asukoht: `ee.taltech.iti0202.socialnetwork.message`

Sõnum, mida kasutaja grupile jagab.

Realiseeri järgmine konstruktor ja getterid:

- `public Message(String title, String message, User author)`

- `public String getTitle()`

- `public String getMessage()`

- `public User getAuthor()`

### Klass `Group`

Asukoht: `ee.taltech.iti0202.socialnetwork.group`

Grupp on inimeste kogum. Gruppi saab inimesi lisada ja sõnumeid kirjutada.

Realiseeri järgmine konstruktor grupi loomiseks:

- `public Group(String name, User owner)`. `name` - grupi nimi. `owner` - grupi omanik ning looja.

Realiseeri `name` ja `owner` väljade jaoks `getterid`. Printsiip on sama nagu getterid nime ja vanuse jaoks `User`
klassis.

Grupi nime ja omanikku peab saama muuta läbi setteri:

- `public void setName(String name)`
- `public void setOwner(User user)` - **NB!** Grupi omanikuks ei saa seada kasutajat, kes ei ole selle grupi liige!
- `public void addUser(User user)` - lisab kasutaja gruppi, kui teda seal ei ole.
- `public List<User> getParticipants()` - tagastab kasutajate järjendi, kes on selle grupiga liitunud. **NB! Grupi
  omanik kuulub ka gruppi ning ta peab ka järjendis olema!**
- `public void publishMessage(Message message)` - meetod sõnumi lisamseks. **Piirang: Lisada saab vaid neid sõnumeid,
  mida on kirjutanud grupi liikmed.** Kui sõnumit saadab inimene, kes ei ole selles grupis, siis ei tohi midagi juhtuda.
- `public List<Message> getMessages()` - tagastab sõnumite järjendi. Järjendis peavad sõnumid olema lisamise
  järjekorras.
- `public void removeUser(User user)` - eemaldab kasutaja grupist. Kui eemaldatakse grupi omanik ja leidub veel teisi
  liikmeid,
  saab grupi uueks omanikuks kõige varem liitunud liige, muul juhul jääb omanik tühjaks (*null*). Grupist peavad
  eemalduma koos kasutajaga ka kõik selle kasutaja poolt saadetud sõnumid nii, et **allesjäävate sõnumite järjekord jääb
  samaks**.
- `public void banUser(User user)` - realiseervad kõik samad tingimused, mis removeUser() puhul. **Lisaks** ei saa
  grupist *ban*-itud
  liiget enam gruppi tagasi lisada. Grupist **saab *ban*-ida ka liikmeid, keda seal hetkel ei ole**.
- `public Set<User> getBannedUsers()` - tagastab kõik antud grupist *ban*-itud liikmed.

### Klass `Feed`

Asukoht: `ee.taltech.iti0202.socialnetwork.feed`

*Feed* on koht, kust saab kasutaja lugeda sõnumeid kõikidest gruppidest, kuhu ta kuulub.

Realiseeri järgmine konstruktor ja getterid:

- `public Feed(User user, Set<Message> messages)`
- `public User getUser()`
- `public Set<Message> getMessages()`

Kindlasti oleks õigem, kui tagastataks sõnumid listis, sest siis on sõnumitel kindel järjekord ja neid saab sorteerida.
Kuna selle ülesande eesmärk on OOP oskusi harjutada, siis see on pigem ebavajalik keerukus.

### Klass `SocialNetwork`

Asukoht: `ee.taltech.iti0202.socialnetwork`

Selles klassis on sotsiaalvõrgustiku loogika.

- Klassis on parameetriteta konstruktor. (Kui te ei initsialiseeri seal väljasid, siis võib selle üldse kirjutamata
  jätta. Sel juhul loob Java kompilaator sellise konstruktori automaatselt.)

Realiseerige järgmised meetodid:

- `public void registerGroup(Group group)` - registreerib grupi sotsiaalvõrgustikus.
- `public Set<Group> getGroups()` - tagastab kõik grupid.
- `public Feed getFeedForUser(User user)` - koostab ja tagastab *Feed*'i kasutaja jaoks. *Feed*'i koostamiseks tuleb
  leida kõik grupid, kuhu antud kasutaja kuulub ning panna nende gruppide sõnumid ühte hulka.
- `public void banUser(User user)` - *ban*-ib kasutaja kõikidest hetkel SocialNetwork-is olevatest gruppidest.

### Klass `Admin`

Asukoht: `ee.taltech.iti0202.socialnetwork.admin`

Lisaks kasutajatele osalevad sotsiaalvõrgustikus ka adminid. Adminid on peaaegu täpselt samasugused nagu
kõik teised kasutajadki (laiendab klassi User). **Eripärad:** Admini nime kuvatakse kujul `(Admin) [nimi]`. Adminitel on
õigus
*ban*-ida kasutajaid tervest sotsiaalvõrgustikust. **NB!** Admin ei saa seda rakendada mõne teise Admini peal! Admineid
on siiski võimalik grupi tasemel eemaldada ja *ban*-ida.

Antud klass peaks laiendama `User` klassi.

Realiseerige klassis järgmised funktsionaalsused:

- Konstruktorid sarnaselt `User` klassile.
- `public void banUserFromSocialNetwork(User user, SocialNetwork socialNetwork)` - Meetod, mis *ban*-ib kasutaja antud
  sotsiaalvõrgustiku kõikidest gruppidest (v.a kui tegemist on Adminiga).
- `public String getName()` - *Override* meetod, mis tagastab Admini nime kujul `(Admin) [nimi]`, ilma [ ] märkideta.
  (**NB!**
  vaata [super](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/super-keyword), [polümorfism](https://javadoc.pages.taltech.ee/v2/materials/oop/inheritance-polymorphism/polymorphism)
  \- *override* meetodis on võimalik kasutada ülemklassi meetodit, kasutades võtmesõna *super*)

## Struktuur

![](https://iti0202.pages.taltech.ee/public/files/ex04_social_network.png)

## Nõuded koodile

- Kõikide väljade nähtavus peab olema `private`, välja arvatud `static final` väljad.
