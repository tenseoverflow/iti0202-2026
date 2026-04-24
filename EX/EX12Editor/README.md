# EX12 - Editor

Ülesande kaust: `EX/EX12Editor`     
Pakk: `ee.taltech.iti0202.editor`

## Sissejuhatus

Jätkame käitumismustritega tutvumist.
Kui PR ülesandes sai kaetud strateegia ja vaatleja muster, siis EX ülesandes teeme tutvust käsu ja oleku mustriga.
Selles ülesandes rakendate mõlemat mustrit tekstiredaktori näitel, mis toetab _undo_/_redo_ funktsionaalsust ja dokumendi elutsükli haldamist.

## _State_ muster

Olekumustri (_State pattern_) eesmärk on võimaldada objektil muuta oma käitumist vastavalt sisemisele olekule.
Objekti klassist väljaspoolt vaadates tundub, nagu muutuks objekti klass, sest igal olekul on erinev käitumine.
Muster lahendab probleemi, kus objekti käitumine sõltub olekust ja tingimuslauseid on palju.

Olekumuster kapseldab igat olekut eraldi klassi, mis implementeerib ühist liidest.
Kontekst delegeerib olekust sõltuvad operatsioonid aktiivsele olekuobjektile ja oleku muutudes vahetatakse see välja.
See muudab koodi lihtsamini jälgitavaks ja laiendatavaks - uue oleku lisamine ei nõua olemasoleva koodi muutmist.

### Ülesanne

Pakid: `ee.taltech.iti0202.editor`, `ee.taltech.iti0202.editor.state`

Teie ülesandeks on realiseerida tekstiredaktori käsusüsteem, mis võimaldab teksti muutmist ja nende muudatuste tagasivõtmist.
Esmalt implementeerime olekud ära, kuna olek dikteerib hiljem, kas muudatusi on võimalik sisse viia või mitte.

Teile on valmiskujul ette antud järgmised klassid:
- `State` - Abstraktne baasklass kõikidele olekutele
  - Uurige seda klassi, siin on kõik üleminekud esialgselt ära defineeritud, alamklassides peate need vajadusel üle kirjutama.
- `Document` - Dokument, mis hoiab tekstisisu ja olekut

Kirjutage lõpuni järgmised olekuklassid:
- `DraftState` - Mustandiolek
  - `canEdit()` tagastab `true` - mustandit saab muuta
  - `review()` viib dokumendi `ReviewState` olekusse (saadab ülevaatusele)
  - `getStateName()` tagastab `"Draft"`
- `ReviewState` - Ülevaatusel oleva dokumendi olek
  - `canEdit()` tagastab `false` - ülevaatamisel olevat dokumenti ei saa muuta
  - `publish()` viib dokumendi `PublishedState` olekusse
  - `revertToDraft()` tagastab dokumendi `DraftState` olekusse
  - `getStateName()` tagastab `"Review"`
- `PublishedState` - Trükki saadetud olek
  - `canEdit()` tagastab `false` - trükki saadetud dokumenti ei saa muuta
  - `archive()` muudab dokumendi `ArchivedState` olekusse
  - `getStateName()` tagastab `"Published"`
- `ArchivedState` - Arhiveeritud olek
  - `canEdit()` tagastab `false` - arhiveeritud dokumenti ei saa muuta
  - `getStateName()` tagastab `"Archived"`

Visuaalselt dokumendi olekute üleminek toimub järgnevalt:
```
Draft → Review → Published → Archived
  ↑       ↓          
  └───────┘
```

Kogu loogika, mis kontrollib, kas üleminek on lubatud, on kapseldud oleku klassides.
Iga olek teab, millise teise olekusse ta saab liikuda.
Kui keegi proovib teha lubamatut üleminekut (nt. `Draft -> Published` ilma ülevaatuseta), siis tõstatatakse `State` baasklassis `IllegalStateException`.

## _Command_ muster

Käsumuster (_command pattern_) on käitumismuster, mille eesmärk on kapseldada kõik vajalikud andmed ja loogika ühte objekti, et neid hõlpsamalt läbi viia.
See võimaldab parameetriseerida objekte tegevustega, lükata tegevusi järjekorda, logida neid või tagasi võtta (_undo_).
Muster lahendab probleemi, kus on vajalik tagada tegevuste täitmine, tagasivõtmine ja kordamine paindlikul viisil.

