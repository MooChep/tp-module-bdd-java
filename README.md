# Projet gestion d'articles (Architecture Multi-module)

Ce projet implémente une API REST de gestion d'articles en s'appuyant sur une architecture hexagonale. L'objectif est de séparer la logique métier des implémentations techniques.

## Structure du projet
Le projet est découpé en quatre sous-modules Gradle :

* **core-domain** : Contient la logique métier (ArticleService), les objets de transfert (BO) et les interfaces de persistance (IDAOArticle).
* **adapter-jpa** : Implémentation de la persistance pour les bases de données SQL (MySQL/H2) via Spring Data JPA.
* **adapter-mongo** : Implémentation de la persistance pour MongoDB.
* **app** : Module principal de configuration. Il contient le point d'entrée de l'application et l'exposition des services via le RestController.



## Logique de service et codes de retour
Le service centralise la gestion des identifiants (UUID) et assure la conformité des réponses selon les spécifications suivantes :

| Cas d'utilisation | Code | Message |
| :--- | :--- | :--- |
| **Succès (Général)** | 2002 | Opération effectuée avec succès |
| **Modification** | 2003 | Article modifié avec succès |
| **Inexistant** | 7001 | L'article n'existe pas |
| **Doublon titre** | 7006 | Le titre est déjà utilisé |

## Configuration et déploiement
1.  **Dépendances** : Le module `app` doit inclure les projets `core-domain` et au moins un adaptateur de base de données dans son fichier `build.gradle`.
2.  **Base de données** : Les paramètres de connexion (URL, identifiants) sont à renseigner dans le fichier `application.yml` du module `app`.
3.  **Lancement** : L'exécution s'effectue à la racine du projet avec la commande `./gradlew :app:bootRun`.

## Points d'entrée API
Les endpoints sont exposés sur le chemin de base `/articles` :
* `GET /articles` : Récupère l'ensemble des articles.
* `GET /articles/{id}` : Récupère un article par son identifiant.
* `POST /articles` : Crée un nouvel article ou met à jour un article existant si l'ID est fourni.
* `DELETE /articles/{id}` : Supprime l'article spécifié.