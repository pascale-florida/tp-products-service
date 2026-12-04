products-service

API REST de gestion de produits, développée avec **Spring Boot dans le cadre du TP « Construire une API REST avec Spring Boot » (Licence Informatique, ESIITECH).

L'API permet de créer, lire, modifier, supprimer et rechercher des produits, avec pagination, validation des données et gestion des erreurs au format `ProblemDetail`.

Auteur : DJIETCHA NTIETCHI Pascale Floresse

Technologies

Outil  Version

Java (JDK)  25
Spring Boot  4.2.0
Maven  via le wrapper du projet
PostgreSQL  14 ou plus
Documentation  Swagger UI (springdoc-openapi)

Prérequis

- JDK 25 installé
- PostgreSQL installé et démarré
- Une base de données vide nommée `produits_bd`

Installation et lancement

1. Cloner le dépôt :

   ```bash
   git clone https://github.com/TON_PSEUDO/products-service.git
   cd products-service
   ```

2. Créer la base de données :

   ```sql
   CREATE DATABASE produits_bd;
   ```

3. Vérifier la configuration dans `src/main/resources/application.properties` et adapter le mot de passe de PostgreSQL :

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/produits_bd
   spring.datasource.username=postgres
   spring.datasource.password=VOTRE_MOT_DE_PASSE
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

   La table `product` est créée automatiquement par Hibernate au premier démarrage.

4. Lancer l'application :

   ```bash
   ./mvnw spring-boot:run
   ```

   Sous Windows : `mvnw.cmd spring-boot:run`. Il est aussi possible de lancer `ProductsServiceApplication` depuis IntelliJ.

L'API est alors disponible sur `http://localhost:8080`.

## Documentation interactive (Swagger UI)

http://localhost:8080/swagger-ui.html

Endpoints

Base : `/api/v1/products`

| Verbe | URL | Description | Code de succès |
|---|---|---|---|
| POST | `/api/v1/products` | Créer un produit | 201 |
| GET | `/api/v1/products/{id}` | Lire un produit | 200 |
| GET | `/api/v1/products?page=0&size=20` | Lister les produits (paginé) | 200 |
| GET | `/api/v1/products/all` | Lister tous les produits | 200 |
| GET | `/api/v1/products/search?keyword=clavier` | Rechercher par mot-clé (nom ou description) | 200 |
| PUT | `/api/v1/products/{id}` | Modifier un produit | 200 |
| DELETE | `/api/v1/products/{id}` | Supprimer un produit | 204 |
| DELETE | `/api/v1/products` | Supprimer tous les produits | 204 |

### Exemple : créer un produit

Requête `POST /api/v1/products` :

```json
{
  "name": "Clavier",
  "description": "Clavier mécanique AZERTY",
  "price": 25000
}
```

Réponse `201 Created` :

```json
{
  "id": 1,
  "name": "Clavier",
  "description": "Clavier mécanique AZERTY",
  "price": 25000.0
}
```

### Règles de validation

- `name` : obligatoire, 100 caractères maximum
- `description` : 200 caractères maximum
- `price` : obligatoire

### Gestion des erreurs

| Situation | Code | Titre |
|---|---|---|
| Produit introuvable | 404 | Ressource introuvable |
| Données invalides | 400 | Validation échouée (avec un message par champ) |

## Architecture

Le projet est organisé en couches : chaque package a un seul rôle.

```
src/main/java/ga/esiitech/products_service
├── ProductsServiceApplication.java
├── controller        ProductRestController (requêtes HTTP)
├── dto               ProductRequestDTO, ProductResponseDTO, PageDTO
├── entity            Product (table product)
├── exception         ResourceNotFoundException, GlobalExceptionHandler
├── mapper            ProductMapperComponent (entité <-> DTO)
├── repository        ProductRepository (Spring Data JPA + JPQL)
└── service           ProductService
    └── implementation  ProductServiceImpl (règles métier)
```

Le flux d'une requête : **Contrôleur → Service → Repository → PostgreSQL**.
