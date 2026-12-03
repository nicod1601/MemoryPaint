# MemoryPaint

MemoryPaint est une application Java avec interface graphique permettant de
découper des images et de réaliser des dessins simples avec plusieurs calques.

## Fonctionnalités

### Découpe d'images

- Import PNG, JPEG, GIF ou BMP.
- Sélection d'une zone rectangulaire à la souris.
- Export automatique au format PNG dans le dossier `images/`.
- Génération de noms sans écrasement : `schéma_001.png`, `schéma_002.png`, etc.
- Liste des découpes réalisées dans la fenêtre.
- Transparence appliquée automatiquement à la couleur de fond détectée.

### Éditeur de peinture

- Canevas initial de 800 × 600 pixels.
- Trois calques transparents au démarrage.
- Ajout, suppression, visibilité, sélection et réorganisation des calques.
- Aperçu miniature de chaque calque.
- Import d'une image dans le calque actif.
- Export séparé de chaque calque au format PNG.

**Outils disponibles :**

- Crayon
- Gomme
- Pot de peinture
- Sélection
- Flèche
- Rectangle

Chaque outil utilise la couleur choisie et la taille de pinceau configurées dans
le panneau latéral.

## Prérequis

- Windows ou Linux avec un environnement graphique
- Java JDK avec `javac` et `java` disponibles dans le `PATH`
- Swing, fourni avec les distributions Java compatibles

Vérifiez l'installation Java :

```text
java -version
javac -version
```

## Comment lancer l'application

### Méthode rapide : avec `run.bat`

1. Ouvrez le dossier `app`.
2. Double-cliquez sur [`run.bat`](run.bat).

Le script effectue automatiquement les étapes suivantes :

1. crée le dossier `bin/` s'il n'existe pas ;
2. compile les sources Java listées dans `compil.list` ;
3. place les fichiers `.class` dans `bin/` ;
4. démarre `app.Controleur`.

### Depuis un terminal Windows

Ouvrez **Invite de commandes** ou **PowerShell**, puis exécutez :

```bat
cd c:\Users\Nicolas\Documents\GitHub\MemoryPaint\app
run.bat
```

### Sous Linux

Installez un JDK et assurez-vous d'être dans une session de bureau graphique.
Depuis un terminal, placez-vous dans le dossier `app`, puis lancez :

```sh
cd /chemin/vers/MemoryPaint/app
sh run.sh
```

Le script [`run.sh`](run.sh) compile les sources dans `bin/`, puis lance
l'application. Pour l'exécuter directement, rendez-le exécutable une fois :

```sh
chmod +x run.sh
./run.sh
```

## Compilation manuelle

Depuis le dossier `app`, exécutez :

```bat
mkdir bin
javac -encoding UTF-8 -d bin @compil.list
java -cp bin app.Controleur
```

Le dossier `app` doit être le dossier courant au lancement afin que les chemins
vers `images/` soient résolus correctement.

## Utilisation

### Éditeur de peinture

1. Cliquez sur **Calque** depuis l'écran d'accueil.
2. Sélectionnez un outil et choisissez sa couleur et sa taille.
3. Cliquez sur le canevas pour dessiner.
4. Gérez les calques avec les commandes situées à droite.
5. Utilisez **Importer** pour ouvrir une image dans le calque actif.
6. Utilisez **Enregistrer** pour choisir le fichier PNG de destination.

### Découpe d'une image

1. Cliquez sur **Decoupe** depuis l'écran d'accueil.
2. Cliquez sur **Importer** et sélectionnez une image.
3. Cliquez sur le bouton **ciseaux** pour activer le mode sélection.
4. Cliquez-glissez sur l'image pour tracer un rectangle.
5. Relâchez la souris pour créer la découpe.

Les résultats sont affichés dans la liste de gauche et enregistrés dans
`app/images/`.

## Structure du projet

```text
app/
├── Controleur.java          Point d'entrée et façade entre IHM et métier
├── run.bat                  Compilation et lancement Windows
├── run.sh                   Compilation et lancement Linux
├── compil.list              Liste des sources Java à compiler
├── README.md
├── ihm/                     Interface graphique Swing
│   ├── FrameAccueil.java
│   ├── PanelOption.java
│   ├── PanelTitre.java
│   ├── Calque/
│   │   ├── FrameCalque.java
│   │   ├── PanelApercuCalques.java
│   │   ├── PanelDessin.java
│   │   └── PanelOutils.java
│   ├── Decoupe/
│   │   ├── FrameDecoupe.java
│   │   ├── PanelImage.java
│   │   ├── PanelListDecoupe.java
│   │   └── PanelMenu.java
│   └── style/
│       └── Theme.java
├── metier/
│   ├── ImageTraiter.java
│   └── partie_2/
│       ├── Calque.java
│       ├── Outil.java
│       └── Peinture.java
├── bin/
│   └── Classes Java compilées
└── images/
    ├── logo/
    │   └── icone.png
    ├── save/
    │   ├── imageTest.png
    │   └── test_decoupe.png
    ├── image_1.png
    └── schéma_001.png à schéma_009.png
```