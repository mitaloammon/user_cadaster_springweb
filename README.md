# 👤 User Cadaster API

API REST desenvolvida em **Spring Web** para cadastro e gerenciamento de usuários.  
O projeto permite criar, consultar, atualizar e remover usuários, utilizando **hash de senha com BCrypt**.

> 📌 Projeto com foco educacional para estudo de Spring Boot, APIs REST e boas práticas.

---

## 🛠 Tecnologias Utilizadas

- Java 21+
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Spring Security Crypto (BCrypt)
- H2 Database (ambiente de desenvolvimento)
- Maven

---

## 🚀 Como rodar o projeto localmente

### 🔹 Pré-requisitos

- Java 21 instalado
- Maven ou Maven Wrapper
- VS Code, IntelliJ ou terminal

[Atenção: Certifique-se de ter em sua IDE ou Editor de Código as extensões necessárias para executar a aplicação]

---

### 🔹 Clonar o repositório

```bash


git clone https://github.com/mitaloammon/user_cadaster_springweb
cd user-cadaster

mvnw.cmd spring-boot:run

http://localhost:8081

Body (JSON)

{
  "email": "",
  "name": "",
  "number": "",
  "password": ""
}

