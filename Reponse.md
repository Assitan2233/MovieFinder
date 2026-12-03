Réponses aux questions – Séance 1

Q1. Quelle balise indique l’écran qui s’ouvre au démarrage de l’application ?

C’est la balise intent-filter dans le fichier AndroidManifest.xml. Elle permet de définir l’écran principal de l’application.

Q2. Que signifient minSdk, targetSdk et compileSdk ?
   minSdk : c’est la version minimale d’Android pour utiliser l’application.
   targetSdk : c’est la version d’Android visée par l’application.
   compileSdk : c’est la version utilisée pour compiler l’application.

Dans notre projet, nous avons utilisé 24 pour minSdk et 37 pour targetSdk et compileSdk.

Q3. À quoi sert le dossier mipmap ?

Il contient l’icône de notre application. Il existe plusieurs versions pour que l’icône soit bien affichée sur les différents téléphones.

SÉANCE 3 – ATELIER 3.1 : OBSERVATION DU CYCLE DE VIE

1. Lancement de l’application

Action : Ouvrir l’application MovieFinder.
Méthodes appelées : onCreate() → onStart() → onResume().
Observation : L’application démarre et l’écran principal s’affiche.

2. Appui sur le bouton Home

Action : Appuyer sur le bouton Accueil du téléphone.
Méthodes appelées : onPause() → onStop().
Observation : L’application passe en arrière-plan.

3. Retour à l’application depuis les applications récentes

Action : Sélectionner MovieFinder dans les applications récentes.
Méthodes appelées : onStart() → onResume().
Observation : L’application revient au premier plan.

4. Appui sur le bouton Retour

Action : Appuyer sur le bouton Retour.
Méthodes appelées : onPause() → onStop() → onDestroy().
Observation : L’application se ferme.

5. Rotation de l’écran

Action : Tourner le téléphone.
Méthodes appelées : onPause() → onStop() → onDestroy() → onCreate() → onStart() → onResume().
Observation : L’activité est détruite puis recréée avec la nouvelle orientation.

SÉANCE 5 – ATELIER 5.3 : ROBUSTESSE ET SCÉNARIOS D’ÉCHEC

1. Mode avion, puis recherche

Action : Activer le mode avion et rechercher un film.
Observation : Un message indique que la connexion est impossible et l’application ne plante pas.

2. Clé API volontairement fausse

Action : Remplacer temporairement la clé API par une fausse clé et lancer une recherche.
Observation : Un message indique que la clé API est invalide.

3. Titre introuvable (zzzzzz)

Action : Rechercher un film avec le titre « zzzzzz ».
Observation : Un message indique que le film n’a pas été trouvé.

4. Film sans affiche (N/A)

Action : Afficher un film qui ne possède pas d’affiche.
Observation : Une image par défaut s’affiche à la place de l’affiche.

5. Rotation pendant le chargement

Action : Tourner le téléphone pendant qu’une recherche est en cours.
Observation : L’application ne plante pas et conserve un état correct.

6. Détail d’un film avec des champs N/A

Action : Ouvrir les détails d’un film dont certaines informations sont absentes.
Observation : Les informations manquantes sont remplacées par « Non renseigné ».

7. Application relancée hors ligne

Action : Ajouter un film aux favoris, fermer l’application, activer le mode avion et ouvrir de nouveau les favoris.
Observation : Les favoris restent accessibles sans connexion Internet.