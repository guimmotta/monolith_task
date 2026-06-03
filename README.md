# CadastroClientes

Projeto Java Web desenvolvido com **JSF**, **PrimeFaces**, **JPA/Hibernate**, **PostgreSQL** e deploy em **WildFly**.

A aplicação permite realizar o cadastro de clientes, aplicando uma arquitetura em camadas com separação entre tela, controller, service, repository e entidade.

---

## Tecnologias utilizadas

- Java 17
- JSF
- PrimeFaces
- JPA / Hibernate
- PostgreSQL
- WildFly
- Maven
- XHTML

---

## Funcionalidades

- Cadastro de clientes
- Listagem de clientes cadastrados
- Validação de dados
- Persistência no banco PostgreSQL
- Arquitetura em camadas

---

## Arquitetura do projeto

```txt
src/
 └── main/
     ├── java/
     │   └── br/com/cadastroclientes/
     │       ├── controller/
     │       ├── entity/
     │       ├── repository/
     │       └── service/
     │
     ├── resources/
     │   └── META-INF/
     │       └── persistence.xml
     │
     └── webapp/
         ├── index.xhtml
         ├── cliente/
         │   └── list.xhtml
         └── WEB-INF/
             ├── web.xml
             └── jboss-web.xml
