# Budgeting API

Projeto desenvolvido no curso **Santander 2026 - AI Java Back-end**, da DIO.

A aplicação utiliza o Google Gemini para interpretar áudios com comandos relacionados a transações financeiras.

## O que o projeto faz

- Cria transações financeiras;
- Consulta transações por categoria;
- Recebe arquivos de áudio;
- Extrai descrição, valor e categoria usando IA;
- Salva transações no banco de dados utilizando Tool Calling.

## Tecnologias

- Java 25;
- Spring Boot;
- Spring AI;
- Google Gemini;
- Spring Data JPA;
- MySQL;
- Docker Compose;
- Maven.

## Como executar

Configure a variável de ambiente:

```text
GEMINI_API_KEY=sua-chave-do-gemini
```

Inicie o banco de dados:

```powershell
docker compose up -d
```

Execute a aplicação:

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação estará disponível em:

```text
http://localhost:8080
```

## Principais endpoints

### Criar uma transação

```http
POST /transactions
```

Exemplo:

```json
{
  "description": "Compra no supermercado",
  "amount": 80,
  "category": "GROCERIES"
}
```

### Consultar transações por categoria

```http
GET /transactions/GROCERIES
```

Categorias disponíveis:

```text
GROCERIES
PHARMA
AUTO
```

### Processar uma transação por áudio

```http
POST /transactions/ai
```

Exemplo:

```powershell
curl -X POST http://localhost:8080/transactions/ai `
  -F "file=@audio.m4a"
```

O Gemini analisa o áudio, identifica os dados da transação e utiliza uma ferramenta da aplicação para salvar o registro no banco.

## Melhoria implementada

A principal melhoria foi adaptar o projeto para utilizar o Google Gemini no processamento dos áudios.

Também foram implementados:

- Persistência com MySQL e JPA;
- Tool Calling para salvar transações;
- Consulta de transações por categoria;
- Integração com Docker Compose.

## O que aprendi

Durante o projeto, aprendi:

- Como configurar o Spring AI;
- Como utilizar `ChatModel` e `ChatClient`;
- Como enviar áudio para um modelo multimodal;
- Como utilizar Tool Calling;
- Como integrar IA com funções reais da aplicação;
- Como persistir dados com Spring Data JPA;
- Como criar endpoints REST;
- Como utilizar MySQL com Docker.

## Observação

A geração de áudio a partir de texto ainda não foi implementada. O projeto está focado no recebimento de áudio, interpretação pela IA e persistência das transações.
