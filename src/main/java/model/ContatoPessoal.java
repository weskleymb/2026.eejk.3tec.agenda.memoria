// Define que esta classe pertence ao pacote model
package model;

/**
 * Classe ContatoPessoal.
 *
 * Representa contatos comuns da agenda, como amigos, familiares
 * ou colegas próximos. Herda de Contato (nome e telefone) e
 * implementa Favoritavel, pois faz sentido marcar este tipo de
 * contato como favorito.
 */
// "extends Contato" é herança: ContatoPessoal aproveita tudo que já existe em Contato
// "implements Favoritavel" obriga esta classe a cumprir o contrato de ter favoritar() e isFavorito()
// Cria a classe ContatoPessoal
public class ContatoPessoal extends Contato implements Favoritavel {

    // Atributo que guarda se este contato está marcado como favorito (true ou false)
    private boolean favorito;

    // Construtor específico do ContatoPessoal
    public ContatoPessoal(String nome, String telefone, boolean favorito) {
        // Chama o construtor da classe mãe (Contato) para preencher nome e telefone
        super(nome, telefone);
        // Guarda se o contato começa favoritado ou não
        this.favorito = favorito;
    }

    // Avisa que este método está sobrescrevendo o método abstrato getTipo() da classe mãe
    @Override
    // Implementa a obrigação criada pela classe abstrata Contato
    public String getTipo() {
        // Diz que este tipo de contato é "Pessoal"
        return "Pessoal";
    }

    // Avisa que este método está cumprindo o contrato da interface Favoritavel
    @Override
    // Implementa o método favoritar() prometido pela interface
    public void favoritar() {
        // Muda o atributo favorito para true, marcando o contato como favorito
        this.favorito = true;
    }

    // Avisa que este método está cumprindo o contrato da interface Favoritavel
    @Override
    // Implementa o método isFavorito() prometido pela interface
    public boolean isFavorito() {
        // Devolve se o contato está favoritado (true) ou não (false)
        return favorito;
    }

    // Avisa que este método está sobrescrevendo o toString() da classe mãe
    @Override
    // Define como o ContatoPessoal aparece quando impresso
    public String toString() {
        // Se for favorito, adiciona uma estrela no texto; senão, deixa vazio
        String estrela = favorito ? " ★" : "";
        // Usa o toString() da classe mãe e acrescenta a estrela no final
        return super.toString() + estrela;
    }
}
