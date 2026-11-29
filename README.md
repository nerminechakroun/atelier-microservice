# 🚀 Atelier Microservices

## 📌 Description

Ce projet présente une architecture basée sur plusieurs microservices développés avec différentes technologies et intégrés avec **Eureka Server** pour la découverte des services.

## 🏗️ Architecture du projet

Le projet contient les microservices suivants :

- **Eureka Server** — Service Discovery
- **Candidat** — Microservice de gestion des candidats
- **Candidature** — Microservice de gestion des candidatures
- **Job** — Microservice de gestion des offres d'emploi
- **Meeting** — Microservice de gestion des réunions
- **Notification** — Microservice de gestion des notifications

## 🔎 Eureka Server

Eureka Server permet aux différents microservices de s'enregistrer et de se découvrir automatiquement.

**Port :** `8761`

URL :

```text
http://localhost:8761
```

## 📊 Instances des microservices

| Microservice | Instance 1 | Instance 2 |
|---|---:|---:|
| Candidat | 8081 | 8091 |
| Job | 8082 | 8093 |
| Meeting | 8083 | 9095 |
| Notification | 8084 | 8086 |
| Candidature | 8085 | 8092 |

## 📸 Eureka Dashboard

Le dashboard Eureka permet de vérifier que les différents microservices sont correctement enregistrés et disponibles.

## ▶️ Lancement

### 1. Démarrer Eureka

```bash
cd Eureka
mvn spring-boot:run
```

Eureka sera disponible sur :

```text
http://localhost:8761
```

### 2. Démarrer les microservices

Chaque microservice peut être lancé sur les ports configurés dans le projet.

## 🛠️ Technologies utilisées

- Java
- Spring Boot
- Spring Cloud Netflix Eureka
- Node.js
- FastAPI
- Maven
- REST API

## 👩‍💻 Auteur

**Nermine Chakroun**
## 📸 Captures d'écran

### 🔎 Eureka Dashboard
<img width="1919" height="904" alt="63b9d3bf-c1d6-4f0a-856e-5f70a45f402a" src="https://github.com/user-attachments/assets/28aea853-a9cd-4621-a0a7-0dfd2447fc10" />
<img width="612" height="205" alt="f40d7c43-451f-4737-b899-812933197474" src="https://github.com/user-attachments/assets/d4120a7a-5829-4d0f-b44d-aab676bb49c5" />

<img width="540" height="182" alt="59b87def-098c-4c35-83a6-877ba5efb50d" src="https://github.com/user-attachments/assets/e08b37de-fc48-4f84-bcc4-8eef47d82eab" />

