# Registration System

Um projeto simples de cadastro desenvolvido em Java para aprendizado de Maven e JDBC, demonstrando conceitos fundamentais de programação e integração com banco de dados.

## Descrição do Projeto

Sistema de gerenciamento de registros de pessoas com operações básicas de CRUD (Create, Read, Update, Delete) utilizando PostgreSQL como banco de dados.

## Tecnologias e Fundamentos Utilizados

### **Fundamentos de Java**
- **Programação Orientada a Objetos (POO)**
    - Classes e objetos
    - Encapsulamento (atributos privados com getters/setters)
    - Métodos construtores

- **Manipulação de Exceções**
    - Tratamento de Exceções
    - Uso de try-catch para operações de banco

### **JDBC (Java Database Connectivity)**
- **Conexão com Banco de Dados**
    - Uso de `DriverManager` para estabelecer conexão
    - Configuração via Properties
    - Padrão Factory para gerenciamento de conexões

- **Operações CRUD**
    - **Create**: Inserção de novos registros
    - **Read**: Consulta e listagem de registros
    - **Update**: Atualização de registros existentes
    - **Delete**: Remoção de registros

- **PreparedStatement**
    - Prevenção de SQL Injection
    - Bind de parâmetros de forma segura

### **Maven**
- Gerenciamento de dependências do projeto
- Estrutura padronizada de diretórios

### **Banco de Dados**
- **PostgreSQL** em container Docker
- Tabela `people` com estrutura:
    - `id` (SERIAL PRIMARY KEY)
    - `name` (VARCHAR(100) NOT NULL)
    - `age` (INTEGER NOT NULL)

##  Estrutura do Projeto

### **Classes Principais**

#### `Registration`
- Classe modelo que representa a entidade Person
- Atributos: `id`, `name`, `age`
- Getters e setters para encapsulamento

#### `RegistrationRepository`
- Classe responsável por todas as operações de banco de dados
- Métodos:
    - `include()` - Inserir novo registro
    - `change()` - Atualizar registro existente
    - `delete()` - Remover registro
    - `getList()` - Listar todos os registros
    - `findById()` - Buscar registro por ID

#### `ConnFactory`
- Padrão Factory para gerenciamento de conexões
- Conexão singleton com PostgreSQL
- Configuração centralizada de parâmetros de conexão

#### `RegistrationSystem`
- Classe principal com método `main`
- Demonstração do uso do repositório

## Configuração do Banco de Dados

O projeto utiliza Docker Compose para configurar automaticamente o PostgreSQL:

```yaml
services:
  maven-db-pg:
    container_name: maven-db
    image: 'bitnami/postgresql:latest'
    environment:
      - POSTGRESQL_USERNAME=dev
      - POSTGRESQL_PASSWORD=dev
      - POSTGRESQL_DATABASE=dev
    ports:
      - '5432:5432'
```

### **Script de Inicialização**
```sql
CREATE TABLE IF NOT EXISTS public.people (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INTEGER NOT NULL
);
```

## Funcionalidades

-  Cadastrar nova pessoa
-  Listar todas as pessoas cadastradas
-  Buscar pessoa por ID
-  Atualizar dados de pessoa
-  Excluir pessoa do sistema

## Objetivos de Aprendizado

Este projeto demonstra:

1. **Integração Java com Banco de Dados**
2. **Uso de Maven para gerenciamento de projeto**
3. **Padrões de projeto (Factory)**
4. **Boas práticas de programação Java**
5. **Containerização com Docker**
6. **Operações básicas de persistência de dados**

## Como Executar

1. Inicie o container do PostgreSQL:
   ```bash
   docker-compose up -d
   ```

2. Execute a classe `RegistrationSystem` para testar as funcionalidades

3. Use os métodos comentados no main para testar diferentes operações

Este projeto serve como base sólida para entender conceitos fundamentais de desenvolvimento Java com banco de dados e prepara para projetos mais complexos no futuro.