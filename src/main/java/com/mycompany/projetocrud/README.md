# Projeto CRUD Java + JDBC + Docker 🚀

Este projeto é uma aplicação Java Maven desenvolvida para demonstrar as operações fundamentais de um banco de dados (CRUD) em um ambiente containerizado com Docker.

## ️ Tecnologias Utilizadas

* **Java 17**: Linguagem principal.
* **Maven**: Gerenciamento de dependências e build.
* **MySQL 8.0**: Banco de dados relacional (executado via Docker).
* **JDBC**: Driver de conectividade `mysql-connector-j`.

##  Configuração do Banco de Dados (Docker)

Para rodar este projeto, você precisa ter o Docker instalado. Utilize o comando abaixo para subir a instância do MySQL:

```bash
docker run --name mysql-crud -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 -d mysql:latest
