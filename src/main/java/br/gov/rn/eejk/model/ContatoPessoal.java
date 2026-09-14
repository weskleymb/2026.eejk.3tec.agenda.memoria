package br.gov.rn.eejk.model; // Define que esta classe pertence à camada de modelo

import jakarta.persistence.Column; // Importa a anotação usada para configurar a coluna favorito
import jakarta.persistence.DiscriminatorValue; // Importa a anotação que identifica este tipo na herança SINGLE_TABLE
import jakarta.persistence.Entity; // Importa a anotação que transforma a classe em entidade JPA

@Entity // Informa ao JPA que contatos pessoais devem ser persistidos
@DiscriminatorValue("PESSOAL") // Grava PESSOAL na coluna tipo para registros desta classe
public class ContatoPessoal extends Contato implements Favoritavel { // Reaproveita os dados de Contato e mantém o comportamento Favoritavel

    @Column(nullable = false) // Garante que o banco sempre saiba se o contato é favorito ou não
    private boolean favorito; // Guarda o estado de favorito do contato pessoal

    protected ContatoPessoal() { // Construtor vazio usado pelo JPA ao reconstruir o objeto a partir do banco
    }

    public ContatoPessoal(String nome, String telefone, boolean favorito) { // Construtor usado pela aplicação ao cadastrar um contato pessoal
        super(nome, telefone); // Envia nome e telefone para a classe mãe
        this.favorito = favorito; // Guarda a escolha inicial de favorito
    }

    @Override // Indica que o método implementa o contrato definido em Favoritavel
    public void favoritar() { // Marca o contato como favorito
        this.favorito = true; // Altera o estado para verdadeiro
    }

    @Override // Indica que o método implementa o contrato definido em Favoritavel
    public void desfavoritar() { // Remove o contato da lista de favoritos
        this.favorito = false; // Altera o estado para falso
    }

    @Override // Indica que o método implementa o contrato definido em Favoritavel
    public boolean isFavorito() { // Permite consultar o estado de favorito
        return favorito; // Retorna verdadeiro ou falso
    }

    @Override // Implementa o método abstrato herdado de Contato
    public TipoContato getTipo() { // Informa o tipo específico deste objeto
        return TipoContato.PESSOAL; // Retorna o tipo PESSOAL
    }
}
