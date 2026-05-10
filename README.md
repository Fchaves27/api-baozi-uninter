# 🥟 API REST - Baozi Store

Este projeto foi desenvolvido como requisito de Atividade Prática para a disciplina de **Desenvolvimento Web Back-End** do Centro Universitário Internacional (UNINTER).

## 📖 Sobre o Projeto

A Baozi Store é uma pequena loja fictícia especializada na venda de pãozinho chinês. Para melhorar a organização do negócio, este projeto consiste em uma API REST simples projetada para gerenciar e informatizar o controle básico de:
- Clientes
- Produtos
- Pedidos

## 🚀 Tecnologias Utilizadas

O projeto foi construído utilizando as seguintes tecnologias e frameworks:
- **Java** (JDK 17/21)
- **Spring Boot** (Framework principal)
- **Spring Web** (Criação dos endpoints REST)
- **Spring Data JPA** (Persistência de dados)
- **H2 Database** (Banco de dados relacional em memória)
- **Maven** (Gerenciador de dependências)

## 🏗️ Arquitetura

O projeto segue o padrão arquitetural MVC (Model-View-Controller) adaptado para APIs REST, dividido nos seguintes pacotes:
- `model`: Contém as entidades JPA (`Cliente`, `Produto`, `Pedido`).
- `repository`: Contém as interfaces do Spring Data JPA.
- `controller`: Contém as classes controladoras que expõem os endpoints REST.

## 🔌 Endpoints da API

A API foi testada utilizando o **Postman** e possui as seguintes rotas base:

### 🧑‍🤝‍🧑 Clientes (`/clientes`)
- `POST /clientes`: Cadastra um novo cliente.
- `GET /clientes`: Lista todos os clientes cadastrados.
- `GET /clientes/{id}`: Busca um cliente específico pelo ID.
- `DELETE /clientes/{id}`: Remove um cliente pelo ID.

### 🥟 Produtos (`/produtos`)
- `POST /produtos`: Cadastra um novo produto.
- `GET /produtos`: Lista todos os produtos cadastrados.
- `GET /produtos/{id}`: Busca um produto específico pelo ID.
- `DELETE /produtos/{id}`: Remove um produto pelo ID.

### 📦 Pedidos (`/pedidos`)
- `POST /pedidos`: Registra um novo pedido (vinculando Cliente e Produto).
- `GET /pedidos`: Lista todos os pedidos.
- `GET /pedidos/{id}`: Busca um pedido específico pelo ID.
- `DELETE /pedidos/{id}`: Remove um pedido pelo ID.

## ⚙️ Como Executar o Projeto

1. Clone este repositório para a sua máquina local.
2. Certifique-se de ter o **Java (JDK)** e o **Maven** instalados.
3. Abra o projeto na sua IDE de preferência (VS Code, IntelliJ IDEA, Eclipse).
4. Execute o arquivo principal da aplicação (ex: `DemoApplication.java`).
5. A API estará rodando localmente na porta `8080` (`http://localhost:8080`).

---
**Desenvolvido por:** Felipe Augusto - RU: 5169048 (Aluno de Ciência da Computação - Uninter)
