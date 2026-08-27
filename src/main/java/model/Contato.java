// Define que esta classe pertence ao pacote model
package model;

/**
 * Classe abstrata Contato.
 *
 * Representa a ideia geral de um contato (nome e telefone).
 * Não pode ser instanciada diretamente: serve apenas de base para
 * as classes filhas ContatoPessoal e ContatoProfissional, que
 * herdam seus atributos e métodos.
 */
// Classe abstrata: serve como "molde base" e não pode ser usada para criar objetos diretamente, só suas classes filhas
// Cria a classe abstrata Contato, que representa a ideia geral de um contato
public abstract class Contato {

    // Atributo que guarda o nome do contato (privado, protegido pelo encapsulamento)
    private String nome;
    // Atributo que guarda o telefone do contato (privado, protegido pelo encapsulamento)
    private String telefone;

    // Construtor: roda quando um novo objeto Contato (ou filho) é criado
    public Contato(String nome, String telefone) {
        // Guarda o nome recebido dentro do atributo nome deste objeto
        this.nome = nome;
        // Guarda o telefone recebido dentro do atributo telefone deste objeto
        this.telefone = telefone;
    }

    // Método getter: permite ler o nome sem acessar o atributo diretamente (encapsulamento)
    public String getNome() {
        // Devolve o valor guardado no atributo nome
        return nome;
    }

    // Método getter: permite ler o telefone sem acessar o atributo diretamente
    public String getTelefone() {
        // Devolve o valor guardado no atributo telefone
        return telefone;
    }

    // Método setter: permite alterar o telefone de forma controlada
    public void setTelefone(String telefone) {
        // Atualiza o atributo telefone com o novo valor recebido
        this.telefone = telefone;
    }

    // Método abstrato: não tem corpo aqui, cada classe filha é obrigada a escrever a sua própria versão
    // Obriga as classes filhas a dizer se são "Pessoal" ou "Profissional"
    public abstract String getTipo();

    // Avisa que este método está sobrescrevendo o toString() padrão da linguagem Java
    @Override
    // Método que define como o objeto vai aparecer quando for impresso
    public String toString() {
        // Monta um texto juntando tipo, nome e telefone
        return "[" + getTipo() + "] " + nome + " - " + telefone;
    }
}
