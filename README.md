# Event Ticketing API

API REST para gerenciamento de eventos e venda de ingressos. O projeto reúne autenticação, setores com estoque, pedidos, pagamentos, emissão de tickets e check-in.

## Tecnologias

- Java 25 e Spring Boot 4.1
- Spring Security e JWT
- Spring Data JPA e PostgreSQL
- Bean Validation
- MapStruct e Lombok
- Maven

## Regras de negócio implementadas

- Cadastro e autenticação de usuários
- Eventos associados a perfis organizadores
- Setores com preço, período de venda e quantidade disponível
- Bloqueio pessimista do setor durante a criação do pedido
- Geração de tickets para os titulares informados
- Pagamentos vinculados ao pedido
- Check-in de ingressos
- Expiração automática de pedidos por tarefa agendada
- Tratamento centralizado de exceções

## Endpoints principais

| Recurso | Endpoints |
|---|---|
| Autenticação | `POST /auth/register`, `POST /auth/login` |
| Eventos | `POST /events`, `GET /events`, `GET /events/{id}`, `PUT /events/{id}` |
| Setores | `POST /events/{eventId}/sectors`, `GET /events/{eventId}/sectors` |
| Pedidos | `POST /orders` |
| Pagamentos | `POST /orders/{orderId}/payment` |
| Check-in | `POST /checkin` |

Os endpoints protegidos esperam um token no header:

```http
Authorization: Bearer <token>
```

## Configuração

Use o `.env.example` como referência e disponibilize estas variáveis no ambiente:

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/event_ticketing
DB_USER=postgres
DB_PASS=postgres
KEY_JWT=uma-chave-com-pelo-menos-32-caracteres
EXPIRATION_KEY=86400000
```

## Execução

```bash
./mvnw spring-boot:run
```

## Testes

```bash
./mvnw test
```

## Estrutura

O projeto separa controllers, services, repositories, entidades, DTOs, mappers, segurança, validações e tratamento de exceções.

## Status

Projeto em desenvolvimento. O ambiente atual usa `ddl-auto: create-drop`; migrations, Docker Compose e uma suíte completa de testes ainda fazem parte das próximas etapas.