Käsumuster eraldab tegevuse kutsuva objekti (_invoker_) konkreetse tegevuse täitjast (_receiver_).
Nii saab sama käsku kasutada erinevates kontekstides ja erinevate täitjate poolt.
Mustri võtmeelement on käsu liides, mille iga konkreetne käsk implementeerib, kapseldes endas kogu vajaliku info tegevuse läbiviimiseks.

### Ülesanne

Pakid: `ee.taltech.iti0202.editor`, `ee.taltech.iti0202.editor.command`

Jätkame tekstiredaktori edasiarendamist, lisades dokumendile elutsükli haldamise.
Dokument liigub läbi erinevate olekute, kus igaühel on erinev käitumine.

Teile on valmiskujul ette antud järgmised klassid:
- `Command` - Liides, mis defineerib `execute()`, `undo()` ja `canExecute()` meetodid
- `Document` - Dokument, mis hoiab tekstisisu ja olekut

Kirjutage lõpuni järgmised käsu klassid:
- `InsertCommand` - Lisab teksti dokumendile kindlasse asukohta
  - Konstruktor võtab sisendiks: `Document document, int position, String text`
  - `execute()` meetod lisab teksti ette antud asukohta
  - `undo()` meetod eemaldab lisatud teksti
  - Peate salvestama lisatud teksti positsiooni ja pikkust, et seda saaks tagasi võtta
  - `canExecute()` peab kontrollima, kas dokumendis on lubatud muudatusi teha
- `RemoveCommand` - Eemaldab teksti dokumendist kindlast vahemikust
  - Konstruktor võtab sisendiks: `Document document, int start, int end`
  - `execute()` meetod eemaldab teksti vahemikust `[start, end)`
  - `undo()` meetod taastab eemaldatud teksti samasse kohta
  - Peate salvestama eemaldatud teksti, et seda saaks tagasi panna
  - `canExecute()` peab kontrollima, kas dokumendis on lubatud muudatusi teha
- `ReplaceCommand` - Asendab teksti kindlas vahemikus uue tekstiga
  - Konstruktor võtab sisendiks: `Document document, int start, int end, String newText`
  - `execute()` meetod asendab teksti vahemikus `[start, end)` uue tekstiga
  - `undo()` meetod taastab originaalse teksti
  - Peate salvestama originaalse teksti, et seda saaks tagasi panna
  - `canExecute()` peab kontrollima, kas dokumendis on lubatud muudatusi teha
- `MacroCommand` - Komposiitmuster käskudele, võimaldab mitut käsku ühendada üheks
  - Klass peab hoidma listi käskudest
  - `void addCommand(Command command)` - Lisab käsu makrosse
  - `execute()` käivitab kõik käsud järjekorras
  - `undo()` võtab kõik käsud tagasi pöördjärjekorras
  - `canExecute()` tagastab `true` ainult siis, kui kõik käsud on täidetavad ja loend ei ole tühi

Kõik käsuklassid peavad jälgima, kas käsk on täidetud või mitte, et vältida vigaseid `undo()` väljakutseid.

Kirjutage lõpuni järgnevad `TextEditor` klassi meetodid:
- `void executeCommand(Command command)` - Käivitab ette antud käsu.
- `void undo()` - Võtab viimase käsu tagasi.
- `void redo()` - Taastab viimase tagasi võetud käsu.

_undo_/_redo_ puhul kui ei ole ühtegi käsku, mida saaks tagasi võtta/taastada, siis peaks tõstatama `IllegalStateException`-i.

Kõik käsuklassid peavad järgima sama struktuuri:
1. Hoidma viidet dokumendile
2. Salvestama vajalikud andmed käsu täitmiseks ja tagasivõtmiseks
3. Jälgima, kas käsk on täidetud (`boolean executed` väli)
4. Kontrollima `canExecute()` meetodis, kas dokumendi olek lubab muudatusi

## Mustrite sünergia

Antud ülesandes rakendatakse kahte mustrit koos:
- **Command** muster tagab, et muudatusi saab teha ja tagasi võtta
- **State** muster kontrollib, millised muudatused on lubatud

Näiteks kui dokument on `PublishedState` olekus, siis kõigi käskude `canExecute()` meetod tagastab `false`,
sest dokumendi olek ütleb, et muutmine pole lubatud (`state.canEdit()` tagastab `false`).
See on hea näide sellest, kuidas disainimustrid täiendavad üksteist ja loovad paindliku, laiendatava süsteemi.
