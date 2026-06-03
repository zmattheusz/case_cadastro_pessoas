# Case Técnico — Cadastro de Pessoas | Itaú IAM

Aplicação full stack para cadastro de pessoas com geração automática de login.

## Stack

| Camada | Tecnologia |
|---|---|
| Backend | Java 21 + Spring Boot 3.3 |
| Frontend | React 18 + TypeScript + Vite |
| Banco | PostgreSQL 16 |
| Migrations | Flyway |
| Container | Docker + Docker Compose |

---

## Como executar

### Com Docker (recomendado)

Pré-requisitos: [Docker Desktop](https://www.docker.com/products/docker-desktop/)

```bash
# Na raiz do projeto
docker compose up --build
```

Aguarde os 3 serviços subirem. Acesse:
- **Frontend**: http://localhost:5173
- **API**: http://localhost:8080/api/persons

---

### Sem Docker (desenvolvimento local)

**Pré-requisitos**: Java 21, Maven 3.9+, PostgreSQL 16 rodando localmente.

1. Crie o banco:
```sql
CREATE DATABASE cadastro_db;
CREATE USER cadastro_user WITH PASSWORD 'cadastro_pass';
GRANT ALL PRIVILEGES ON DATABASE cadastro_db TO cadastro_user;
```

2. Suba o backend:
```bash
cd backend
mvn spring-boot:run
# API disponível em http://localhost:8080
```

3. Suba o frontend:
```bash
cd frontend
npm install
npm run dev
# Interface disponível em http://localhost:5173
```

---

## Endpoints da API

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/api/persons` | Cadastra pessoa e retorna login gerado |

### Exemplo de requisição (POST /api/persons)

```json
{
  "fullName": "Maria Silva Souza",
  "cpf": "123.456.789-09",
  "email": "maria@email.com",
  "birthDate": "1990-05-15",
  "zipCode": "01001-000",
  "street": "Praça da Sé",
  "number": "1",
  "complement": "Apto 42",
  "neighborhood": "Sé",
  "city": "São Paulo",
  "state": "SP"
}
```

### Exemplo de resposta (201 Created)

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "fullName": "Maria Silva Souza",
  "cpf": "123.456.789-09",
  "email": "maria@email.com",
  "birthDate": "1990-05-15",
  "login": "marisil",
  "createdAt": "2026-06-01T10:30:00"
}
```

---

## Documento escolhido

**CPF** — Cadastro de Pessoas Físicas, formato `000.000.000-00`.

Escolhido por ser o documento de identificação padrão para pessoas físicas no Brasil, com algoritmo de validação público e bem definido (dígitos verificadores).

---

## Lógica de geração do login

Regras obrigatórias: 7 caracteres, apenas letras minúsculas (a-z), único, derivado do nome.

### Algoritmo

1. **Normalização**: remove acentos, converte para minúsculas, elimina caracteres não-alfabéticos.
   - `"João Pedro Lima"` → `["joao", "pedro", "lima"]`

2. **Geração de candidatos** em ordem determinística:
   - Para cada par de tokens `(ti, tj)`, gera todas as combinações com `left + right = 7`:
     - `joao(4) + ped(3)` → `"jaooped"`... ajustado → `"joaoped"`
     - `joa(3) + pedr(4)` → `"joapedr"`
     - `joao(4) + lim(3)` → `"joaolim"`
     - `ped(3) + lima(4)` → `"pedlima"`
     - ... (todas as combinações entre todos os pares)
   - **Fallback**: janela deslizante sobre o nome completo concatenado:
     - `"joaopedrolima"[0:7]` → `"joaoped"`
     - `"joaopedrolima"[1:8]` → `"oaopedl"`, etc.

3. **Checagem de unicidade**: para cada candidato, consulta o banco. Retorna o primeiro não utilizado.

O algoritmo é **determinístico** e **exaustivo** — nunca usa números, sempre mantém 7 letras.

---

## Registros pré-existentes

Os 20 registros fornecidos no arquivo anexo do case já estão incluídos em `backend/src/main/resources/db/migration/V2__seed_existing_persons.sql` e são carregados automaticamente pelo Flyway na primeira inicialização.
