MovieFinder

Présentation

MovieFinder est une application Android qui permet de rechercher des films et de consulter leurs informations.

Fonctionnalités

Rechercher un film par son titre.
Afficher les résultats de recherche.
Consulter les détails d’un film.
Ajouter des films aux favoris.
Retrouver les favoris même après avoir fermé l’application.

Technologies utilisées

Java
Android Studio
XML
Retrofit
Room
Glide
API OMDb

Configuration

L’application utilise une clé API OMDb.

Pour utiliser le projet, il faut ajouter sa clé API dans le fichier local.properties.

Organisation du projet

Le projet est organisé en plusieurs packages :

adapter : affichage des films.
data : gestion des données et des favoris.
model : modèles de données.
network : communication avec l’API.
util : classes utilitaires.
viewmodel : gestion des données de l’interface.

Limites

L’application nécessite une connexion Internet pour rechercher des films. Les films enregistrés dans les favoris restent accessibles hors connexion.