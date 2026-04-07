# User API with Spring Boot & Swagger

Este projeto é uma API RESTful para criação de usuários com foco em validação de dados e documentação automática.

## 🚀 Tecnologias
* Java 21
* Spring Boot 3.5.x
* Bean Validation (Hibernate Validator)
* SpringDoc OpenAPI (Swagger UI)

## 🛠️ Como rodar o projeto
1. Clone o repositório
2. Execute `./mvnw spring-boot:run`
3. Acesse a documentação em: `http://localhost:8080/swagger-ui/index.html`

## ✅ Validações Implementadas
* O nome deve ter no mínimo 3 caracteres.
* A idade deve ser um número positivo.
* Retorno de erro personalizado via @ControllerAdvice.