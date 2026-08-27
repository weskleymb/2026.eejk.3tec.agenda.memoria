// Define que esta classe pertence ao pacote app
package app;

// Importa o Scanner, ferramenta que permite ler o que o usuário digita no teclado
import java.util.Scanner;

// Importa a classe Agenda, que guarda e organiza os contatos
import model.Agenda;
// Importa a classe abstrata Contato, usada aqui de forma genérica
import model.Contato;
// Importa a classe ContatoPessoal, um tipo específico de contato
import model.ContatoPessoal;
// Importa a classe ContatoProfissional, outro tipo específico de contato
import model.ContatoProfissional;

/**
 * Classe App.
 *
 * Classe de entrada do sistema (contém o método main). É responsável
 * por criar o objeto Agenda, exibir o menu de opções, ler os dados
 * digitados pelo usuário através do Scanner, chamar os métodos da
 * Agenda de acordo com a opção escolhida e manter o programa
 * rodando até o usuário decidir sair.
 */
// Esta é a classe principal do programa: é ela que o Java executa primeiro
// Cria a classe App
public class App {

    // Cria um Scanner fixo (static) para ler tudo que o usuário digitar
    private static final Scanner scanner = new Scanner(System.in);
    // Cria a agenda fixa (static) que vai guardar os contatos durante a execução
    private static final Agenda agenda = new Agenda();

