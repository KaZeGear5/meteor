# Meteor

Socle d'un client utilitaire modulaire pour Minecraft (Fabric), pense pour
serveurs anarchy. Fournit : build Gradle/Loom, systeme de modules
activables/desactivables, ClickGUI minimal, integration Baritone.

## Pre-requis

- JDK 21
- Connexion internet (Gradle telecharge Minecraft, Loom, Fabric API, Yarn)

## Mettre en place Baritone

Baritone n'est pas publie sur un maven public, donc son jar doit etre
telecharge manuellement :

1. Va sur https://github.com/cabaletta/baritone/releases
2. Telecharge `baritone-api-fabric-<version>.jar` correspondant a la version
   Minecraft ciblee (voir `gradle.properties` -> `minecraft_version`)
3. Place le jar dans `libs/` (a creer a la racine du projet)
4. Met a jour `baritone_version` dans `gradle.properties` si besoin

## Build / run

```bash
./gradlew build          # compile + genere le jar dans build/libs/
./gradlew runClient      # lance un client Minecraft de dev avec le mod charge
```

## Structure

```
module/
  Module.java          -> classe de base (enable/disable/tick)
  Category.java        -> categories du ClickGUI
  ModuleManager.java   -> registre central, singleton
  modules/
    render/FullBright.java      -> exemple simple (pas de mixin)
    movement/AutoPathfind.java  -> wrapper Baritone
    player/NoFall.java          -> stub montrant ou brancher un Mixin
gui/
  ClickGuiScreen.java  -> liste de boutons par categorie, touche Right Shift
mixin/                 -> vide pour l'instant, voir NoFall.java pour l'exemple
```

## Ajouter un module

1. Creer une classe dans `module/modules/<categorie>/` qui etend `Module`
2. Override `onEnable()` / `onDisable()` / `onTick()`
3. L'enregistrer dans `ModuleManager#registerDefaults()`

Les modules qui doivent modifier le comportement coeur du jeu (degats,
mouvement bas niveau, rendu de blocs...) passeront par des Mixins
(`src/main/java/com/kazegear5/meteor/mixin/`, references dans
`meteor.mixins.json`). Le reste (changer une option, piloter Baritone,
dessiner un overlay) passe par l'API Fabric normale, comme `FullBright` et
`AutoPathfind`.

## Prochaines etapes suggerees

- Vrai ClickGUI rendu custom (fenetres deplacables, settings par module :
  sliders, toggles, color pickers)
- Systeme de settings generique sur `Module` (actuellement absent)
- Sauvegarde de la config (JSON) entre les sessions
- Systeme de commandes chat (`.module toggle`) en plus du GUI
