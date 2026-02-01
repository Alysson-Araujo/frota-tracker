# 🚛 FrotaTracker - Real-time Fleet Monitoring System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.9-green)
![Angular](https://img.shields.io/badge/Angular-19-red)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-PostGIS-blue)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

> Um sistema de monitoramento de frota em tempo real de nível Enterprise, utilizando Arquitetura Limpa (Clean Architecture), WebSockets e dados geoespaciais.

![Dashboard Preview](tela.png)

---

## 🚀 Sobre o Projeto

O **FrotaTracker** é uma solução Fullstack para rastreamento veicular. Ele simula o recebimento de telemetria de caminhões em movimento por São Paulo e exibe essas informações em um dashboard reativo.

O diferencial deste projeto é o rigor técnico:
*   **Backend** segue estritamente os princípios de **Clean Architecture** (Ports & Adapters) e **SOLID**.
*   **Frontend** utiliza as features mais modernas do Angular (Signals, Standalone Components).
*   **Comunicação** totalmente assíncrona via WebSockets (STOMP).
*   **Dados Geoespaciais** reais processados via PostGIS.

## 🏗️ Arquitetura e Tecnologias

### Backend (Java Ecosystem)
*   **Java 21** & **Spring Boot 3.5.9**
*   **Clean Architecture:** Domínio isolado, desacoplado de frameworks.
*   **Spring Security 6 + JWT:** Autenticação Stateless segura.
*   **Spring Data JPA + Hibernate Spatial:** Manipulação de geometrias.
*   **PostgreSQL + PostGIS:** Banco de dados relacional com extensão geográfica.
*   **WebSocket (STOMP):** Push de atualizações em tempo real para o cliente.
*   **Scheduler:** Simulação de IoT gerando coordenadas e telemetria.

### Frontend (Modern Web)
*   **Angular 19**
*   **Signals:** Gerenciamento de estado reativo e granular.
*   **Leaflet API:** Renderização de mapas interativos.
*   **RxJS:** Manipulação de streams de eventos.
*   **SCSS / Custom CSS:** Design responsivo e Dark Theme.
*   **Interceptor & Guards:** Segurança e tratamento de requisições.

---

## 📦 Como Executar

### Pré-requisitos
*   **Java 21** (JDK)
*   **Maven** 3.8+
*   **Node.js** 18+ (LTS)
*   **Angular CLI** 19 (`npm install -g @angular/cli`)
*   **PostgreSQL** 13+ com extensão **PostGIS** habilitada.

### 🗄️ Configuração do Banco de Dados

Você pode rodar o PostgreSQL localmente ou via Docker.

**Opção Docker (Recomendada):**
```bash
docker run --name frota-db -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=fleet_management -p 5432:5432 -d postgis/postgis
```

**Opção Manual:**
1.  Crie um banco de dados chamado `fleet_management`.
2.  Habilite a extensão PostGIS executando o seguinte SQL no banco criado:
    ```sql
    CREATE EXTENSION postgis;
    ```
3.  (Opcional) Verifique as credenciais no arquivo `backend-api/src/main/resources/application.yml`.
    *   **Padrão:** User: `postgres`, Password: `postgres`.

### ☕ Executando o Backend (API)
1.  Acesse a pasta do backend:
    ```bash
    cd backend-api
    ```
2.  Instale as dependências e execute:
    ```bash
    mvn spring-boot:run
    ```
    > A API iniciará em `http://localhost:8080`.

### 🌐 Executando o Frontend (App)
1.  Acesse a pasta do frontend:
    ```bash
    cd frontend-app/frota-app
    ```
2.  Instale as dependências:
    ```bash
    npm install
    ```
3.  Suba a aplicação:
    ```bash
    ng serve
    ```
    > Acesse em `http://localhost:4200`.

---

## ✨ Funcionalidades

- [x] **Rastreamento em Tempo Real:** Atualização de posição via WebSocket sem refresh.
- [x] **Histórico de Rota (Polyline):** Visualização do trajeto percorrido com rastro colorido.
- [x] **Telemetria:** Monitoramento de velocidade com alertas visuais.
- [x] **Simulação Inteligente:** Veículos espalhados por bairros reais de SP.
- [x] **Segurança:** Login, Registro e Proteção de Rotas com JWT.
- [x] **UX Avançada:** Tema Dark, Fontes customizadas e animações fluídas.
---

## 📂 Estrutura de Pastas (Clean Architecture)

```
backend-api/src/main/java/com/alysson/frotatracker
├── application
│   └── service         # Casos de uso (Regras de Negócio)
├── domain
│   ├── model           # Entidades Puras
│   ├── ports           # Interfaces (Ports In/Out)
│   └── exception       # Exceções de Domínio
└── infrastructure
    ├── adapters
    │   ├── in          # Controllers, Scheduler (Driving Adapters)
    │   └── out         # Persistence, WebSocket (Driven Adapters)
    └── configuration   # Beans do Spring
```

---

## 🛡️ Segurança

O sistema utiliza **JWT (JSON Web Token)**.
1.  O usuário se registra (`/api/auth/register`).
2.  Faz login (`/api/auth/login`) e recebe um `Bearer Token`.
3.  O Frontend intercepta todas as requisições HTTP e anexa o token.
4.  O WebSocket é protegido e só conecta com origens permitidas.

