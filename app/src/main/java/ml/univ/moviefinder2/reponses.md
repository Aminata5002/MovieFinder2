# Séance 1 — Réponses (`MovieFinder2`)

Q1. Balise du manifeste indiquant l'écran lancé au démarrage
Dans `AndroidManifest.xml`, l'activité lancée au démarrage est celle qui contient un `<intent-filter>` avec :
- `<action android:name="android.intent.action.MAIN" />` (point d'entrée principal de l'application)
- `<category android:name="android.intent.category.LAUNCHER" />` (affiche l'icône dans le lanceur et ouvre cette activité au lancement)
Q2. Valeurs et signification de `minSdk`, `targetSdk` et `compileSdk`
Valeurs dans `build.gradle.kts (Module : app)` :
- `minSdk` : `24` (ou la valour in dequeue Dans ton fichier)
- `targetSdk` : `...` (à vérifier dans ton `build.gradle.kts`)
- `compileSdk` : `...` (à vérifier dans ton `build.gradle.kts`)

Signification :
- **`minSdk`** : version minimale d'Android (niveau d'API) requise pour installer et exécuter l'application.
- **`targetSdk`** : version d'Android pour laquelle l'application a été conçue et testée ; elle détermine l'activation de certains comportements système et exigences de plateforme.
- **`compileSdk`** : version d'API Android utilisée par le compilateur pour compiler le code et vérifier les API/ressources disponibles lors du build.

Q3. Contenu de `res/mipmap-*` et utilité des plusieurs versions
- **Contenu** : les icônes de lancement de l'application (comme `ic_launcher` / `ic_launcher_round`, y compris les ressources d'icônes adaptatives selon les densités).
- **Pourquoi plusieurs versions** : chaque dossier (`mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi`) correspond à une densité de pixels d'écran. Android choisit automatiquement la ressource adaptée à l'appareil pour garder l'icône nette sans la redimensionner lourdement ni la rendre floue.