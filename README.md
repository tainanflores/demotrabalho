# Baozi Store API

## Sobre o Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de Desenvolvimento Web Back-End.

A aplicação consiste em uma API REST para a loja fictícia **Baozi Store**, responsável pelo gerenciamento de clientes, produtos e pedidos. A API foi construída utilizando Java, Spring Boot, Spring Data JPA e MySQL, seguindo a arquitetura MVC.

## Funcionalidades

### Cliente
- Cadastrar cliente
- Listar clientes
- Buscar cliente por ID
- Excluir cliente

### Produto
- Cadastrar produto
- Listar produtos
- Buscar produto por ID
- Excluir produto

### Pedido
- Cadastrar pedido
- Listar pedidos
- Buscar pedido por ID
- Excluir pedido

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Maven
- Postman

## Estrutura do Projeto

```text
src/main/java

com.example.demotrabalho

├── controller
│   ├── ClienteController
│   ├── ProdutoController
│   └── PedidoController
│
├── model
│   ├── Cliente
│   ├── Produto
│   └── Pedido
│
├── repository
│   ├── ClienteRepository
│   ├── ProdutoRepository
│   └── PedidoRepository
│
└── DemotrabalhoApplication
```

## Endpoints

### Clientes

| Método | Endpoint |
|----------|----------|
| POST | /clientes |
| GET | /clientes |
| GET | /clientes/{id} |
| DELETE | /clientes/{id} |

### Produtos

| Método | Endpoint |
|----------|----------|
| POST | /produtos |
| GET | /produtos |
| GET | /produtos/{id} |
| DELETE | /produtos/{id} |

### Pedidos

| Método | Endpoint |
|----------|----------|
| POST | /pedidos |
| GET | /pedidos |
| GET | /pedidos/{id} |
| DELETE | /pedidos/{id} |

## Exemplo de Dados Utilizados

### Cliente

```json
{
  "nome": "Tainan5266864",
  "clienteDesde": "2026-01-01"
}
```

### Produto

```json
{
  "nome": "Bao Tradicional",
  "preco": 18.00,
  "estoque": true
}
```

### Pedido

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2
}
```

## Situação Fictícia

A Baozi Store é uma pequena loja que vende pão chinês. Para melhorar a organização do negócio, foi criado um sistema simples para controlar clientes, produtos e pedidos.

Um cliente chamado **Tainan5266864** realizou seu cadastro no sistema. O produto vendido pela loja chama-se **Bao Tradicional** e é comercializado por unidade ao valor de **R$ 18,00**.

Em um determinado momento, o cliente realizou um pedido de **2 unidades** do produto. O sistema registra o cliente, o produto comprado e a quantidade solicitada, facilitando o controle da loja e o gerenciamento das vendas.

## Autor

**Tainan Rezende Flores**  
RU: **5266864**