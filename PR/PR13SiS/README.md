# PR13 - Student Information System

Kaust Git-is: `PR/PR13SiS`         
Pakk: `ee.taltech.iti0202.sis`

## Kasulikud materjalid

- Andmekihi mustrid (Data Layer Patterns)
  - [Data Access Object - DAO](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/data-layer/dao)
  - [Repository](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/data-layer/repository)
  - [Data Transfer Object - DTO](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/data-layer/dto)
- Failioperatsioonid
  - [Sissejuhatus failioperatsioonidesse](https://javadoc.pages.taltech.ee/v2/materials/file-io/introduction)
  - [File klass](https://javadoc.pages.taltech.ee/v2/materials/file-io/file-class)
  - [Path/Files API](https://javadoc.pages.taltech.ee/v2/materials/file-io/paths)
  - [Failist lugemine](https://javadoc.pages.taltech.ee/v2/materials/file-io/reading-files)
  - [Faili kirjutamine](https://javadoc.pages.taltech.ee/v2/materials/file-io/writing-files)
  - [Try-with-resources](https://javadoc.pages.taltech.ee/v2/materials/file-io/try-with-resources)
- [Sõltuvuste süstimine](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/dependency-injection)
- [Kolmekihiline arhitektuur](https://javadoc.pages.taltech.ee/v2/materials/design-patterns/three-layered-architecture)

## Ülesanne

Selle nädala harjutusülesande eesmärk on õppida, kuidas Javas faile käsitleda.
Seda teeme see nädal DAO (_Data Access Object_) ja _Repository_ mustrite näitel.

Selle nädala ülesandeks on realiseerida lihtne, mitmekihiline infosüsteem, kus andmeid hoiustatakse tekstifailis.
Mitmekihilisus tähendab, et süsteem koosneb mitmest kihist, igal neist on kindel ülesanne.
Teie ülesanne on realiseerida nendest kihtidest DAO ja Repository kiht ning lõpuni kirjutada kontrolleri kiht.

## Infosüsteemi arhitektuur

Ülesande käigus tuleb realiseerida lihtne õpilaste infosüsteem, kus andmeid hoiustatakse tekstifailis.
Süsteem on mitmekihiline ehk igal kihil on oma kindel ülesanne:
- **Domain** - Sisaldab ainult andmemudelit ja äriloogikat
- **DAO** - Vastutab andmete lugemine ja salvestamine
- **Repository** - Kasutab DAO'd, et pakkuda äriloogika läbiviimiseks sobivaid meetodeid
- **Controller** - Kasutajaliides, läbi mille päringuid saadetakse.

Lisaks on kasutusel ka DTO'd (_Data Transfer Object_), mille eesmärk on esitada andmeid teatud kujul, peites ebavajalik info ära.

Andmevoog süsteemis liigub järgmiselt:
```
Student (domain) 
   ^
StudentDao (DAO)
   ^  
StudentRepository (Repository)
   ^
StudentController (Controller)
   ^
StudentDto (DTO) [Või mõni muu DTO]
```

Andmed salvestatakse `.txt` faili, mille struktuur on järgmine:
```
id,student code,name,major,subject=grade;subject=grade
```

Näiteks:
```
1,211222,Kree Tiit,Economics,A=5;B=3;C=4
2,211213,Tee Peet,Diplomatics,A=3;D=0
```

## Klasside kirjeldused

### Domeenikiht

Pakk: `ee.taltech.iti0202.sis.domain`

Domeenikiht kirjeldab ära põhiandmed ja äriloogika, kuid ei sisalda tehnilisi detaile nagu näiteks kuidas neid andmeid salvestatakse.
Antud klassid on terviklikult ette antud ning neid muutma ei peaks.

**Student.java** - Kirjeldab tudengit süsteemis.
Tudengil on järgmised tunnused:
- `int id` - Süsteemi sisemine identifikaator, mis ei tohiks avalikuseni jõuda. Id peab olema positiivne.
- `String studentCode` - Martiklinumber, avalik kood, millega saab tudengit tuvastada. Ei tohi tühi olla.
- `String name` - Tudengi nimi. Ei tohi tühi olla.
- `String major` - Tudengi eriala. Ei tohi tühi olla.
- `List<Grade> grades` - Tudengi hinded. Hindeid võib olla 0 või mitu.

Kõikidel eelnevatel väljadel on ka _getter_ meetodid olemas.
Lisaks on klassis ka järgmised meetodid:
- `public void addGrade(String subject, int value)` - Lisab tudengile aine eest hinde. Kui tudengil on juba aines hinne olemas, kirjutatakse vana üle.
- `public double calculateGpa()` - Arvutab välja tudengi keskmise hinde.

**Grade.java** - Kirjeldab üht hinderida (aine=hinne)
Hindel on järgmised tunnused:
- `String subject` - Aine, kus hinne saadi.
- `int value` - Hinde väärtus 0-5 vahemikus.

Kõikidel eelnevatel väljadel on ka _getter_ meetodid olemas.

### DAO kiht

Pakk: `ee.taltech.iti0202.sis.dao`

DAO kiht vastutab ainult andmete salvestamine ja lugemise eest.
Siin äriloogikat ei rakendata.      
`StudentDao` liides on teile ette antud, `FileStudentDao` implementatsiooni peate ise lõpuni kirjutama.

**StudentDao.java** - Liides, mis kirjeldab ära, mis meetodeid peaks iga DAO implementatsioon rakendama.
Meetodid:
- `List<Student> readAll();` - Loeb andmekogumist kõik andmed sisse
- `Optional<Student> findById(int id);` - Otsib andmekogumist tudengi üles süsteemisisese id järgi
- `Optional<Student> findByStudentCode(String studentCode);` - Otsib andmekogumist tudengi üles martiklikoodi järgi
- `void save(Student student);` - Salvestab tudengi andmekogumisse
- `void remove(int id);` - Eemaldab tudengi andmekogumist

**FileStudentDao.java** - StudentDao failipõhine implementatsioon.      
Andmekogumiks on `.txt` lõpuga fail, mis saadakse kätte klassi konstruktorist.
Konstruktor peaks kontrollima, kas fail eksisteerib ning kui seda ei eksisteeri, siis selle looma.      
Klass peab rakendama kõiki meetodeid, mis tulevad `StudentDao` liidesest.

Soovituslik oleks kirjutada ka abimeetodid tudengi faili jaoks vajalikku formaati muutmiseks ning ka vastupidi.
Formaadi leiab ülevaltpoolt "Infosüsteemi arhitektuur" alt.

Kuigi antud ülesandes piirdume ainult failipõhise DAO'ga, siis tulevikus on võimalik lisada muidu DAO implementatsioone, näiteks andmebaasile toetuv DAO.
Kuna järgnevad kihid sõltuvad DAO'st, siis nendel tasemetel ei pea loogikat muutma.

### Repository kiht

Pakk: `ee.taltech.iti0202.sis.repository`

Repository kiht on DAO ja kontrolleri vaheline kiht, mille eesmärk on pakkuda lihtsamat liidest kontrollerile, et läbi viia erinevaid päringuid.
Teie ülesanne on lõpuni kirjutada `StudentRepository` klass.

**StudentRepository.java**      
Klassi konstruktor võtab sisendiks `StudentDao` implementatsiooni.      
Lisaks on klassil järgnevad meetodid:
- `public List<Student> findAllStudents()` - Tagastab andmekogumist kõik tudengid.
- `public Optional<Student> findStudentById(int id)` - Otsib tudengit süsteemisisese id järgi. Kui tudengit ei eksiteeri, tagastatakse tühi `Optional`.
- `public Optional<Student> findStudentByCode(String studentCode)` - Otsib tudengit martiklikoodi järgi. Kui tudengit ei eksiteeri, tagastatakse tühi `Optional`.
- `public List<Student> findStudentsWithGpaAbove(double gpa)` - Tagastab kõik tudengid, kelle keskmine hinne on suurem kui ette antud väärtus.
- `public List<Student> findStudentsInMajor(String major)` - Tagastab kõik tudengid, kelle eriala vastab ette antud väärtusele.
- `public void addGradeToStudent(String studentCode, String subject, int value)` - Lisab või uuendab tudengi hinnet.
- `public void save(Student student)` - Salvestab tudengi andmekogusse.
- `public void delete(Student student)` - Kustutab tudengi andmekogust.
- `public void delete(int id)` - Kustutab ette antud id'ga tudengi andmekogust.
- `public int generateNextId()` - Tagastab järgmise id, mida saab tudengile määrata. See meetod on juba valmis kirjutatud näitena.

### DTO kiht

Pakk: `ee.taltech.iti0202.sis.dto`

DTO kiht on mõeldud andmete liigutamiseks süsteemi ja välise kasutajaliidese vahel, ilma domeeniobjektide avalikuks tehes.
See aitab hoida süsteemi kihte selgelt eraldatuna, aitab peita kriitilist või ebavajaliku infot ning muudab lahenduse paindlikumaks muutustele.

Antud klassid on terviklikult ette antud ning neid muutma ei peaks.

**StudentDto** - Kirjeldab, kuidas tudengi andmeid välises liideses esitatakse      
Antud DTO'l on järgnevad väljad:
- `String studentCode` - Tudengi martiklikood.
- `String name` - Tudengi nimi.
- `String major` - Tudengi eriala.
- `List<GradeDto> grades` - Tudengi hinded.
- `double gpa` - Tudengi keskmine hinne.

**StudentCreationDto** - Kasutatakse uue tudengi loomiseks      
Antud DTO'l on järgnevad väljad:
- `String studentCode` - Loodava tudengi martiklikood.
- `String name` - Loodava tudengi nimi.
- `String major` - Loodava tudengi eriala.

**GradeDto** - Kirjeldab, kuidas hinnet välises liideses esitatakse     
Antud DTO'l on järgnevad väljad:
- `String subject` - Õppeaine nimi.
- `int value` - Saadud hinne.

**AddGradeDto** - Kasutatakse hinde lisamiseks või uuendamiseks     
Antud DTO'l on järgnevad väljad:
- `String studentCode` - Tudengi martiklikood.
- `String subject` - Õppeaine nimi.
- `int value` - Saadav hinne.

Antud ülesandes on DTO klassid realiseeritud `record` tüüpidena, kuna siin DTO'd on lõplikud ning nendes olevad andmed ei muutu.    
Olukorras kus DTO'd peab saama muuta (näiteks vormi täitmise käigus), siis tuleks kaaluda tavapäraste klasside kasutust.
Samuti tuleb meeles pidada, et record-i puhul tuleb kõik väljad väärtustada konstruktoris.
See tähendab, et kui DTO-s on valikulised väljad, mida ei pruugita kohe määrata, siis sobib paremini tavaline klass.

### Kontrolleri kiht

Pakk: `ee.taltech.iti0202.sis.controller`

Kontrolleri kiht vastutab kasutajapäringute vastuvõtmise ja sobivate meetodite väljakutsumise eest.     
Kontrolleri meetodid võtavad sisendiks DTO'sid, mis on mõeldud spetsiaalselt kontrolleri ja välise kasutajaliidese vaheliseks andmevahetuseks.
See võimaldab hoida domeeniobjektid ja sisendandmed lahus.

**StudentController.java**      
Klassi konstruktor võtab sisendiks `StudentRepository` klassi instantsi.        
Osad meetodid on näitena ette tehtud.
Klassil on järgnevad meetodid:
- `public void createStudent(StudentCreationDto creationDTO)` -  Loob uue tudengi ja salvestab süsteemi. Antud meetod on näidisena ette tehtud.
- `public void addGradeToStudent(AddGradeDto dto)` - Lisab või uuendab tudengi hinnet.
- `public Optional<StudentDto> getStudentByCode(String studentCode)` - Tagastab tudengi martiklikoodi alusel. Kui tudengit ei eksisteeri, tagastatakse tühi `Optional`.
- `public List<StudentDto> getAllStudents()` - Tagastab kõik tudengid.
- `public List<StudentDto> getStudentsWithGpaAbove(double gpa)` - Tagastab tudengid, kelle keskmine hinne on suurem kui ette antud väärtus.
- `public List<StudentDto> getStudentsInMajor(String major)` - Tagastab tudengid, kelle eriala vastab ette antud väärtusele.
- `public void deleteStudentByCode(String studentCode)` - Kustutab tudengi martiklikoodi alusel.

Soovituslik oleks siin kirjutada abimeetod `Student -> StudentDto` konverteerimiseks.
See lihtsustab Java Stream API kasutamist meetodites, kus on vaja teisendada mitut objekti korraga (map funktsiooniga).
