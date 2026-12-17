# LAB 2 : API REST CRUD avec Spring Boot

API de gestion de produits, avec des données stockées en mémoire.

## Technologies
Java 21, Spring Boot 3, Spring Web, Jakarta Validation, Maven, Postman

## Architecture

    com.example.productapi
    ├── controller   requêtes HTTP
    ├── service      logique métier
    ├── repository   stockage en mémoire
    ├── model        entité Product
    ├── dto          ProductRequest, ProductResponse
    └── exception    gestion des erreurs

## Lancement
1. Ouvrir `pom.xml` dans IntelliJ IDEA (Open as Project).
2. Choisir le JDK 21.
3. Exécuter `ProductApiApplication`.
4. L’API est disponible sur `http://localhost:8080/api/products`.


```json
{
  "name": "Ordinateur Portable",
  "description": "Laptop 15 pouces",
  "price": 1200.50,
  "quantity": 10
}
```

##Les screens
<img width="781" height="252" alt="Capture d&#39;écran 2026-12-16 141033" src="https://github.com/user-attachments/assets/5589f60a-ade6-4ed6-bb8f-f3afd078047c" />
<img width="467" height="200" alt="Capture d&#39;écran 2026-12-16 140933" src="https://github.com/user-attachments/assets/177b0366-d1c8-49c9-bafa-1fe80b9b4108" />
<img width="466" height="202" alt="Capture d&#39;écran 2026-12-16 141009" src="https://github.com/user-attachments/assets/4d7c25cf-6e31-4407-8eb6-f1a4d963eb9f" />
<img width="468" height="197" alt="Capture d&#39;écran 2026-12-16 141016" src="https://github.com/user-attachments/assets/0dce3869-e252-43ab-ad68-6411f116a6a5" />
<img width="631" height="250" alt="Capture d&#39;écran 2026-12-16 141025" src="https://github.com/user-attachments/assets/81398ddb-cc0a-482f-a4c6-94a23b62d614" />
