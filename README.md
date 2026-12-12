# Prism Client (fase 1)

Visual-only Fabric-mod voor Minecraft Java 26.1.2. Geen gameplay-voordelen.

## Wat zit erin
- Intro-scherm met draaiend logo (klik om door te gaan, eenmaal per spelstart)
- Eigen hoofdmenu: animatie-achtergrond, zwevende deeltjes, tekstmenu links
  (Singleplayer, Multiplayer, Minecraft Settings, Client, Quit Game)
- HUD-balk linksboven: spelernaam, server, FPS, klok
- "Client"-scherm om onderdelen aan/uit te zetten (opgeslagen in `config/prismclient.properties`)

## Bouwen
Vereist Java 25.

1. Maak de Gradle wrapper (eenmalig). Een nieuwere Gradle dan 9.4 is ook prima:
   `gradle wrapper --gradle-version 9.4.0`
   Of kopieer `gradlew`, `gradlew.bat` en de map `gradle/` uit de Fabric example mod.
2. `./gradlew build` (Windows: `gradlew.bat build`)
3. De mod staat in `build/libs/prism-client-0.1.0.jar`. Zet die samen met Fabric API
   (0.148.0+26.1.2) in je `mods`-map met Fabric Loader 0.18.4 of nieuwer.

Testen vanuit de ontwikkelomgeving: `./gradlew runClient`.

## Als het bouwen mislukt
De code is geschreven tegen de 26.1.2-documentatie van Fabric, maar nog niet gecompileerd.
Plak de foutmelding terug in de chat, dan pas ik de naam of methode aan.
Plekken die het meest waarschijnlijk afwijken: `GuiGraphicsExtractor` (`fill`, `outline`, `text`, `pose()`),
`Button#setAlpha`, de `setScreen`-mixin en het pakket van `HudElementRegistry`.

## Zonder Java: laat GitHub de jar bouwen
1. Maak een nieuwe (private) repository op github.com en upload alle bestanden uit deze map,
   inclusief de map `.github`.
2. Open het tabblad Actions, wacht tot "build" groen is en open die run.
3. Onder Artifacts staat `prism-client-jar`. Download die zip, daarin zit de .jar.
