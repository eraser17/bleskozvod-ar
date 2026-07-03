# Bleskozvod AR — MVP fáza 1

Android appka (Kotlin + Jetpack Compose + ARCore + SceneView), ktorá umiestni
priehľadnú guľu **v reálnej mierke** (podľa triedy ochrany LPS I–IV) do AR scény,
aby ste vizuálne overili, či je bleskozvod zrealizovaný podľa metódy valivej gule.

## Stav projektu — čítaj pred buildom

Toto je **štartovací scaffold**, nie hotová appka. Je funkčný z hľadiska štruktúry
(gradle, manifest, UI), ale **jadro AR interakcie (tap → hit-test → anchor → guľa)
je v `MainActivity.kt` zámerne zakomentované** s vysvetlením princípu. Dôvod:
SceneView knižnica v roku 2026 prešla veľkou zmenou na Compose-natívne API a jej
presné volania (`ARScene`, `AnchorNode`, hit-testing) sa menia medzi verziami.
Než to skompilujete, over si aktuálne príklady na:

- https://sceneview.github.io/ (oficiálna dokumentácia + `llms.txt`)
- https://github.com/SceneView/sceneview-android (README má aktuálne code snippets)

Odporúčam otvoriť tieto stránky priamo v Android Studio / prehliadači a doplniť
zakomentovanú časť `onSingleTapConfirmed` v `MainActivity.kt` podľa aktuálneho
príkladu pre "tap to place anchor" — princíp (hit-test → createAnchor → AnchorNode
→ SphereNode) sa nemení, menia sa len presné názvy funkcií.

## Čo appka robí (po doplnení hit-testu)

1. Zobrazí kameru cez ARCore s plane detection
2. Hore vyberiete triedu ochrany (LPS I=20m, II=30m, III=45m, IV=60m)
3. Ťuknete na hrot bleskozvodu / hranu strechy v obraze
4. Na danom mieste sa vykreslí priehľadná guľa so **skutočným polomerom** v metroch
5. Vizuálne porovnáte: dotýka sa guľa strechy (nechránené miesto), alebo je
   "zachytená" bleskozvodom skôr, než sa strechy dotkne (chránené miesto)?

## Ako spustiť

1. Otvor priečinok v Android Studio (Koala alebo novšie)
2. Nechaj Gradle sync doiahnuť závislosti
3. Priprav fyzické Android zariadenie s podporou ARCore (väčšina telefónov 2018+)
   a nainštalovaným "Google Play Services for AR"
4. Doplň hit-test logiku podľa poznámky vyššie
5. Run na zariadení (AR nefunguje v emulátore spoľahlivo)

## Roadmap ďalších fáz

- **Fáza 2**: viac ukotvených bodov naraz, posun/rolovanie gule pozdĺž hrany
- **Fáza 3**: farebné zvýraznenie vzdialenosti gule od strechy (OK/riziko)
- **Fáza 4**: automatický výpočet nechránených zón zo skenu strechy (ARCore Depth API)

## Právna poznámka

Toto je pomôcka na **vizuálnu orientačnú kontrolu**, nie nahrádza posúdenie
odborne spôsobilou osobou (revízny technik bleskozvodov) podľa STN EN 62305.
