// Define que esta classe pertence ao pacote model
package model;

// Importa o ArrayList, uma "lista dinâmica" que cresce e diminui conforme itens são adicionados/removidos
import java.util.ArrayList;

/**
 * Classe Agenda.
 *
 * Funciona como um repository: é responsável por guardar e
 * manipular os contatos cadastrados (adicionar, listar, buscar,
 * remover, atualizar e filtrar favoritos). Usa um ArrayList<Contato>,
 * o que permite guardar tanto ContatoPessoal quanto ContatoProfissional
 * na mesma lista graças ao polimorfismo. Os dados existem apenas em
 * memória: ao fechar o programa, são perdidos.
 */
// Esta classe funciona como um repository: é ela quem guarda e organiza os dados dos contatos em memória
// Cria a classe Agenda
public class Agenda {

    // Lista que guarda objetos Contato (pode ser ContatoPessoal ou ContatoProfissional, por causa do polimorfismo)
    private ArrayList<Contato> contatos;

    // Construtor: roda quando um novo objeto Agenda é criado
    public Agenda() {
        // Cria a lista de contatos vazia, pronta para receber itens
        this.contatos = new ArrayList<>();
    }

    // Método para adicionar um novo contato na agenda
    public void adicionar(Contato contato) {
        // Insere o contato recebido no final da lista
        contatos.add(contato);
    }

    // Método para mostrar todos os contatos cadastrados
    public void listar() {
        // Verifica se a lista está vazia (sem nenhum contato)
        if (contatos.isEmpty()) {
            // Avisa o usuário que não há contatos
            System.out.println("Nenhum contato cadastrado.");
            // Encerra o método aqui, pois não há nada mais para fazer
            return;
        }
        // Percorre cada contato da lista, um de cada vez
        for (Contato c : contatos) {
            // Imprime o contato (chama o toString() dele automaticamente)
            System.out.println(c);
        }
    }

    // Método que procura um contato pelo nome exato
    public Contato buscarPorNome(String nome) {
        // Percorre todos os contatos da lista
        for (Contato c : contatos) {
            // Compara o nome do contato com o nome buscado, ignorando maiúsculas/minúsculas
            if (c.getNome().equalsIgnoreCase(nome)) {
                // Se encontrou, devolve o contato imediatamente
                return c;
            }
        }
        // Se percorreu tudo e não achou, devolve null (nada encontrado)
        return null;
    }

    // Método que remove um contato pelo nome
    public boolean remover(String nome) {
        // Usa o método de busca para localizar o contato pelo nome
        Contato encontrado = buscarPorNome(nome);
        // Verifica se o contato foi realmente encontrado
        if (encontrado != null) {
            // Remove o contato encontrado da lista
            contatos.remove(encontrado);
            // Informa que a remoção deu certo
            return true;
        }
        // Informa que não encontrou o contato, então nada foi removido
        return false;
    }

    // Método que troca o telefone de um contato já cadastrado
    public boolean atualizarTelefone(String nome, String novoTelefone) {
        // Busca o contato pelo nome informado
        Contato encontrado = buscarPorNome(nome);
        // Verifica se o contato existe na agenda
        if (encontrado != null) {
            // Usa o setter (encapsulamento) para atualizar o telefone com segurança
            encontrado.setTelefone(novoTelefone);
            // Informa que a atualização deu certo
            return true;
        }
        // Informa que não encontrou o contato, então nada foi atualizado
        return false;
    }

    // Método que mostra apenas os contatos pessoais marcados como favoritos
    public void listarFavoritos() {
        // Variável que controla se pelo menos um favorito foi encontrado
        boolean encontrouAlgum = false;

        // Percorre todos os contatos da agenda
        for (Contato c : contatos) {
            // Verifica se o contato atual é do tipo ContatoPessoal
            if (c instanceof ContatoPessoal) {
                // Converte o contato genérico para ContatoPessoal (downcasting)
                ContatoPessoal pessoal = (ContatoPessoal) c;
                // Verifica se este contato pessoal está marcado como favorito
                if (pessoal.isFavorito()) {
                    // Imprime o contato favorito na tela
                    System.out.println(pessoal);
                    // Marca que pelo menos um favorito já foi encontrado
                    encontrouAlgum = true;
                }
            }
        }

        // Se nenhum favorito foi encontrado durante o percurso
        if (!encontrouAlgum) {
            // Avisa o usuário que não há favoritos
            System.out.println("Nenhum contato favorito encontrado.");
        }
    }

    // Método que informa quantos contatos existem ao todo
    public int totalContatos() {
        // Devolve o tamanho atual da lista de contatos
        return contatos.size();
    }
}
