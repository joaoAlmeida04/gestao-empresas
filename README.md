# Gestão de Empresas

Aplicação web para cadastro de empresas, feita em Java com JSF, PrimeFaces e MySQL.

Projeto desenvolvido durante o curso "JSF e PrimeFaces Essencial", da AlgaWorks.

![Tela inicial com a lista de empresas](docs/tela-inicial.png)

## Funcionalidades

- Cadastro, edição e exclusão de empresas, com confirmação antes de excluir
- Pesquisa pelo início da razão social
- Validação dos campos, incluindo os dígitos do CNPJ
- Campo de ramo de atividade com autocompletar
- Exportação da lista para Excel

## Tecnologias

- Java 8
- JSF 2.2 (Mojarra) e PrimeFaces 6
- CDI (Weld)
- JPA com Hibernate 5.4 e Bean Validation
- MySQL 8
- Maven e Tomcat 9

## Como executar

Você precisa de JDK 8 ou superior, Maven, MySQL 8 e Tomcat 9. O Tomcat 10 não serve, porque usa os pacotes `jakarta.*` e este projeto usa `javax.*`.

1. Crie o banco de dados:

   ```sql
   CREATE DATABASE cursojsfprimefaces;
   ```

2. Defina as variáveis de ambiente para o Tomcat:

   | Variável | Obrigatória | Descrição |
   | --- | --- | --- |
   | `DB_USER` | sim | Usuário do MySQL |
   | `DB_PASSWORD` | sim | Senha do MySQL |
   | `DB_URL` | não | URL JDBC. Padrão: `jdbc:mysql://localhost/cursojsfprimefaces?serverTimezone=UTC` |

   No Eclipse, abra **Run > Run Configurations**, escolha o servidor Tomcat e adicione as variáveis na aba **Environment**.

3. Gere o arquivo WAR:

   ```
   mvn clean package
   ```

4. Copie `target/curso-jsf-e-primefaces-essencial-0.0.1-SNAPSHOT.war` para a pasta `webapps` do Tomcat e inicie o servidor.

5. Acesse <http://localhost:8080/curso-jsf-e-primefaces-essencial-0.0.1-SNAPSHOT/>. Pelo Eclipse, o endereço é <http://localhost:8080/curso-jsf-e-primefaces-essencial/>.

As tabelas são criadas no primeiro acesso. Se o banco estiver vazio, a aplicação também insere ramos de atividade e empresas de exemplo. Os dados cadastrados são mantidos quando o servidor reinicia.

## Estrutura

```
src/main/java/com/algaworks/erp
├── controller   beans das telas e conversores
├── model        entidades JPA
├── repository   consultas ao banco
├── service      regras de negócio e transações
└── util         EntityManager, carga inicial, interceptor de transação e mensagens
```
