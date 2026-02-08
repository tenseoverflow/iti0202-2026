# EX02 - Web Browser

Ülesande kaust: `EX/EX02WebBrowser`     
Pakk: `ee.taltech.iti0202.webbrowser`

## Sissejuhatus

Ülesandeks on programmeerida veebibrauseri URL-ide haldamise programm, mille käigus õpime kasutama erinevaid
andmestruktuure Javas.

## Ülesanne

Sinu tehtud rakendus peab suutma igal ajahetkel tagastada URL-i kus sa hetkel viibid.
Mõtle sellest kui aadressiribast Chrome, Firefox jne brauserites.
Selle jaoks on loodud malli meetod `getCurrentUrl()`, mis tagastab sõnena hetkel brauseris lahti oleva URL-i.

Vaja on programmeerida kõik brauseritele omased tegevused, nagu kodulehe nupp, ajalugu,
edasi, tagasi, lemmiklehtede lisamine ja vaatamine.

Kodulehe (**homepage**) algväärtuseks on "google.com".

Lisaks on vaja programmeerida võimalus igal ajahetkel minna suvalisele URL-ile.
Selleks on loodud malli meetod `goTo(String url)`.

Programmi toimimise näited:

```
getCurrentUrl() - > "google.com"
setHomePage("neti.ee")
goTo("facebook.com")
back()
back()
getHistory() - > [google.com, facebook.com, google.com]
```

```
setHomePage("neti.ee")
goTo("facebook.com")
forward()
forward()
getHistory() - > [google.com, facebook.com]
```

```
setHomePage("neti.ee")
goTo("facebook.com")
back()
homePage()
forward()
browser.getHistory() - > [google.com, facebook.com, google.com, neti.ee]
```

```
getCurrentUrl() - > "google.com"
setHomePage("neti.ee")
goTo("facebook.com")
getCurrentUrl() - > "facebook.com"
goTo("google.com")
getCurrentUrl() - > "google.com"
back()
getCurrentUrl() - > "facebook.com"
addAsBookmark()
forward()
getCurrentUrl() - > "google.com"
homePage()
getCurrentUrl() - > "neti.ee"
addAsBookmark()
getBookmarks() - > [facebook.com, neti.ee]
getHistory() - > [google.com, facebook.com, google.com, facebook.com, google.com, neti.ee]
```

Nagu ka päris brauseris tuleb ka sinul salvestada kogu ajalugu külastatud lehtedest ja seda peab olema
võimalik vaadata igal ajahetkel läbi meetodi `getHistory()`, mis tagastab listi URL-idest (sõnede kujul).

Brauseris peab olema võimalik ka igal hetkel statistikat vaadata meetodiga `getTop3VisitedPages()`,
mis tagastab sõne kujul top 3 külastatud lehte koos nende külastamise arvuga.
Sõne peab olema vormindatud nõnda et välja printides näeks ta välja selline:

```
taltech.ee - 5 visits
facebook.com - 3 visits
google.com - 1 visit
```

Kui mitut lehte on külastatud sama arv kordi, siis nende järjestus on sama nagu oli ajaloo (*history*) järjekord.
Näiteks kui peale avalehe "google.com" külastati veel lehte "facebook.com", siis järjestus on järgmine:

```
  google.com - 1 visit
  facebook.com - 1 visit
```

Kasuta ülesande lahendamiseks kõige sobivamaid andmestruktuure. Vale andmestruktuuri valimine võib teha ülesande
lahendamise keerulisemaks.
Mõtte jooksma saamiseks on meil javadocis järgnevad artiklid erinevate andmestruktuuride kohta:

- [Sissejuhatus kollektsioonidesse](https://javadoc.pages.taltech.ee/v2/materials/datastructures/introduction)
- [List ehk järjend](https://javadoc.pages.taltech.ee/v2/materials/datastructures/lists)
- [Set ehk hulk](https://javadoc.pages.taltech.ee/v2/materials/datastructures/sets)
- [Map ehk kujutis](https://javadoc.pages.taltech.ee/v2/materials/datastructures/maps)
- [Pinud ja järjekorrad](https://javadoc.pages.taltech.ee/v2/materials/datastructures/queue-stack)
- [Collections klass](https://javadoc.pages.taltech.ee/v2/materials/datastructures/collections-class)

Antud artiklites on välja toodud ka erinevad implementatsioonid iga andmetüübi kohta.
Nendega tutvumine võib antud ülesandes kasuks tulla

## Mõned täpsustused brauseri kohta:

- Kui lähed samalt leheküljelt uuesti samale leheküljele, siis ajalugu ei muutu ja külastuste arv ei muutu:

```
goTo("google.com")
goTo("google.com")
getHistory() - > ["google.com"]
getTop3VisitedPages() -> google.com - 1 visit
```

- back() ja forward() lisavad ajalukku uue külastuse:

```
goTo("neti.ee")
goTo("facebook.com")
back()
forward()
getHistory() -> ["google.com", "neti.ee", "facebook.com", "neti.ee", "facebook.com"]
getTop3VisitedPages() -> neti.ee - 2 visits
                         facebook.com - 2 visits
                         google.com - 1 visit
```

- Tagasi- ja edasi-liikumise võimalused:
    - `forward()` saab edasi liikuda ainult nendele lehtedele, mille juurest me oleme juba tagasi `back()` läinud.
    - Vahetult peale `goTo()` välja kutsumist ei saa edasi `forward()` liikuda.
    - `back()` liigub alati tagasi sellele leheküljele, kus ta enne sellele leheküljele saamist oli.
    - Kui `back()` ja `forward()` jäävad segaseks, siis vaata, kuidas päris brauser käitub. Selles ülesandes käitub
      brauser sama moodi.

```
getCurrentUrl() // Algne lehekülg on google.com
goTo("neti.ee") // Lehed, kuhu saab tagasi liikuda: ['google.com']. Lehed, kuhu saab edasi liikuda: []
goTo("facebook.com") // Lehed, kuhu saab tagasi liikuda: ['neti.ee','google.com']. Lehed, kuhu saab edasi liikuda: []
back() // CurrentUrl on nüüd "neti.ee". Lehed, kuhu saab tagasi liikuda: [google.com]. Lehed, kuhu saab edasi liikuda: ['facebook.com']
goTo("google.com") // Lehed, kuhu saab tagasi liikuda: ["neti.ee","google.com"]. Lehed, kuhu saab edasi liikuda: []
getHistory() // ["google.com","neti.ee","facebook.com","neti.ee","google.com"]
```

## Mall:

Ülesande malli leiate selle lehe algusest.

## Mõned täpsustused malli kohta:

Konstruktoris (`public WebBrowser()`) on vaja registreerida algne `homePage` oma andmestruktuuridesse.

Kasuta muutuja `pathBack`, et hoida need url-id, kuhu saab tagasi liikuda.
Kasuta muutuja `pathForward`, et hoida need url-id, kuhu saab edasi liikuda.

Soovitus: loo abimeetod (nt `private void updateStats()`), et teha ajaloo ja külastuste arvude uuendusi.
