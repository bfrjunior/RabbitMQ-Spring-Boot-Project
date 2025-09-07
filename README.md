# RabbitMQ Spring Boot Project

Projeto demonstrando comunicação assíncrona entre microserviços usando RabbitMQ com Spring Boot.

## Estrutura do Projeto

- **Publisher** (Porta 8081): Envia mensagens para a fila
- **Subscriber** (Porta 8082): Recebe e processa mensagens da fila
- **RabbitMQ**: Message broker executando em Docker

## Como executar

### 1. Iniciar RabbitMQ
```bash
docker-compose up -d
```

### 2. Executar as aplicações
```bash
# Terminal 1 - Publisher
cd publisher
./mvnw spring-boot:run

# Terminal 2 - Subscriber  
cd subscriber
./mvnw spring-boot:run
```

## Testando a aplicação

### Enviar mensagem de texto
```bash
curl -d "hello world" -H "Content-Type: application/text" -X POST http://localhost:8081/publish/text
```

### Enviar objeto JSON
```bash
curl -d "{\"name\":\"João\",\"email\":\"joao@email.com\"}" -H "Content-Type: application/json" -X POST http://localhost:8081/publish/user
```

## Configurações

### RabbitMQ
- **AMQP Port:** 5672
- **Management UI:** http://localhost:15672
- **Usuário:** admin
- **Senha:** admin123

### Aplicações
- **Publisher:** http://localhost:8081
- **Subscriber:** http://localhost:8082
- **Fila:** MY_TEST_QUEUE

## Parar o ambiente
```bash
docker-compose down
```