products-service

API REST de gestion de produits et de catégories, développée avec Spring Boot dans le cadre des TP « Construire une API REST avec Spring Boot » et « Les relations entre entités : @OneToMany et @ManyToOne » (Licence Informatique, ESIITECH).

Une catégorie peut avoir plusieurs produits, et un produit appartient obligatoirement à une seule catégorie. L'API propose la pagination, la recherche, la validation des données et la gestion des erreurs au format ProblemDetail.

Auteur : DJIETCHA NTIETCHI Pascale Floresse

Technologies
Outil	Version
Java (JDK)	25
Spring Boot	4.2.0
Maven	via le wrapper du projet
PostgreSQL	14 ou plus
Documentation	Swagger UI (springdoc-openapi)
Prérequis
JDK 25 installé
PostgreSQL installé et démarré
Une base de données vide nommée produits_bd
Installation et lancement
Cloner le dépôt :
bash
git clone https://github.com/TON_PSEUDO/products-service.git
cd products-service
Créer la base de données :
sql
CREATE DATABASE produits_bd;
Vérifier la configuration dans src/main/resources/application.properties et adapter le mot de passe de PostgreSQL :
properties
spring.datasource.url=jdbc:postgresql://localhost:5432/produits_bd
spring.datasource.username=postgres
spring.datasource.password=VOTRE_MOT_DE_PASSE
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Les tables category et product sont créées automatiquement par Hibernate au premier démarrage.

Lancer l'application :
bash
./mvnw spring-boot:run

Sous Windows : mvnw.cmd spring-boot:run. Il est aussi possible de lancer ProductsServiceApplication depuis IntelliJ.

L'API est alors disponible sur http://localhost:8080.

Documentation interactive (Swagger UI)

http://localhost:8080/swagger-ui.html

Modèle de données
Category (1) ────────< (N) Product
id                        id
name                      name
description               description
price
category_id  (clé étrangère, obligatoire)
Un produit doit avoir une catégorie : le champ categoryId est obligatoire à la création.
La clé étrangère category_id se trouve dans la table product (côté @ManyToOne).
Attention : supprimer une catégorie supprime aussi tous ses produits (CascadeType.ALL).
Ordre d'utilisation : créer d'abord une catégorie, puis des produits.
Endpoints
Produits

Base : /api/v1/products

Verbe	URL	Description	Code de succès
POST	/api/v1/products	Créer un produit (exige un categoryId)	201
GET	/api/v1/products/{id}	Lire un produit	200
GET	/api/v1/products?page=0&size=20	Lister les produits (paginé)	200
GET	/api/v1/products/all	Lister tous les produits	200
GET	/api/v1/products/search?keyword=clavier	Rechercher par mot-clé (nom ou description)	200
PUT	/api/v1/products/{id}	Modifier un produit (peut changer sa catégorie)	200
DELETE	/api/v1/products/{id}	Supprimer un produit	204
DELETE	/api/v1/products	Supprimer tous les produits	204
Catégories

Base : /api/v1/categories

Verbe	URL	Description	Code de succès
POST	/api/v1/categories	Créer une catégorie	201
GET	/api/v1/categories/{id}	Lire une catégorie	200
GET	/api/v1/categories?page=0&size=20	Lister les catégories (paginé)	200
GET	/api/v1/categories/all	Lister toutes les catégories	200
GET	/api/v1/categories/search?keyword=info	Rechercher par mot-clé	200
GET	/api/v1/categories/{id}/products	Lister les produits d'une catégorie (paginé)	200
PUT	/api/v1/categories/{id}	Modifier une catégorie	200
DELETE	/api/v1/categories/{id}	Supprimer une catégorie et ses produits	204
DELETE	/api/v1/categories	Supprimer toutes les catégories	204
Exemple : créer une catégorie puis un produit

1. Créer une catégorie : POST /api/v1/categories

json
{
"name": "Informatique",
"description": "Materiel informatique"
}

Réponse 201 Created :

json
{
"id": 1,
"name": "Informatique",
"description": "Materiel informatique"
}

2. Créer un produit dans cette catégorie : POST /api/v1/products

json
{
"name": "Clavier AZERTY",
"description": "Clavier filaire USB",
"price": 15000,
"categoryId": 1
}

Réponse 201 Created :

json
{
"id": 1,
"name": "Clavier AZERTY",
"description": "Clavier filaire USB",
"price": 15000.0,
"categoryId": 1,
"categoryName": "Informatique"
}
Règles de validation

Produit

name : obligatoire, 100 caractères maximum
description : 200 caractères maximum
price : obligatoire
categoryId : obligatoire (la catégorie doit exister)

Catégorie

name : obligatoire, 100 caractères maximum
description : 200 caractères maximum
Gestion des erreurs
Situation	Code	Titre
Produit ou catégorie introuvable	404	Ressource introuvable
Produit créé avec un categoryId inexistant	404	Ressource introuvable
Données invalides (nom vide, categoryId absent...)	400	Validation échouée (avec un message par champ)
Architecture

Le projet est organisé en couches : chaque package a un seul rôle.

src/main/java/ga/esiitech/products_service
├── ProductsServiceApplication.java
├── controller        ProductRestController, CategoryRestController
├── dto               ProductRequestDTO, ProductResponseDTO,
│                     CategoryRequestDTO, CategoryResponseDTO, PageDTO
├── entity            Product, Category
├── exception         ResourceNotFoundException, GlobalExceptionHandler
├── mapper            ProductMapperComponent, CategoryMapperComponent
├── repository        ProductRepository, CategoryRepository
└── service           ProductService, CategoryService
└── implementation  ProductServiceImpl, CategoryServiceImpl

Le flux d'une requête : Contrôleur → Service → Repository → PostgreSQL.