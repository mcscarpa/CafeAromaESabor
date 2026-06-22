# Café Aroma & Sabor - Gestão de Cafeteria

## Sobre o Projeto

O **Café Aroma & Sabor** é uma aplicação web desenvolvida para auxiliar na gestão de uma cafeteria, permitindo o controle de produtos, estoque e usuários.

Este projeto foi desenvolvido como parte do curso técnico de **Desenvolvimento de Software do SENAI "Antonio Ermírio de Moraes" (Alumínio-SP)**, com o objetivo de aplicar na prática todas as etapas do ciclo de desenvolvimento de software, desde o levantamento de requisitos até a entrega da aplicação funcional.

A aplicação tem como foco oferecer uma solução simples e eficiente para gerenciamento interno de uma cafeteria.

---

## Funcionalidades

### 📦 Gestão de Estoque
- Controle de entrada e saída de produtos;
- Atualização automática de quantidade em estoque;
- Histórico das movimentações realizadas;
- Alertas de estoque baixo.

### 🛒 Produtos
- Cadastro de produtos;
- Visualização dos produtos cadastrados;
- Edição de informações;
- Exclusão de produtos.

### 👥 Usuários
- Cadastro de funcionários;
- Gerenciamento de usuários do sistema;
- Controle de acesso através de autenticação.

### 🔔 Alertas
- Aviso de produtos com estoque reduzido;
- Notificação de produtos próximos da validade.

### 🔐 Autenticação
- Sistema de login;
- Restrição de acesso às funcionalidades do sistema.

---

## Tecnologias Utilizadas

- Java
- Spring Boot
- Thymeleaf
- Spring Data JPA / Hibernate
- MySQL
- Bootstrap
- Maven

---

## Estrutura do Projeto

```
src
 └── main
     ├── java
     │    └── controllers
     │    └── models
     │    └── repositories
     │    └── services
     │
     └── resources
          ├── templates
          ├── static
          └── application.properties
```

---

## Como Executar o Projeto

### Pré-requisitos

Antes de iniciar, certifique-se de possuir:

- Java JDK 21 ou superior;
- Maven instalado;
- MySQL configurado e em execução.

---

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/CafeAromaESabor.git
```

Entre na pasta:

```bash
cd CafeAromaESabor
```

---

### 2. Configure o banco de dados

Abra o arquivo:

```
src/main/resources/application.properties
```

Configure as informações do MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nome_do_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

---

### 3. Execute a aplicação

Pelo terminal:

```bash
mvn spring-boot:run
```

---

### 4. Acesse o sistema

Abra o navegador e acesse:

```
http://localhost:8080
```

---

## Projeto Acadêmico

Desenvolvido para fins educacionais como parte da formação técnica em Desenvolvimento de Sistemas.
