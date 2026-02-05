# 🏦 Bank Simulator API

API REST desenvolvida em **Java 17 + Spring Boot** que simula operações bancárias fundamentais, com foco em **consistência transacional, regras de negócio e arquitetura utilizada em sistemas financeiros**.

Este projeto foi criado com o objetivo de **demonstrar domínio prático de back-end**, sendo especialmente relevante para processos seletivos em **instituições financeiras e bancos**.

---

## 🎯 Motivação

Sistemas bancários exigem:
- Integridade de dados
- Regras de negócio bem definidas
- Tratamento correto de erros
- Operações financeiras confiáveis

Este projeto aborda esses pontos simulando cenários reais, como **transferência entre contas**, **controle de saldo** e **validações críticas**.

---

## 🧠 Domínio do Problema

- Um **cliente** pode possuir múltiplas **contas**
- Cada **conta** pertence a um único cliente
- Uma **transação** representa uma movimentação financeira
- Transferências envolvem **débito e crédito atômicos**
- Não é permitido saldo negativo
- Erros de negócio são tratados explicitamente

---

## 🛠 Tecnologias Utilizadas

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database (ambiente de desenvolvimento)
- Maven
- Jakarta Validation

---

## 🧱 Arquitetura e Organização

```text
src/main/java/com/yohan/banksimulatorapi
│
├── controller        → Camada de exposição REST
├── dto               → Objetos de entrada (proteção do domínio)
├── exception         → Exceções de negócio + handler global
├── model             → Entidades JPA (domínio)
├── repository        → Persistência (Spring Data JPA)
├── service           → Regras de negócio
└── BankSimulatorApiApplication.java

🔐 Tratamento de Erros

O projeto utiliza exceções customizadas e um GlobalExceptionHandler, garantindo respostas HTTP semânticas:

Situação	Status
Cliente não encontrado	404
Conta não encontrada	404
Saldo insuficiente	400
Documento duplicado	409

🚀 Execução do Projeto
Pré-requisitos

Java 17

Maven

Executar
git clone https://github.com/yohansoliveira/bank-simulator-api.git
cd bank-simulator-api
./mvnw spring-boot:run

Aplicação disponível em:
http://localhost:8080

🧪 Fluxo de Testes (Postman)
Base URL
http://localhost:8080/api/v1

1️⃣ Criar Cliente

POST /clients

{
  "name": "João Silva",
  "document": "12345678901"
}

2️⃣ Criar Conta

POST /accounts/{clientId}

3️⃣ Crédito

POST /transactions/credit/{accountId}?amount=1000.00

4️⃣ Débito

POST /transactions/debit/{accountId}?amount=200.00

5️⃣ Transferência entre Contas

POST /transactions/transfer

{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 300.00
}


✔️ Retorna 204 No Content, padrão para operações financeiras concluídas com sucesso.

6️⃣ Extrato de Conta

GET /transactions/account/{accountId}

📚 Conceitos Técnicos Demonstrados

RESTful API

DTO Pattern

Exception Handling Global

Regras de negócio financeiras

Transações atômicas

Clean Code

Arquitetura em camadas

🧩 Diferencial em Entrevistas

Este projeto demonstra:

Capacidade de modelar domínio bancário

Atenção a regras críticas

Organização de código em padrão corporativo

Conhecimento prático além de CRUD

👨‍💻 Autor

Yohan Oliveira
GitHub: https://github.com/yohansoliveira

🔮 Próximos Passos

Autenticação e autorização (Spring Security)

Persistência em PostgreSQL

Logs de auditoria

Testes automatizados

Controle de concorrência