# BFF Comentários da Bíblia

Backend for frontend responsável por orquestrar consultas de comentários bíblicos. O projeto possui integração com o **[SRV Comentários da Bíblia](https://github.com/valdirsantos714/srv-comentarios-biblia)**, realizando chamadas HTTP ao serviço externo, mapeando os dados recebidos e expondo uma API REST padronizada para aplicações frontend.

## Funcionalidades

- Consulta de comentários por livro, capítulo e autor.
- Integração com o **[SRV Comentários da Bíblia](https://github.com/valdirsantos714/srv-comentarios-biblia)** utilizando Spring Cloud OpenFeign.
- Mapeamento das respostas externas para modelos de domínio e respostas da API com MapStruct.
- Parametrização opcional do autor da obra bíblica.
- Normalização e limpeza do texto dos comentários.
- Tratamento padronizado de erros de requisição e integração.
- Documentação dos endpoints e modelos com OpenAPI/Swagger.
- Endpoints de monitoramento fornecidos pelo Spring Boot Actuator.
- Testes unitários de clients, controllers, mappers e services com JUnit 5 e Mockito.

## Tecnologias utilizadas

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Cloud OpenFeign 2026.0.0
- MapStruct 1.6.3
- Lombok
- SpringDoc OpenAPI / Swagger UI
- Spring Boot Actuator
- Bean Validation
- JUnit 5 e Mockito
- Maven
- Docker

## Arquitetura e integração

O BFF recebe as requisições dos clientes e consulta o [`SRV Comentários da Bíblia`](https://github.com/valdirsantos714/srv-comentarios-biblia) pela configuração do OpenFeign:

```text
Cliente / Frontend
        |
        v
BFF Comentários da Bíblia
        |
        |  OpenFeign
        v
SRV Comentários da Bíblia
https://github.com/valdirsantos714/srv-comentarios-biblia
```

O endpoint externo utilizado pelo BFF é:

```text
GET /srv-comentarios-biblia/api/commentaries?book={livro}&chapter={capitulo}&author={autor}
```

## Estrutura principal

```text
src/
├── main/java/com/valdirsantos714/bff/comentarios/
│   ├── api/controller/    # Endpoints REST
│   ├── api/response/      # Objetos retornados pela API
│   ├── client/            # Cliente OpenFeign e DTOs externos
│   ├── config/            # Configuração do OpenAPI
│   ├── domain/model/      # Modelos de domínio
│   ├── exception/         # Exceções e tratamento global
│   ├── mapper/            # Conversões MapStruct
│   ├── service/           # Orquestração das consultas
│   └── constants/         # Constantes de propriedades JSON
└── test/java/             # Testes unitários e fixtures
```

## Endpoint

### Consultar comentários

```http
GET /bff-comentarios-biblia/api/commentaries?book={livro}&chapter={capitulo}&author={autor}
```

| Parâmetro | Obrigatório | Descrição |
|---|---:|---|
| `book` | Sim | Livro bíblico a consultar. |
| `chapter` | Sim | Número do capítulo. |
| `author` | Não | Autor dos comentários. |

Exemplo:

```bash
curl "http://localhost:8080/bff-comentarios-biblia/api/commentaries?book=John&chapter=3&author=Author"
```

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "commentary": "Texto do comentário"
  }
]
```

## Documentação e monitoramento

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Health: `http://localhost:8080/actuator/health`
- Actuator: `http://localhost:8080/actuator`

## Respostas de erro

Os erros são retornados no formato padronizado:

```json
{
  "timestamp": "2026-12-10T16:47:07Z",
  "status": 404,
  "code": "BFF_COMENTARIOS_007",
  "message": "Nenhum comentário encontrado para os parâmetros fornecidos",
  "path": "/bff-comentarios-biblia/api/commentaries"
}
```

## Configuração

O BFF utiliza as seguintes variáveis de ambiente:

| Variável | Padrão | Descrição                                                                                            |
|---|---|------------------------------------------------------------------------------------------------------|
| `SERVER_PORT` | `8080` | Porta da aplicação BFF.                                                                              |
| `APP_NAME` | `BFF-COMENTARIOS-BIBLIA` | Nome da aplicação.                                                                                   |
| `OPENAPI_TITLE` | `BFF Comentarios` | Título da documentação OpenAPI.                                                                      |
| `OPENAPI_DESCRIPTION` | `Backend for frontend para serviços de comentários bíblicos.` | Descrição da API.                                                                                    |
| `OPENAPI_VERSION` | `1.0.0` | Versão da documentação.                                                                              |
| `SRV_COMENTARIOS_BIBLIA_URL` | `http://localhost:8081` | URL base do [SRV Comentários da Bíblia](https://github.com/valdirsantos714/srv-comentarios-biblia).  |
| `FEIGN_CONNECT_TIMEOUT` | `5000` | Timeout de conexão em milissegundos.                                                                 |
| `FEIGN_READ_TIMEOUT` | `10000` | Timeout de leitura em milissegundos.                                                                 |
| `APP_LOG_LEVEL` | `INFO` | Nivel de log da aplicação.                                                                           |
| `FEIGN_LOG_LEVEL` | `DEBUG` | Nivel de log do cliente Feign.                                                                       |

Exemplo no Windows PowerShell:

```powershell
$env:SRV_COMENTARIOS_BIBLIA_URL="http://localhost:8081"
$env:SERVER_PORT="8080"
```

## Executando localmente

Pré-requisitos:

- JDK 25
- Maven
- [SRV Comentários da Bíblia](https://github.com/valdirsantos714/srv-comentarios-biblia) em execução

```powershell
mvn spring-boot:run
```

## Executando com Docker

Compile a imagem:

```bash
docker build -t bff-comentarios-biblia .
```

Execute o contêiner:

```bash
docker run --rm -p 8080:8080 \
  -e SRV_COMENTARIOS_BIBLIA_URL="http://host.docker.internal:8081" \
  bff-comentarios-biblia
```
