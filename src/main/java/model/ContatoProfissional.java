// Define que esta classe pertence ao pacote model
package model;

/**
 * Classe ContatoProfissional.
 *
 * Representa contatos ligados ao trabalho, empresa ou ambiente
 * profissional. Herda de Contato (nome e telefone), mas de forma
 * proposital e didática NÃO implementa Favoritavel, mostrando que
 * nem toda classe filha precisa ter os mesmos comportamentos extras.
 */
// "extends Contato" é herança: ContatoProfissional aproveita nome, telefone e métodos já prontos em Contato
// Esta classe NÃO implementa Favoritavel de propósito, mostrando que nem toda classe filha precisa dos mesmos "extras"
// Cria a classe ContatoProfissional
public class ContatoProfissional extends Contato {

    // Atributo próprio desta classe, guarda o nome da empresa do contato
    private String empresa;

    // Construtor do ContatoProfissional
    public ContatoProfissional(String nome, String telefone, String empresa) {
        // Chama o construtor da classe mãe (Contato) para preencher nome e telefone
        super(nome, telefone);
        // Guarda o nome da empresa recebido no atributo empresa
        this.empresa = empresa;
    }

    // Método getter para ler a empresa sem acessar o atributo diretamente
    public String getEmpresa() {
        // Devolve o valor guardado no atributo empresa
        return empresa;
    }

    // Avisa que este método está sobrescrevendo o método abstrato getTipo() da classe mãe
    @Override
    // Implementa a obrigação criada pela classe abstrata Contato
    public String getTipo() {
        // Diz que este tipo de contato é "Profissional"
        return "Profissional";
    }

    // Avisa que este método está sobrescrevendo o toString() da classe mãe
    @Override
    // Define como o ContatoProfissional aparece quando impresso
    public String toString() {
        // Usa o toString() da classe mãe e acrescenta a empresa no final
        return super.toString() + " - " + empresa;
    }
}
