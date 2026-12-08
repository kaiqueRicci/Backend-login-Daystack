# Daystack — API de Autenticação

API REST responsável pelo gerenciamento de usuários e autenticação da plataforma **Daystack**, desenvolvida utilizando Java e Spring Boot.

O projeto implementa autenticação baseada em **JSON Web Token (JWT)**, gerenciamento de usuários e controle de acesso utilizando Spring Security.

A API faz parte da arquitetura do Daystack, sendo responsável pela autenticação e disponibilização das informações do usuário autenticado para os demais serviços da aplicação.

## Tecnologias utilizadas

- **Java 25** — Linguagem de programação.
- **Spring Boot 4.1.2** — Framework para desenvolvimento da aplicação.
- **Spring Security** — Autenticação e controle de acesso.
- **Spring Data JPA** — Persistência e gerenciamento de entidades.
- **PostgreSQL 17** — Banco de dados relacional.
- **JWT (JJWT)** — Geração e validação de tokens de autenticação.
- **Bean Validation** — Validação dos dados recebidos pela API.
- **SpringDoc OpenAPI** — Documentação dos endpoints.
- **Maven** — Gerenciamento de dependências e build.
- **Docker** — Containerização da aplicação e infraestrutura.
- **Render** — Hospedagem da aplicação.

## Funcionalidades

- Cadastro de usuários.
- Autenticação de usuários por e-mail e senha.
- Geração de tokens JWT.
- Validação de tokens para acesso a recursos protegidos.
- Criptografia de senhas utilizando BCrypt.
- Consulta dos dados do usuário autenticado.
- Modelagem de perfis e permissões.
- Validação de dados de entrada.
- Documentação da API com Swagger/OpenAPI.

## Arquitetura

O Daystack utiliza serviços separados para organizar suas responsabilidades.

A API de autenticação é responsável pelo gerenciamento das credenciais e pela emissão dos tokens JWT utilizados na comunicação com os demais serviços.

```text
                 DAYSTACK
                    |
          +---------+---------+
          |                   |
     Front-end            Back-end
      Angular                 |
          |                   |
          +--------+----------+
                   |
             API Login
                   |
          +--------+---------+
          |                  |
     Spring Security     PostgreSQL
          |
      JWT Token
          |
     API de Tarefas
```

## Executando o projeto localmente

### Pré-requisitos

Antes de começar, você precisará ter instalado:

- Java 25 ou superior.
- Docker e Docker Compose.
- Git.

### 1. Clone o repositório

```bash
git clone https://github.com/kaiqueRicci/Backend-login-Daystack.git
```

Entre no diretório:

```bash
cd Backend-login-Daystack
```

### 2. Configure as variáveis de ambiente

Crie o arquivo `.env` utilizando o arquivo de exemplo:

```bash
cp .env.example .env
```

Configure as variáveis:

| Variável | Descrição |
|---|---|
| DATABASE_USERNAME | Usuário do PostgreSQL |
| DATABASE_PASSWORD | Senha do PostgreSQL |
| SECRET | Chave secreta utilizada na assinatura dos JWTs |
| EXPIRATION | Tempo de validade do token em milissegundos |

**Importante:** utilize uma chave secreta forte e aleatória para o JWT. Nunca compartilhe o arquivo `.env` ou envie credenciais para o GitHub.

### 3. Execute a aplicação com Docker Compose

```bash
docker compose up --build
```

O Docker Compose será responsável por inicializar:

- PostgreSQL.
- pgAdmin.
- API de autenticação.

### 4. Acesse a aplicação

| Serviço | Endereço |
|---|---|
| API de autenticação | http://localhost:8082 |
| Swagger UI | http://localhost:8082/swagger-ui/index.html |
| OpenAPI JSON | http://localhost:8082/v3/api-docs |
| pgAdmin | http://localhost:8080 |

## Variáveis de ambiente

As configurações da aplicação são externalizadas por variáveis de ambiente, permitindo utilizar diferentes configurações para desenvolvimento e produção.

Principais variáveis:

```properties
DATABASE_USERNAME=
DATABASE_PASSWORD=
SECRET=
EXPIRATION=3600000
```

## Containerização e Deploy

A aplicação utiliza Docker para gerar uma imagem independente do ambiente de execução.

O `Dockerfile` utiliza um processo de build em múltiplas etapas (*Multi-stage Build*), separando o ambiente de compilação do ambiente final de execução.

O projeto também possui configuração de infraestrutura como código com `render.yaml`, permitindo configurar o serviço e o banco de dados PostgreSQL na plataforma Render.

## Documentação da API

A documentação dos endpoints é disponibilizada através do Swagger UI, permitindo visualizar e testar as operações disponibilizadas pela API.

Após iniciar a aplicação, acesse:

```text
http://localhost:8082/swagger-ui/index.html
```

## Projeto relacionado

O Daystack é uma aplicação de gerenciamento de tarefas que utiliza serviços independentes para organizar suas responsabilidades.

- **Backend Login:** serviço de autenticação e gerenciamento de usuários.
- **Backend Tarefas:** serviço responsável pelo gerenciamento das tarefas.
- **Frontend:** interface de interação com a plataforma.

---

**Desenvolvido por Kaique Ricci**

Projeto desenvolvido com o objetivo de aplicar conhecimentos em Java, Spring Boot, desenvolvimento de APIs REST, autenticação JWT, persistência de dados e containerização com Docker.
