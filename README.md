# 🚀 Sistema de Gerenciamento de Funcionários

Este é um sistema robusto para gestão de funcionários, cargos e departamentos, desenvolvido em **Java** utilizando o framework **Spring Boot** e seguindo o padrão de arquitetura **MVC (Model-View-Controller)**.

## 🛠️ Tecnologias Utilizadas

*   **Linguagem:** Java 17
*   **Framework:** Spring Boot 3.x
*   **Banco de Dados:** PostgreSQL (pgAdmin)
*   **Persistência:** Spring Data JPA / Hibernate
*   **Gerenciador de Dependências:** Maven
*   **Interface:** API REST (Pronto para integração com React/Angular)

## 📂 Estrutura do Projeto (MVC)

O projeto está organizado da seguinte forma:

*   `model/`: Entidades que representam as tabelas do banco de dados.
*   `repository/`: Interfaces que gerenciam a comunicação com o banco de dados.
*   `controller/`: Camada que recebe as requisições e gerencia o fluxo de dados.
*   `view/`: (Opcional) Camada de interface ou endpoints da API.

## 🚀 Como Executar o Projeto

### 1. Configuração do Banco de Dados
1.  Abra o **pgAdmin**.
2.  Crie um banco de dados chamado `func_manager`.
3.  Execute o script SQL fornecido (`func_manager_postgres.sql`) no Query Tool para criar as tabelas e inserir dados iniciais.

### 2. Configuração do Back-end
1.  Importe o projeto na sua IDE (VS Code, IntelliJ ou Eclipse) como um projeto Maven.
2.  Verifique o arquivo `src/main/resources/application.properties` e ajuste as credenciais do seu PostgreSQL:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/func_manager
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    ```
3.  Execute a classe `GerenciadorApplication.java`.

## 📡 Endpoints da API

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `GET` | `/api/funcionarios` | Lista todos os funcionários |
| `POST` | `/api/funcionarios` | Cadastra um novo funcionário |
| `GET` | `/api/cargos` | Lista todos os cargos |
| `GET` | `/api/departamentos` | Lista todos os departamentos |

## 📝 Licença

Este projeto foi desenvolvido para fins de estudo e organização de fluxos de RH. Sinta-se à vontade para contribuir!

---
Desenvolvido Taila Cristina