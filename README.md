# Banque ENSET — Systèmes Distribués Agentiques

POC pédagogique conforme au sujet d'examen : microservices Spring Boot, CQRS, Event Sourcing avec Axon, Eureka, API Gateway, Config Server, chatbot avec endpoint MCP, React et Docker Compose.

## Architecture
- `beneficiary-service` : commandes de création via Axon, événement `BeneficiaryCreatedEvent`, projection JPA de lecture.
- `transfer-service` : création et changement d'état via Axon, événements métier et projection JPA.
- `discovery-service` : Eureka Server.
- `config-server` : Spring Cloud Config en profil `native`.
- `gateway-service` : passerelle réactive vers les APIs métier et le chatbot.
- `chatbot-service` : endpoint conversationnel `/api/chat` et endpoint JSON-RPC MCP `/mcp`.
- `frontend` : interface React responsive.
- Axon Server : broker et Event Store; PostgreSQL : projections de lecture.

## Prérequis
Docker Desktop avec Docker Compose. Pour exécuter les tests localement : JDK 17 et Maven 3.9+.

## Démarrage
À la racine du projet :
```bash
docker compose up --build
```
Puis ouvrir :
- Interface React : http://localhost:5173
- API Gateway : http://localhost:8080
- Eureka : http://localhost:8761
- Axon Server Dashboard : http://localhost:8024
- Config Server : http://localhost:8888

Arrêt :
```bash
docker compose down
```
Suppression des données persistées :
```bash
docker compose down -v
```

## APIs (via Gateway)
- `GET /api/beneficiaries`
- `POST /api/beneficiaries` avec `{ "firstName":"Sara", "lastName":"Amrani", "rib":"001234567890123456789012", "type":"PHYSICAL" }`
- `GET /api/transfers`
- `POST /api/transfers` avec `{ "beneficiaryId":"UUID", "sourceRib":"001234567890123456789012", "amount":250, "description":"Facture", "type":"NORMAL" }`
- `PATCH /api/transfers/{id}/status` avec `{ "status":"EXECUTED" }`
- `POST /api/chat` avec `{ "message":"Quelles sont les règles d'un virement ?" }`
- `POST /mcp` : JSON-RPC `initialize`, `tools/list`, `tools/call`.

## Règles métier
- RIB POC : exactement 24 chiffres (espaces supprimés avant validation).
- Montant : strictement supérieur à 100 DH.
- Solde simulé : 100 000 DH maximum par virement.
- Statut initial : `PENDING`.
- Depuis `PENDING`, transitions permises : `EXECUTED`, `REJECTED`, `CANCELED`.
- Les statuts finaux sont terminaux.

## Tests
```bash
mvn clean verify
```
Les tests unitaires documentent les règles principales. Les tests d'intégration Axon/DB nécessitent les services externes; le lancement Docker Compose fournit l'environnement complet.

## Sécurité — proposition de conception
Pour une mise en production, protéger Gateway et services avec Spring Security OAuth2 Resource Server/JWT, rôles `CLIENT` et `ADMIN`, TLS entre services, secrets hors dépôt, CORS restrictif, validation d'entrée, audit des commandes et limitation de débit. Le présent POC ne doit pas être utilisé pour de vrais fonds : authentification/autorisation financière et contrôle de solde réels ne sont pas implémentés.

## Limites explicites du POC
Le sujet autorise la simulation privée de validation du RIB et du solde. Le solde simulé est fixé à 100 000 DH. L'assistant expose un endpoint MCP JSON-RPC pédagogique et une réponse déterministe; il ne dépend pas d'un LLM externe et les outils MCP `list_beneficiaries` et `list_transfers` interrogent les endpoints de lecture via la Gateway. Il s'agit d'un transport HTTP JSON-RPC pédagogique; la prise en charge complète des sessions/notifications MCP et d'un LLM reste à ajouter avant une mise en production.

## Diagrammes
Les sources Mermaid sont dans `docs/architecture.mmd` et `docs/class-diagram.mmd`.
