# PR03 - Scheduler

Ülesande kaust: `PR/PR03Scheduler`         
Pakk: `ee.taltech.iti0202.scheduler`

## Sissejuhatus

Antud nädalal teeme sissejuhatust objektorienteeritud programeerimisse (OOP).
Nädala põhifookuseks saavad:

- Klassid ja objektid
- Kuidas Javas atribuutide/meetodite nähtavus toimib
- Meetodite/Konstruktorite ülekirjutamine/ülelaadimine
- Staatilisus

## Kasulikud materjalid

- [Klassid ja objektid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/classes-and-objects)
- [Konstruktorid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/constructors)
- [Nähtavuse modifikaatorid](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/visibility)
- [this võtmesõna](https://javadoc.pages.taltech.ee/v2/materials/oop/basics/this-keyword)
- [Staatilised meetodid ja muutujad](https://javadoc.pages.taltech.ee/v2/materials/oop/static/static-members)
- [Utiilklassid](https://javadoc.pages.taltech.ee/v2/materials/oop/static/utility-classes)
- [Paketid ja nimeruum](https://javadoc.pages.taltech.ee/v2/materials/oop/structure/packages)
- [Import-laused](https://javadoc.pages.taltech.ee/v2/materials/oop/structure/import-statements)
- [Kollektsioonide sorteerimine](https://javadoc.pages.taltech.ee/v2/materials/datastructures/collections-class#kollektsioonide-sorteerimine-ja-järjestuse-muutmine)

## Ülesanne

- Realiseerida lihtne protsesside haldaja.
- Protsessidel on **nimi**, **prioriteet**, **tööjääk** ja **vanus**.
- Scheduler peab valima järgmise protsessi **kõrgeima prioriteedi alusel**.
- Kui protsess on käidud, suureneb teiste protsesside vanus, et madala
  prioriteediga protsessid saaksid ka lõpuks täidetud.

**NB!** Malli IDEs avades võivad esineda kompileerimisvead.
See on põhjusega tehtud nii.
Kuna nimeruum ei ole teadlik klassidest, mida kasutama peab, siis need peab eraldi sisse importima.
IntelliJ peaks parandust ise soovitama.

### Klass `ee.taltech.iti0202.exam.Main`

Klass mille kaudu saate katsetada, kas põhifunktsionaalsus toimib.

### Klass `Process`

Pakk: `ee.taltech.iti0202.scheduler.process`

Protsessi klass hoiab protsessi andmeid ning teostab töö tegemist ja vananemist.

**Märkus** - `final` märksõna määrab ära, et antud muutujat enam muuta ei saa ning talle peab väärtuse omistama objekti
loomise hetkel.

#### Konstruktorid

- `Process(String name, int priority, int workRemaining)` – määrab nime, prioriteedi ja tööhulga.
- `Process(String name, int priority)` – määrab nime ja prioriteedi; tööhulk vaikimisi 10.
- `Process(String name)` – määrab ainult nime; prioriteet vaikimisi 1 ja tööhulk 10.

#### Meetodid

- `void doWork(int timeSlice)` – vähendab tööhulka määratud aja võrra ja nullib vanuse.
- `void ageProcess()` – suurendab vanust 1 võrra; kui vanus jõuab 3-ni, suurendab prioriteeti 1 võrra ja nullib vanuse.
- `boolean isFinished()` – tagastab, kas töö on lõpetatud.
- `String getName()`, `int getPriority()`, `int getWorkRemaining()`, `int getAge()` – getterid.

### Klass `ProcessScheduler`

Pakk: `ee.taltech.iti0202.scheduler.scheduler`

Scheduler hoiab protsesside järjekorda ja valib järgmise protsessi prioriteedi alusel.

#### Meetodid

- `void addProcess(Process p)` – lisab protsessi schedulerisse.
- `List<Process> getProcesses()` – tagastab koopia protsesside listist.
- `String step()` – teeb ühe ajasammu:
    - valib järgmise protsessi prioriteedi alusel (kõrgeim on eelistatud)
    - vähendab tööhulka ajasammu võrra
    - suurendab teiste protsesside vanust ja vajadusel prioriteeti
    - eemaldab lõpetatud protsessid
    - tagastab protsessi nime, mis sai valitud
- `List<String> runUntilDone()` – käivitab schedulerit kuni kõik protsessid on tehtud; tagastab nimekirja, millises
  järjekorras protsessid jooksutati.
- `int totalWorkRemaining()` – tagastab kõigi protsesside jäänud töö hulga.

### Klass `ProcessUtil`

Pakk: `ee.taltech.iti0202.scheduler.util`

Abiklass protsesside töötlemiseks.

#### Konstruktorid

- Looge klassile privaatne konstruktor, et takistada klassi instantsi loomist.

#### Meetodid

- `static String getProcessTable(List<Process> processes)` – tagastab protsesside tabeli stringina. Kui list tühi,
  tagastab `null`.
- `static List<Process> sortByPriority(List<Process> processes)` – tagastab uue listi, kus protsessid on järjestatud
  prioriteedi järgi (kõrgeim ees). Originaal-listi ei
  muudeta. ([vihje](https://javadoc.pages.taltech.ee/v2/materials/datastructures/collections-class#kollektsioonide-sorteerimine-ja-järjestuse-muutmine))
- `static List<String> extractNames(List<Process> processes)` – tagastab protsesside nimede listi samas järjekorras.
