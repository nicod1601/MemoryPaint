MEMORYPAINT - GUIDE DE LANCEMENT
================================

PREREQUIS
---------

- Un JDK Java installé (javac et java doivent être disponibles).
- Une session graphique est nécessaire pour afficher l'application.

Pour vérifier l'installation de Java, ouvrez un terminal et exécutez :

    java -version
    javac -version


LANCER SOUS WINDOWS
-------------------

Méthode rapide :
1. Ouvrez le dossier app.
2. Double-cliquez sur run.bat.

Depuis l'invite de commandes ou PowerShell :

    cd chemin\vers\MemoryPaint\app
    run.bat

Le script compile les sources Java et démarre l'application. Les fichiers
compilés sont placés dans le dossier bin.


LANCER SOUS LINUX
-----------------

Ouvrez un terminal, puis lancez :

    cd /chemin/vers/MemoryPaint/app
    sh run.sh

Le script compile les sources Java et démarre l'application. Les fichiers
compilés sont placés dans le dossier bin.

Il est aussi possible de rendre le script exécutable puis de le lancer ainsi :

    chmod +x run.sh
    ./run.sh


EN CAS DE PROBLEME
------------------

- Vérifiez que le JDK est installé et que java et javac sont accessibles
  depuis le terminal.
- Lancez le script depuis un ordinateur avec un environnement graphique.
- Les scripts doivent être exécutés depuis le dossier app ; ils s'y placent
  automatiquement pour compiler le projet et trouver les images.