    // Método main: ponto de entrada do programa, onde tudo começa
    public static void main(String[] args) {
        // Variável que vai guardar a opção escolhida pelo usuário no menu
        int opcao;

        // Início de um laço "faça...enquanto", que repete o menu até o usuário sair
        do {
            // Chama o método que mostra as opções na tela
            exibirMenu();
            // Chama o método que lê a opção digitada pelo usuário
            opcao = lerOpcao();

            // Verifica qual opção foi escolhida e decide o que fazer
            switch (opcao) {
                // Se opção for 1, chama o método de cadastrar contato pessoal
                case 1 -> cadastrarContatoPessoal();
                // Se opção for 2, chama o método de cadastrar contato profissional
                case 2 -> cadastrarContatoProfissional();
                // Se opção for 3, pede à agenda para listar todos os contatos
                case 3 -> agenda.listar();
                // Se opção for 4, chama o método de buscar contato por nome
                case 4 -> buscarContato();
                // Se opção for 5, chama o método de remover contato
                case 5 -> removerContato();
                // Se opção for 6, chama o método de atualizar telefone
                case 6 -> atualizarTelefone();
                // Se opção for 7, pede à agenda para listar só os favoritos
                case 7 -> agenda.listarFavoritos();
                // Se opção for 0, apenas mostra mensagem de despedida
                case 0 -> System.out.println("Saindo... Até logo!");
                // Se digitou algo fora do menu, avisa o erro
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

            // Imprime uma linha em branco para separar visualmente cada rodada do menu
            System.out.println();
        // Repete o laço enquanto o usuário não escolher a opção 0 (sair)
        } while (opcao != 0);

        // Fecha o Scanner, liberando o recurso de leitura do teclado
        scanner.close();
    }

    // Método responsável apenas por mostrar as opções do menu
    private static void exibirMenu() {
        // Imprime o título do menu
        System.out.println("===== AGENDA =====");
        // Mostra a opção 1
        System.out.println("1 - Novo contato pessoal");
        // Mostra a opção 2
        System.out.println("2 - Novo contato profissional");
        // Mostra a opção 3
        System.out.println("3 - Listar contatos");
        // Mostra a opção 4
        System.out.println("4 - Buscar contato por nome");
        // Mostra a opção 5
        System.out.println("5 - Remover contato");
        // Mostra a opção 6
        System.out.println("6 - Atualizar telefone");
        // Mostra a opção 7
        System.out.println("7 - Listar favoritos");
        // Mostra a opção de sair
        System.out.println("0 - Sair");
        // Pede ao usuário para digitar uma opção, sem pular linha
        System.out.print("Escolha uma opção: ");
    }

    // Método que lê e converte a opção digitada pelo usuário
    private static int lerOpcao() {
        // Lê a linha inteira digitada pelo usuário como texto
        String entrada = scanner.nextLine();
        // Tenta executar o bloco a seguir, prevendo que pode dar erro
        try {
            // Remove espaços extras e converte o texto para número inteiro
            return Integer.parseInt(entrada.trim());
        // Se o texto digitado não for um número válido, cai aqui
        } catch (NumberFormatException e) {
            // Devolve -1 para cair no "default" do switch e avisar opção inválida
            return -1;
        }
    }

    // Método que cadastra um novo contato do tipo pessoal
    private static void cadastrarContatoPessoal() {
        // Pede o nome do contato
        System.out.print("Nome: ");
        // Lê o nome digitado pelo usuário
        String nome = scanner.nextLine();

        // Pede o telefone do contato
        System.out.print("Telefone: ");
        // Lê o telefone digitado pelo usuário
        String telefone = scanner.nextLine();

        // Pergunta se o contato deve ser marcado como favorito
        System.out.print("Deseja favoritar este contato? (s/n): ");
        // Lê a resposta, remove espaços e deixa tudo em minúsculo
        String resposta = scanner.nextLine().trim().toLowerCase();
        // Considera favorito apenas se a resposta for exatamente "s"
        boolean favorito = resposta.equals("s");

        // Cria um novo objeto ContatoPessoal com os dados informados
        Contato contato = new ContatoPessoal(nome, telefone, favorito);
        // Adiciona o novo contato dentro da agenda
        agenda.adicionar(contato);

        // Confirma para o usuário que o cadastro deu certo
        System.out.println("Contato pessoal cadastrado com sucesso!");
    }

    // Método que cadastra um novo contato do tipo profissional
    private static void cadastrarContatoProfissional() {
        // Pede o nome do contato
        System.out.print("Nome: ");
        // Lê o nome digitado pelo usuário
        String nome = scanner.nextLine();

        // Pede o telefone do contato
        System.out.print("Telefone: ");
        // Lê o telefone digitado pelo usuário
        String telefone = scanner.nextLine();

        // Pede o nome da empresa do contato
        System.out.print("Empresa: ");
        // Lê o nome da empresa digitado pelo usuário
        String empresa = scanner.nextLine();

        // Cria um novo objeto ContatoProfissional com os dados informados
        Contato contato = new ContatoProfissional(nome, telefone, empresa);
        // Adiciona o novo contato dentro da agenda
        agenda.adicionar(contato);

        // Confirma para o usuário que o cadastro deu certo
        System.out.println("Contato profissional cadastrado com sucesso!");
    }

    // Método que busca um contato existente pelo nome
    private static void buscarContato() {
        // Pede o nome do contato que será buscado
        System.out.print("Nome do contato a buscar: ");
        // Lê o nome digitado pelo usuário
        String nome = scanner.nextLine();

        // Pede à agenda para procurar um contato com esse nome
        Contato encontrado = agenda.buscarPorNome(nome);
        // Verifica se a busca encontrou algum contato
        if (encontrado != null) {
            // Mostra os dados do contato encontrado
            System.out.println("Contato encontrado: " + encontrado);
        // Caso a busca não tenha encontrado nada
        } else {
            // Avisa que não existe contato com esse nome
            System.out.println("Contato não encontrado.");
        }
    }

    // Método que remove um contato existente pelo nome
    private static void removerContato() {
        // Pede o nome do contato que será removido
        System.out.print("Nome do contato a remover: ");
        // Lê o nome digitado pelo usuário
        String nome = scanner.nextLine();

        // Pede à agenda para remover o contato com esse nome
        boolean removido = agenda.remover(nome);
        // Verifica se a remoção deu certo
        if (removido) {
            // Confirma que o contato foi removido
            System.out.println("Contato removido com sucesso.");
        // Caso a remoção não tenha encontrado o contato
        } else {
            // Avisa que não existe contato com esse nome
            System.out.println("Contato não encontrado.");
        }
    }

    // Método que atualiza o telefone de um contato já cadastrado
    private static void atualizarTelefone() {
        // Pede o nome do contato que terá o telefone atualizado
        System.out.print("Nome do contato: ");
        // Lê o nome digitado pelo usuário
        String nome = scanner.nextLine();

        // Pede o novo telefone que será cadastrado
        System.out.print("Novo telefone: ");
        // Lê o novo telefone digitado pelo usuário
        String novoTelefone = scanner.nextLine();

        // Pede à agenda para atualizar o telefone desse contato
        boolean atualizado = agenda.atualizarTelefone(nome, novoTelefone);
        // Verifica se a atualização deu certo
        if (atualizado) {
            // Confirma que o telefone foi atualizado
            System.out.println("Telefone atualizado com sucesso.");
        // Caso a atualização não tenha encontrado o contato
        } else {
            // Avisa que não existe contato com esse nome
            System.out.println("Contato não encontrado.");
        }
    }
}
