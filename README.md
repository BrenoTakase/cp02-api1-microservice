# 🚗 CP02 - API RESTful | Concessionárias & Fábricas

> **Checkpoint 2 — Microservices and Web Engineering**  

API RESTful desenvolvida com Spring Boot, conectada a um banco de dados MySQL via Docker, com persistência de dados usando Spring Data JPA e documentação automática via Swagger/OpenAPI.

---

## 📋 Índice

- [Tecnologias](#-tecnologias)
- [Pré-requisitos](#-pré-requisitos)
- [Subir o banco de dados com Docker](#-subir-o-banco-de-dados-com-docker)
- [Como rodar o projeto](#-como-rodar-o-projeto)
- [Endpoints da API](#-endpoints-da-api)
- [Exemplos de Requisição](#-exemplos-de-requisição)
- [Documentação Swagger](#-documentação-swagger)

---

## 🛠 Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 4.0.6 |
| Spring Data JPA | — |
| MySQL Connector/J | — |
| SpringDoc OpenAPI (Swagger) | 3.0.2 |
| Maven | — |
| Docker | — |

---

## ✅ Pré-requisitos

- [Java 17+](https://www.oracle.com/java/technologies/downloads/#java17)
- [Maven](https://maven.apache.org/download.cgi) (ou usar o wrapper `./mvnw` incluso no projeto)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)

---

## 🐳 Subir o banco de dados com Docker

> ⚠️ O banco de dados **deve estar em execução** antes de iniciar a aplicação.

### Opção 1 — Comando `docker run`

```bash
docker run -d \
  --name mysql \
  --rm \
  -e MYSQL_ROOT_PASSWORD=root_pwd \
  -e MYSQL_DATABASE=api \
  -p 3306:3306 \
  mysql
```

## ▶️ Como rodar o projeto

1. **Clone o repositório:**
   ```bash
   git clone <URL_DO_REPOSITORIO>
   cd cp02-api-microservice
   ```

2. **Suba o MySQL com Docker** (ver seção acima).

3. **Execute a aplicação:**

   ```bash
   # Linux / macOS
   ./mvnw spring-boot:run

   # Windows
   mvnw.cmd spring-boot:run
   ```

4. **Acesse a API em:** `http://localhost:8080`

---

## 📡 Endpoints da API

> Base URL: `http://localhost:8080/api/v1`

### 🏢 Concessionária

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/concessionaria` | Lista todas as concessionárias |
| `GET` | `/concessionaria/{id}` | Busca uma concessionária por ID |
| `POST` | `/concessionaria` | Cadastra uma nova concessionária |
| `PUT` | `/concessionaria/{id}` | Atualiza uma concessionária existente |
| `DELETE` | `/concessionaria/{id}` | Remove uma concessionária |

**Atributos da entidade `Concessionaria` (tabela: `concessionarias`):**

| Campo | Tipo | Nullable | Descrição |
|---|---|---|---|
| `id` | Long | ❌ | Chave primária |
| `nome` | String | ❌ | Nome da concessionária |
| `preco` | BigDecimal | ❌ | Preço médio praticado |
| `melhorVendedor` | String | ✅ | Nome do melhor vendedor |
| `carroMaisVendido` | String | ✅ | Modelo do carro mais vendido |

---

### 🏭 Fábrica

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/fabrica` | Lista todas as fábricas |
| `GET` | `/fabrica/{id}` | Busca uma fábrica por ID |
| `POST` | `/fabrica` | Cadastra uma nova fábrica |
| `PUT` | `/fabrica/{id}` | Atualiza uma fábrica existente |
| `DELETE` | `/fabrica/{id}` | Remove uma fábrica |

**Atributos da entidade `Fabrica` (tabela: `fabricas`):**

| Campo | Tipo | Nullable | Descrição |
|---|---|---|---|
| `id` | Long | ❌ | Chave primária |
| `nome` | String | ❌ | Nome da fábrica |
| `local` | String | ✅ | Localização da fábrica |
| `vendasDia` | BigDecimal | ✅ | Volume de vendas por dia |
| `gerente` | String | ✅ | Nome do gerente responsável |

---

## 📝 Exemplos de Requisição

### Criar uma Concessionária — `POST /api/v1/concessionaria`

```json
{
  "id": 1,
  "nome": "AutoMax SP",
  "preco": 85000.00,
  "melhorVendedor": "Carlos Silva",
  "carroMaisVendido": "Toyota Corolla"
}
```

### Criar uma Fábrica — `POST /api/v1/fabrica`

```json
{
  "id": 1,
  "nome": "Fábrica São Bernardo",
  "local": "São Bernardo do Campo - SP",
  "vendasDia": 1200.00,
  "gerente": "Ana Oliveira"
}
```

---

## 📖 Documentação Swagger

Com a aplicação em execução, acesse a documentação interativa:

```
http://localhost:8080/
```

> O Swagger está configurado na rota raiz (`/`) e permite visualizar e testar todos os endpoints diretamente pelo navegador.