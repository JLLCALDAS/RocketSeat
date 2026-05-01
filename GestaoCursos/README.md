# Gestão de Cursos

API REST para gerenciamento de cursos, desenvolvida em **Java + Spring Boot** com persistência em **PostgreSQL**. O projeto foi estruturado em camadas (Controller → UseCase → Repository → Entity) para separar claramente as responsabilidades e facilitar a manutenção e os testes.

---

## Sumário

- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Estrutura de pastas](#estrutura-de-pastas)
- [Como executar](#como-executar)
- [Endpoints da API](#endpoints-da-api)
- [Exemplos de requisição](#exemplos-de-requisição)
- [Modelo de dados](#modelo-de-dados)
- [Próximos passos](#próximos-passos)

---

## Tecnologias

- **Java 25**
- **Spring Boot 4.0.6**
  - Spring Web MVC
  - Spring Data JPA
  - Spring Validation
  - Spring DevTools
- **Hibernate 7**
- **PostgreSQL** (driver JDBC `42.x`)
- **Lombok** (geração de getters/setters/etc.)
- **Maven** (gerenciador de dependências e build)

---

## Arquitetura

A aplicação segue um padrão em **camadas com Use Cases**, inspirado em Clean Architecture, onde cada camada tem uma responsabilidade única:

```
HTTP Request
     │
     ▼
┌─────────────────┐
│   Controller    │  Recebe requisição HTTP, valida DTO, delega para Use Case
└────────┬────────┘
         ▼
┌─────────────────┐
│    Use Case     │  Regra de negócio. Não conhece HTTP nem detalhes do banco
└────────┬────────┘
         ▼
┌─────────────────┐
│   Repository    │  Acesso ao banco via Spring Data JPA
└────────┬────────┘
         ▼
┌─────────────────┐
│    Database     │  PostgreSQL
└─────────────────┘
```

### Responsabilidade de cada camada

| Camada | O que faz | O que NÃO faz |
|---|---|---|
| **Controller** | Mapeia rotas HTTP, recebe/devolve JSON, valida DTOs | Regras de negócio, acesso direto ao banco |
| **DTO** | Define o contrato de entrada/saída da API | Conhece a entidade do banco diretamente |
| **Use Case** | Implementa **uma** regra de negócio (criar, atualizar, deletar...) | Conhece HTTP ou frameworks web |
| **Repository** | Operações de persistência (CRUD via JPA) | Regras de negócio |
| **Entidade** | Mapeia uma tabela do banco | Trafega diretamente pela API (idealmente) |

### Por que um Use Case por operação?

Cada operação de negócio vira **uma classe** (`CriarCursoUseCase`, `AtualizarCursoUseCase`, etc.). Isso traz:

- **Single Responsibility Principle**: cada classe tem um único motivo para mudar.
- **Testabilidade**: testes unitários focados.
- **Legibilidade**: o nome da classe descreve exatamente o que ela faz.

---

## Estrutura de pastas

```
src/main/java/br/com/jllcaldas/gestao_cursos/
├── GestaoCursosApplication.java        # Classe principal (entrypoint)
└── modules/
    └── cursos/
        ├── controllers/
        │   └── CursoController.java     # Endpoints REST
        ├── dto/
        │   ├── CursoRequestDTO.java        # Payload de criação
        │   └── CursoUpdateRequestDTO.java  # Payload de atualização
        ├── entidades/
        │   └── EntidadeCurso.java       # Mapeamento da tabela `curso`
        ├── repositories/
        │   └── CursoRepository.java     # Interface JpaRepository
        └── usecases/
            ├── CriarCursoUseCase.java
            ├── ListarCursosUseCase.java
            ├── AtualizarCursoUseCase.java
            ├── DeletarCursoUseCase.java
            └── AlternarAtivoCursoUseCase.java
```

---

## Como executar

### Pré-requisitos

- **JDK 25** instalado
- **PostgreSQL** rodando localmente (porta padrão `5432`)
- **Maven** (ou usar o wrapper `mvnw` incluído no projeto)

### 1. Criar o banco no PostgreSQL

```sql
CREATE DATABASE gestao_cursos;
```

### 2. Configurar credenciais (se necessário)

Edite `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gestao_cursos
spring.datasource.username=postgres
spring.datasource.password=postgres
```

> O Hibernate está configurado com `ddl-auto=update`, então as tabelas são criadas automaticamente na primeira execução.

### 3. Rodar a aplicação

No Windows (PowerShell):

```powershell
./mvnw spring-boot:run
```

Em sistemas Unix:

```bash
./mvnw spring-boot:run
```

A API ficará disponível em: **http://localhost:8080**

---

## Endpoints da API

Base URL: `http://localhost:8080/cursos`

| Método | Endpoint | Descrição | Status sucesso |
|---|---|---|---|
| `POST` | `/cursos/` | Cria um novo curso | `200 OK` |
| `GET` | `/cursos/` | Lista todos os cursos | `200 OK` |
| `PUT` | `/cursos/{id}` | Atualiza nome/categoria de um curso | `200 OK` |
| `PATCH` | `/cursos/{id}/ativo` | Alterna o status `ativo` (toggle) | `200 OK` |
| `DELETE` | `/cursos/{id}` | Remove um curso | `204 No Content` |

---

## Exemplos de requisição

### Criar curso — `POST /cursos/`

**Request:**

```json
{
  "nome": "Java Spring Boot",
  "categoria": "Backend"
}
```

**Response — 200 OK:**

```json
{
  "id": "f5a3e7c2-4a1b-4e3a-9c2d-8e5b1f3c2a4d",
  "nome": "Java Spring Boot",
  "categoria": "Backend",
  "ativo": true,
  "criadoEm": "2026-04-30T22:10:15.123",
  "atualizadoEm": "2026-04-30T22:10:15.123"
}
```

**Validações:**
- `nome`: obrigatório, não vazio
- `categoria`: obrigatório, não vazio
- `ativo`: definido automaticamente como `true`

### Listar cursos — `GET /cursos/`

**Response — 200 OK:**

```json
[
  {
    "id": "f5a3e7c2-4a1b-4e3a-9c2d-8e5b1f3c2a4d",
    "nome": "Java Spring Boot",
    "categoria": "Backend",
    "ativo": true,
    "criadoEm": "2026-04-30T22:10:15.123",
    "atualizadoEm": "2026-04-30T22:10:15.123"
  }
]
```

### Atualizar curso — `PUT /cursos/{id}`

Atualiza **nome** e **categoria**. O status `ativo` não é alterado por este endpoint.

**Request:**

```json
{
  "nome": "Java Spring Boot Avançado",
  "categoria": "Backend Java"
}
```

**Response — 200 OK:** retorna a entidade atualizada.

### Alternar status ativo — `PATCH /cursos/{id}/ativo`

Inverte o valor de `ativo`. Não recebe corpo na requisição.

**Request:** _(sem body)_

**Response — 200 OK:** retorna a entidade com `ativo` invertido.

### Deletar curso — `DELETE /cursos/{id}`

**Response — 204 No Content** (sem corpo).

---

## Modelo de dados

### Tabela `curso`

| Coluna | Tipo | Restrições | Observação |
|---|---|---|---|
| `id` | UUID | PK | Gerado automaticamente |
| `nome` | VARCHAR | NOT NULL | |
| `categoria` | VARCHAR | NOT NULL | |
| `ativo` | BOOLEAN | NOT NULL | Default `true` na criação |
| `criado_em` | TIMESTAMP | NOT NULL | Preenchido pelo Hibernate |
| `atualizado_em` | TIMESTAMP | NOT NULL | Preenchido pelo Hibernate |

---

## Próximos passos

Algumas evoluções planejadas:

- [ ] Tratamento global de exceções com `@RestControllerAdvice` (404 ao invés de 500 quando recurso não existe)
- [ ] DTO de resposta separado da entidade (`CursoResponseDTO`)
- [ ] Endpoint `GET /cursos/{id}` para buscar um curso específico
- [ ] Filtros na listagem (por categoria, por status ativo)
- [ ] Paginação na listagem
- [ ] Autenticação e autorização (Spring Security + JWT)
- [ ] Documentação interativa com Swagger/OpenAPI
- [ ] Testes unitários e de integração

---

## Autor

**Jorge Caldas** — [@jllcaldas](https://github.com/jllcaldas)
