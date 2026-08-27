# Agenda em Memória

Projeto 01 - Agenda em Memória.

Aplicação Java (console) para cadastrar, listar, buscar, atualizar, remover e favoritar contatos, usando armazenamento em memória (`ArrayList`). O build é gerenciado via Maven.

Projeto didático, criado para exercitar conceitos de Programação Orientada a Objetos (POO), como classe, objeto, atributo, método, encapsulamento, herança, classe abstrata, interface e repository.

## Funcionalidades

- Cadastrar contato pessoal (com opção de marcar como favorito)
- Cadastrar contato profissional (com empresa)
- Listar todos os contatos
- Buscar contato por nome
- Remover contato
- Atualizar telefone de um contato
- Listar apenas os contatos pessoais favoritos

## Estrutura do projeto

```
src/main/java/
├── app/
│   └── App.java                  # Classe principal (menu e interação com o usuário)
└── model/
    ├── Contato.java               # Classe abstrata base para os contatos
    ├── ContatoPessoal.java        # Contato pessoal (implementa Favoritavel)
    ├── ContatoProfissional.java   # Contato profissional (com atributo empresa)
    ├── Favoritavel.java           # Interface com o contrato de favoritar
    └── Agenda.java                # Repository: guarda e manipula a lista de contatos
```

## Conceitos de POO aplicados

- **Classe abstrata**: `Contato` não pode ser instanciada diretamente, servindo apenas de base para `ContatoPessoal` e `ContatoProfissional`.
- **Herança**: `ContatoPessoal` e `ContatoProfissional` herdam nome e telefone de `Contato`.
- **Interface**: `Favoritavel` define um contrato (`favoritar()` e `isFavorito()`) implementado apenas por `ContatoPessoal`.
- **Polimorfismo**: a `Agenda` guarda `Contato` de forma genérica em um `ArrayList<Contato>`, mas cada objeto se comporta conforme sua classe real.
- **Encapsulamento**: atributos são privados e acessados/alterados por meio de getters e setters.

## Requisitos

- Java 17 ou superior
- Maven 3.8+

## Como executar

Rodar diretamente com o Maven:

```bash
mvn exec:java
```

Ou gerar o `.jar` executável e rodar:

```bash
mvn package
java -jar target/agenda-memoria.jar
```

## Observações

Os dados são armazenados apenas em memória (`ArrayList`): ao encerrar a aplicação, todos os contatos cadastrados são perdidos.
