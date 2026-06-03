# CadastroClientes

Projeto completo com:

- JSF
- PrimeFaces
- Controller/Bean
- Service com regra de negócio
- Repository
- JPA/Hibernate
- PostgreSQL
- Deploy em WildFly como WAR

## Banco de dados

Crie no PostgreSQL um banco chamado exatamente:

```sql
CREATE DATABASE cadastro_db;
```

O arquivo de conexão está em:

```txt
src/main/resources/META-INF/persistence.xml
```

Configuração atual:

```txt
URL: jdbc:postgresql://localhost:5432/cadastro_db
Usuário: postgres
Senha: 301moTTa*
```

Se sua senha for diferente, altere a propriedade `jakarta.persistence.jdbc.password` no `persistence.xml`.

## Gerar WAR

Se você não tem Maven instalado no PATH, use o Maven interno do IntelliJ:

```powershell
cd C:\Users\aguin\Downloads\CadastroClientes
& "C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.2\plugins\maven\lib\maven3\bin\mvn.cmd" clean package
```

O arquivo gerado será:

```txt
target/CadastroClientes.war
```

## WildFly

Inicie o WildFly:

```powershell
$env:JAVA_HOME="C:\Users\aguin\.jdks\openjdk-26.0.1"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
& "C:\Users\aguin\Downloads\wildfly-40.0.0.Final\wildfly-40.0.0.Final\bin\standalone.bat"
```

Depois faça deploy do WAR pelo painel:

```txt
http://localhost:9990
```

Ou copie o WAR para:

```txt
wildfly-40.0.0.Final/standalone/deployments/
```

## URL da aplicação

Depois do deploy, acesse:

```txt
http://localhost:8080/CadastroClientes
```

ou:

```txt
http://localhost:8080/CadastroClientes/cliente/list.xhtml
```
