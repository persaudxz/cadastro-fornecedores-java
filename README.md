# Cadastro de Fornecedores Automático

Projeto em Java que consulta dados de CNPJ utilizando a BrasilAPI e armazena as informações em um banco PostgreSQL.

## Tecnologias utilizadas

- Java SE
- HttpClient
- Gson
- JDBC
- PostgreSQL

## Funcionalidades

- Consulta dados de empresa através do CNPJ
- Conversão de JSON para objetos Java
- Armazenamento da empresa no banco de dados
- Armazenamento dos sócios da empresa

## API utilizada

https://brasilapi.com.br

## Banco de dados

PostgreSQL com duas tabelas:

- empresas
- socios
