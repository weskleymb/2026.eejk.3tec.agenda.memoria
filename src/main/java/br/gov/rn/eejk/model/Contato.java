package br.gov.rn.eejk.model; // Define que esta classe pertence à camada de modelo da aplicação

import jakarta.persistence.Column; // Importa a anotação usada para configurar colunas do banco
import jakarta.persistence.DiscriminatorColumn; // Importa a anotação que cria a coluna responsável por diferenciar os tipos de contato
import jakarta.persistence.Entity; // Importa a anotação que transforma a classe em entidade JPA
import jakarta.persistence.GeneratedValue; // Importa a anotação que permite gerar o identificador automaticamente
import jakarta.persistence.GenerationType; // Importa as estratégias disponíveis para geração do identificador
import jakarta.persistence.Id; // Importa a anotação que identifica a chave primária
import jakarta.persistence.Inheritance; // Importa a anotação usada para configurar herança entre entidades
import jakarta.persistence.InheritanceType; // Importa as estratégias de herança disponíveis no JPA
import jakarta.persistence.Table; // Importa a anotação usada para definir o nome da tabela

@Entity // Informa ao JPA que esta classe faz parte do modelo persistente
@Table(name = "contatos") // Define contatos como a tabela que armazenará toda a hierarquia de contatos
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // Guarda contatos pessoais e profissionais em uma única tabela
@DiscriminatorColumn(name = "tipo") // Cria a coluna tipo para o Hibernate saber qual classe representa cada registro
public abstract class Contato { // Mantém Contato como classe abstrata para concentrar os dados comuns

    @Id // Define id como chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Deixa o SQLite gerar um identificador numérico automaticamente
    private Long id; // Guarda o identificador único de cada contato

    @Column(nullable = false, length = 120) // Torna o nome obrigatório e limita seu tamanho no banco
    private String nome; // Guarda o nome do contato

    @Column(nullable = false, length = 30) // Torna o telefone obrigatório e limita seu tamanho no banco
    private String telefone; // Guarda o telefone do contato

    protected Contato() { // Oferece o construtor vazio exigido pelo JPA para recriar objetos vindos do banco
    }

    protected Contato(String nome, String telefone) { // Permite que as classes filhas inicializem os dados comuns
        this.nome = nome; // Guarda o nome recebido no objeto
        this.telefone = telefone; // Guarda o telefone recebido no objeto
    }

    public Long getId() { // Permite consultar o identificador sem expor diretamente o atributo
        return id; // Retorna o identificador do contato
    }

    public String getNome() { // Permite consultar o nome respeitando o encapsulamento
        return nome; // Retorna o nome do contato
    }

    public void setNome(String nome) { // Permite atualizar o nome de forma controlada
        this.nome = nome; // Substitui o nome atual pelo novo valor
    }

    public String getTelefone() { // Permite consultar o telefone respeitando o encapsulamento
        return telefone; // Retorna o telefone do contato
    }

    public void setTelefone(String telefone) { // Permite atualizar o telefone de forma controlada
        this.telefone = telefone; // Substitui o telefone atual pelo novo valor
    }

    public abstract TipoContato getTipo(); // Obriga cada classe filha a informar se é pessoal ou profissional
}
