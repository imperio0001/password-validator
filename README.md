# 🔐 Password Validator API

API REST desenvolvida em **Java + Spring Boot** para validação de senhas seguindo princípios de **Clean Architecture** e boas práticas de engenharia de software.

---

## 🚀 Objetivo

Fornecer um serviço desacoplado e testável para validação de senhas com regras configuráveis, mantendo o domínio independente de frameworks e detalhes de infraestrutura.

---

## 🧠 Arquitetura

O projeto segue os princípios da **Clean Architecture**, separando responsabilidades em camadas bem definidas:

```
src/main/java/com/marcos/passwordvalidator/

├── domain/            # Regras de negócio puras
│   ├── rule/
│   └── validator/
│
├── application/       # Casos de uso e DTOs
│   ├── usecase/
│   └── dto/
│
├── infrastructure/    # Entrada e configuração (Spring)
│   ├── controller/
│   └── config/
```

### 🔑 Princípios aplicados:

* Separação de responsabilidades (SRP)
* Inversão de dependência (DIP)
* Baixo acoplamento
* Alta testabilidade

---

## ⚙️ Regras de Validação

Uma senha válida deve:

* Ter no mínimo **8 caracteres**
* Conter **pelo menos uma letra maiúscula**
* Conter **pelo menos um número**
* Conter **pelo menos um caractere especial** (`!@#$%^&*()`)
* **Não conter espaços**

---

## 📦 Tecnologias utilizadas

* Java 17+
* Spring Boot 4.0.5
* Maven
* Lombok

---

## ▶️ Como executar o projeto

### Pré-requisitos:

* Java 17+
* Maven instalado

### Executando:

```bash
mvn spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8080
```

---

## 🔥 Endpoint

### 📌 Validar senha

**POST** `/password/validate`

### Request:

```json
{
  "password": "Abc123!"
}
```

### Response (válida):

```json
{
  "valid": true,
  "errors": []
}
```

### Response (inválida):

```json
{
  "valid": false,
  "errors": [
    "Password must have at least 8 characters",
    "Password must contain at least one special character"
  ]
}
```

---

## 🧪 Testando via curl

```bash
curl -X POST http://localhost:8080/password/validate \
-H "Content-Type: application/json" \
-d '{"password":"Abc123"}'
```

---

## 🧩 Extensibilidade

A arquitetura permite adicionar novas regras facilmente:

1. Criar uma nova classe implementando `PasswordRule`
2. Registrar a regra no `AppConfig`

Exemplo:

```java
public class NoRepeatedCharactersRule implements PasswordRule {
    @Override
    public String validate(String password) {
        // lógica aqui
        return null;
    }
}
```

---

## 🧠 Decisões de Design

* Regras de validação isoladas no domínio
* Use case responsável pela orquestração
* Controller apenas como camada de entrada
* Injeção de dependência via configuração explícita

---

## 🚀 Melhorias futuras

* Testes unitários com JUnit + Mockito
* Documentação com Swagger (OpenAPI)
* Containerização com Docker
* Pipeline CI/CD
* Validação internacionalizada (i18n)

---

## 👨‍💻 Autor

Desenvolvido por **Marcos Imperio**

---

## 💡 Observação

Este projeto foi construído com foco em demonstrar conhecimento em:

* Arquitetura limpa
* Boas práticas de backend
* Organização de código em nível profissional

---

