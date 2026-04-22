# Spring Boot Essentials

![Java](https://img.shields.io/badge/Java-17-red)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-6DB33F)
![Maven](https://img.shields.io/badge/build-Maven-C71A36)
![License](https://img.shields.io/badge/license-MIT-blue)

API REST de exemplo desenvolvida com Spring Boot para operações básicas de produtos e para demonstrar conceitos iniciais de controllers, services, DTOs, tratamento global de exceções e documentação com Swagger/OpenAPI.

## Status do Projeto

Projeto em desenvolvimento com foco educacional e de portfólio.

## Visão Geral

O projeto expõe dois grupos principais de endpoints:

- `v1/products`: CRUD simples de produtos
- `v1/hello`: endpoints de teste para entender parâmetros de rota, query params e requisições `POST`

Os dados de produtos são mantidos em memória, em uma lista estática. Isso torna o projeto ideal para estudo e prática, mas não para uso em produção.

## Objetivo do Projeto

Este projeto foi criado para praticar fundamentos importantes de APIs REST com Spring Boot, incluindo:

- criação de endpoints HTTP
- organização em camadas
- uso de DTOs e entidades
- tratamento centralizado de exceções
- documentação automática da API

Ele pode ser usado como base inicial para evoluir para uma aplicação com banco de dados, validações, autenticação e testes mais robustos.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 4.0.5
- Spring Web MVC
- Lombok
- Springdoc OpenAPI / Swagger UI
- Maven

## Estrutura do Projeto

```text
src/main/java/br/com/kaiodev/spring_boot_essentials
├── config
├── controller
│   ├── HelloWordController.java
│   └── ProductController.java
├── database
│   ├── model
│   │   └── ProductEntity.java
│   └── repository
├── dto
│   └── ProductDto.java
├── exception
│   ├── ErrorResponse.java
│   └── NotFoundException.java
├── handler
│   └── GlobalExceptionHandler.java
├── service
│   └── ProductService.java
└── SpringBootEssentialsApplication.java
```

## Funcionalidades

- Listar produtos cadastrados
- Criar um novo produto
- Atualizar um produto existente
- Remover um produto
- Testar endpoints simples com path variable, query param e body string
- Visualizar a documentação da API via Swagger UI

## Arquitetura Resumida

O fluxo principal da aplicação segue esta estrutura:

```text
Client -> Controller -> Service -> Lista em Memoria
                     -> DTO / Entity
                     -> Exception Handler
```

Responsabilidades por camada:

- `controller`: recebe as requisições HTTP e devolve as respostas
- `service`: concentra a regra de negócio
- `dto`: define os dados recebidos pela API
- `database/model`: representa os dados retornados e manipulados
- `handler`: centraliza o tratamento de exceções
- `exception`: define exceções customizadas e payloads de erro

## Como Executar o Projeto

### Pré-requisitos

- Java 17 instalado
- Maven instalado e configurado no ambiente

### Passos

1. Clone o repositório:

```bash
git clone <URL_DO_SEU_REPOSITORIO>
```

2. Acesse a pasta do projeto:

```bash
cd spring-boot-essentials
```

3. Execute a aplicação:

```bash
mvn spring-boot:run
```

4. Para executar os testes automatizados:

```bash
mvn test
```

Se preferir, também é possível gerar o pacote primeiro:

```bash
mvn clean package
java -jar target/spring-boot-essentials-0.0.1-SNAPSHOT.jar
```

Por padrão, a aplicação sobe em:

```text
http://localhost:8080
```

## Documentação Swagger

Com a aplicação em execução, acesse:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Resumo Rápido das Rotas

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/v1/products` | Lista todos os produtos |
| POST | `/v1/products` | Cria um produto |
| PUT | `/v1/products/{id}` | Atualiza um produto existente |
| DELETE | `/v1/products/{id}` | Remove um produto |
| GET | `/v1/hello/{id}` | Teste com path variable |
| GET | `/v1/hello?name=valor` | Teste com query param |
| POST | `/v1/hello` | Teste com body simples |

## Endpoints

### Produtos

Base URL:

```text
/v1/products
```

#### Listar todos os produtos

```http
GET /v1/products
```

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "name": "Notebook",
    "price": 2000,
    "amount": 10
  },
  {
    "id": 2,
    "name": "Mouse",
    "price": 150,
    "amount": 50
  }
]
```

#### Criar produto

```http
POST /v1/products
Content-Type: application/json
```

Body:

```json
{
  "name": "Monitor",
  "price": 899.90,
  "amount": 15
}
```

Exemplo de resposta:

```json
{
  "id": 4,
  "name": "Monitor",
  "price": 899.90,
  "amount": 15
}
```

#### Atualizar produto

```http
PUT /v1/products/{id}
Content-Type: application/json
```

Exemplo:

```http
PUT /v1/products/2
```

Body:

```json
{
  "name": "Mouse Gamer",
  "price": 199.90,
  "amount": 40
}
```

Se o produto não existir, a API retorna erro `404 Not Found`.

#### Remover produto

```http
DELETE /v1/products/{id}
```

Exemplo:

```http
DELETE /v1/products/3
```

Resposta esperada:

```text
204 No Content
```

### Hello

Base URL:

```text
/v1/hello
```

#### Buscar com path variable

```http
GET /v1/hello/{id}
```

Exemplo:

```http
GET /v1/hello/123
```

Resposta:

```text
Hello Word!! 123
```

#### Buscar com query param

```http
GET /v1/hello?name=Kaique
```

Resposta:

```text
Hello Word with param required Kaique
```

#### Enviar texto via POST

```http
POST /v1/hello
Content-Type: text/plain
```

Body:

```text
Kaique
```

Resposta:

```text
Hello Word with POST!! Kaique
```

## Modelo de Dados

### ProductDto

Estrutura usada no body de criação e atualização:

```json
{
  "name": "string",
  "price": 0,
  "amount": 0
}
```

### ProductEntity

Estrutura retornada pela API:

```json
{
  "id": 0,
  "name": "string",
  "price": 0,
  "amount": 0
}
```

## Tratamento de Erros

O projeto possui um handler global para exceções, retornando uma estrutura no formato:

```json
{
  "message": "Product not found",
  "status": 404
}
```

Esse comportamento aparece, por exemplo, ao tentar atualizar um produto com um `id` inexistente.

## Exemplo de Fluxo de Uso

Um fluxo comum para testar a API seria:

1. Listar os produtos iniciais.
2. Criar um novo produto via `POST`.
3. Atualizar esse produto com `PUT`.
4. Consultar novamente a lista para verificar a alteração.
5. Remover o produto com `DELETE`.

## Persistência dos Dados

Atualmente os produtos são armazenados em memória dentro do service, com uma lista inicial contendo:

- Notebook
- Mouse
- Teclado

Isso significa que:

- os dados são reiniciados sempre que a aplicação for reiniciada
- não existe banco de dados configurado no momento
- o projeto está voltado para estudo e aprendizado da base do Spring Boot

## Exemplos com cURL

### Listar produtos

```bash
curl http://localhost:8080/v1/products
```

### Criar produto

```bash
curl -X POST http://localhost:8080/v1/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Headset","price":350.00,"amount":8}'
```

### Atualizar produto

```bash
curl -X PUT http://localhost:8080/v1/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Notebook Pro","price":4500.00,"amount":5}'
```

### Remover produto

```bash
curl -X DELETE http://localhost:8080/v1/products/1
```

## Possíveis Próximos Passos

- Integrar com banco de dados usando Spring Data JPA
- Adicionar validações com Bean Validation
- Melhorar os testes automatizados
- Separar camadas de request e response
- Versionar e enriquecer a documentação da API

## Publicação no GitHub

Para deixar o repositório bem apresentado, vale manter estes arquivos atualizados:

- `README.md` com instruções de uso
- `LICENSE` com a licença do projeto
- `.gitignore` para evitar subir arquivos desnecessários
- prints ou GIFs, caso futuramente exista interface visual

Se quiser publicar depois, um fluxo comum é:

```bash
git init
git add .
git commit -m "docs: adiciona documentacao inicial do projeto"
git branch -M main
git remote add origin https://github.com/seu-usuario/spring-boot-essentials.git
git push -u origin main
```

## Autor

Projeto desenvolvido para estudo de Spring Boot e construção de APIs REST.

Você pode personalizar esta seção com:

- seu nome
- seu GitHub
- seu LinkedIn
- uma breve descrição profissional