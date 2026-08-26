package br.gov.rn.eejk.model; // Define que esta classe pertence ao pacote model

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_CONTATOS")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Contato { // Cria uma classe abstrata chamada Contato

    @Id 
    @Column(name = "CON_ID") // Define que o id será uma coluna na tabela
    @GeneratedValue(strategy = GenerationType.AUTO) // Define que o id será gerado automaticamente
    private Integer id; // Atributo privado para guardar o id do contato
    
    @Column(name = "CON_NOME", nullable = false) // Define que o nome será uma coluna na tabela e não pode ser nulo
    private String nome; // Atributo privado para guardar o nome do contato
    
    @Column(name = "CON_TELEFONE", nullable = false) // Define que o telefone será uma coluna na tabela e não pode ser nulo
    private String telefone; // Atributo privado para guardar o telefone do contato

    public Contato() {} // Construtor padrão da classe Contato

    public Contato(String nome, String telefone) { // Construtor da classe Contato
        this.nome = nome; // Guarda o nome recebido no atributo nome
        this.telefone = telefone; // Guarda o telefone recebido no atributo telefone
    }

    public Integer getId() { // Método para acessar o id do contato
        return this.id; // Retorna o id do contato
    }

    public void setId(Integer id) { // Método para alterar o id do contato
        this.id = id; // Atualiza o id do contato
    }

    public String getNome() { // Método para acessar o nome do contato
        return this.nome; // Retorna o nome do contato
    }

    public String getTelefone() { // Método para acessar o telefone do contato
        return this.telefone; // Retorna o telefone do contato
    }

    public void setTelefone(String telefone) { // Método para alterar o telefone do contato
        this.telefone = telefone; // Atualiza o telefone do contato
    }

    public abstract String getTipo(); // Método abstrato que obriga as classes filhas a informarem o tipo

    @Override // Indica que estamos sobrescrevendo o método toString
    public String toString() { // Método que define como o contato será exibido
        return "Tipo: " + getTipo() // Exibe o tipo do contato
                + " | Nome: " + nome // Exibe o nome do contato
                + " | Telefone: " + telefone; // Exibe o telefone do contato
    }
}