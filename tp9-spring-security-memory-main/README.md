# TP9 - Authentification en memoire avec Spring Security

Projet Spring Boot qui montre une authentification en memoire avec Spring Security et un formulaire de connexion.

## Technologies

- Java 17
- Spring Boot 3.3.0
- Spring Web
- Spring Security
- Thymeleaf
- Maven

## Lancer le projet

```bash
mvn clean spring-boot:run
```

L'application demarre sur:

```text
http://localhost:8080
```

## Authentification

Comptes de test definis en memoire:

| Username | Password | Role |
| --- | --- | --- |
| admin | 1234 | ADMIN |
| user | 1111 | USER |

## Endpoints

| Methode | URL | Acces |
| --- | --- | --- |
| GET | `/login` | Public |
| GET | `/` | Authentifie |
| GET | `/user/dashboard` | USER ou ADMIN |
| GET | `/admin/dashboard` | ADMIN |

## Verification

```bash
mvn clean test
```
