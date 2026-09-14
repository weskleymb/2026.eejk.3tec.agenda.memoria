# Agenda EETIJK — Spring Boot + JPA + SQLite

Evolução didática do projeto **Agenda em Memória** da disciplina Desenvolvimento de Sistemas.

A versão original trabalhava POO e `ArrayList`. Esta branch transforma o mesmo domínio em uma aplicação web organizada em camadas, com persistência e autenticação.

## Tecnologias

- Java 17
- Spring Boot 4.1.1
- Spring MVC
- Spring Data JPA
- Hibernate ORM
- SQLite
- Thymeleaf
- Spring Security
- BCrypt
- Maven

## Camadas

```text
controller → service → repository → SQLite
     ↓          ↓
    DTO       model
     ↓
 Thymeleaf
```

## Estrutura

```text
src/main/java/br/gov/rn/eejk
├── AgendaApplication.java
├── config
│   ├── DataInitializer.java
│   └── SecurityConfig.java
├── controller
│   ├── AuthController.java
│   └── ContatoController.java
├── dto
│   └── ContatoDTO.java
├── model
│   ├── Contato.java
│   ├── ContatoPessoal.java
│   ├── ContatoProfissional.java
│   ├── Favoritavel.java
│   ├── TipoContato.java
│   └── Usuario.java
├── repository
│   ├── ContatoRepository.java
│   └── UsuarioRepository.java
└── service
    ├── ContatoService.java
    └── CustomUserDetailsService.java
```

## Funcionalidades

- autenticação com usuário armazenado no SQLite;
- senha protegida com BCrypt;
- cadastro de contato pessoal;
- cadastro de contato profissional;
- listagem de contatos;
- busca por nome;
- atualização de contatos;
- exclusão de contatos;
- favoritar/desfavoritar contatos pessoais;
- interface web com Thymeleaf;
- persistência em arquivo SQLite (`agenda.db`).

## Usuário inicial

Na primeira execução é criado um usuário administrador caso ele ainda não exista.

```text
Usuário: admin
Senha: Admin@123
```

A senha acima é somente o padrão didático. Para alterá-la sem modificar o código, defina as variáveis de ambiente:

```text
AGENDA_ADMIN_USERNAME
AGENDA_ADMIN_PASSWORD
```

A senha gravada no banco nunca é armazenada em texto puro: ela é codificada com BCrypt.

## Executar

```bash
mvn clean spring-boot:run
```

Depois acesse:

```text
http://localhost:8080
```

## SQLite

O banco é criado no arquivo:

```text
agenda.db
```

O arquivo está no `.gitignore`, portanto os dados locais de cada estudante não são enviados ao GitHub.

## Observação didática

Não foram adicionados testes automatizados nesta versão, conforme o recorte pedagógico definido para a disciplina.
