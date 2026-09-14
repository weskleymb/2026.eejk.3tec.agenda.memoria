package br.gov.rn.eejk.controller; // Define que esta classe pertence à camada controller

import br.gov.rn.eejk.dto.ContatoDTO; // Importa o DTO usado pelos formulários
import br.gov.rn.eejk.model.TipoContato; // Importa os tipos que serão exibidos na seleção do formulário
import br.gov.rn.eejk.service.ContatoService; // Importa a camada responsável pelas regras de negócio
import jakarta.validation.Valid; // Importa a anotação que ativa as validações definidas no DTO
import org.springframework.stereotype.Controller; // Importa a anotação usada em controllers que retornam páginas HTML
import org.springframework.ui.Model; // Importa o objeto usado para enviar dados do controller para o Thymeleaf
import org.springframework.validation.BindingResult; // Importa o objeto que guarda erros encontrados durante a validação do formulário
import org.springframework.web.bind.annotation.GetMapping; // Importa a anotação usada para requisições GET
import org.springframework.web.bind.annotation.ModelAttribute; // Importa a anotação usada para receber objetos preenchidos por formulário
import org.springframework.web.bind.annotation.PathVariable; // Importa a anotação usada para receber valores presentes na URL
import org.springframework.web.bind.annotation.PostMapping; // Importa a anotação usada para requisições POST
import org.springframework.web.bind.annotation.RequestParam; // Importa a anotação usada para receber parâmetros simples da URL
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // Importa o objeto usado para enviar mensagens após um redirecionamento

@Controller // Registra a classe como controller MVC da Agenda
public class ContatoController { // Conecta as páginas Thymeleaf às regras da camada service

    private final ContatoService contatoService; // Guarda o serviço que contém as regras de negócio

    public ContatoController(ContatoService contatoService) { // Recebe o serviço automaticamente por injeção de dependência
        this.contatoService = contatoService; // Guarda a dependência para uso nas ações do controller
    }

    @GetMapping("/contatos") // Mapeia a página principal da agenda
    public String listar(@RequestParam(required = false) String busca, Model model) { // Recebe opcionalmente um texto para filtrar os contatos
        model.addAttribute("contatos", contatoService.listar(busca)); // Envia ao HTML a lista completa ou filtrada
        model.addAttribute("busca", busca == null ? "" : busca); // Devolve o texto pesquisado para permanecer no campo de busca
        return "contatos/lista"; // Renderiza templates/contatos/lista.html
    }

    @GetMapping("/contatos/novo") // Mapeia o endereço usado para abrir o formulário de cadastro
    public String novo(Model model) { // Prepara os dados necessários para um cadastro vazio
        model.addAttribute("contato", new ContatoDTO()); // Envia um DTO vazio para o formulário Thymeleaf
        model.addAttribute("tipos", TipoContato.values()); // Envia os tipos possíveis para a caixa de seleção
        model.addAttribute("edicao", false); // Informa à página que estamos criando um novo registro
        return "contatos/form"; // Renderiza o formulário compartilhado entre cadastro e edição
    }

    @GetMapping("/contatos/{id}/editar") // Mapeia a página de edição de um contato existente
    public String editar(@PathVariable Long id, Model model) { // Recebe o id diretamente da URL
        model.addAttribute("contato", contatoService.prepararEdicao(id)); // Carrega os valores existentes dentro do DTO
        model.addAttribute("tipos", TipoContato.values()); // Disponibiliza os tipos para o formulário
        model.addAttribute("edicao", true); // Informa à página que o registro já existe
        return "contatos/form"; // Reutiliza o mesmo formulário para evitar duplicação de HTML
    }

    @PostMapping("/contatos/salvar") // Recebe os dados enviados pelo formulário
    public String salvar(@Valid @ModelAttribute("contato") ContatoDTO contato, BindingResult result, Model model, RedirectAttributes redirect) { // Valida o DTO antes de chamar a camada de negócio
        if (contato.getTipo() == TipoContato.PROFISSIONAL && (contato.getEmpresa() == null || contato.getEmpresa().isBlank())) { // Aplica a regra de que contatos profissionais precisam informar uma empresa
            result.rejectValue("empresa", "empresa.obrigatoria", "Informe a empresa do contato profissional."); // Registra o erro no campo específico do formulário
        }

        if (result.hasErrors()) { // Verifica se alguma validação falhou
            model.addAttribute("tipos", TipoContato.values()); // Reenvia a lista de tipos porque a página será renderizada novamente
            model.addAttribute("edicao", contato.getId() != null); // Mantém a página no modo correto de cadastro ou edição
            return "contatos/form"; // Volta ao formulário preservando os dados e mostrando os erros
        }

        try { // Inicia o tratamento de possíveis regras de negócio inválidas
            contatoService.salvar(contato); // Solicita ao service o cadastro ou a atualização do registro
            redirect.addFlashAttribute("sucesso", "Contato salvo com sucesso."); // Cria uma mensagem que aparecerá uma única vez após o redirecionamento
            return "redirect:/contatos"; // Volta para a listagem principal
        } catch (IllegalArgumentException e) { // Captura erros esperados da camada de negócio
            model.addAttribute("erro", e.getMessage()); // Envia a mensagem para ser exibida no formulário
            model.addAttribute("tipos", TipoContato.values()); // Reenvia os tipos válidos
            model.addAttribute("edicao", contato.getId() != null); // Mantém o modo correto do formulário
            return "contatos/form"; // Permite ao usuário corrigir os dados sem perder o que digitou
        }
    }

    @PostMapping("/contatos/{id}/favorito") // Mapeia o botão de favoritar ou desfavoritar
    public String alternarFavorito(@PathVariable Long id, RedirectAttributes redirect) { // Recebe o id do contato que será alterado
        try { // Trata de forma amigável uma possível violação da regra de negócio
            contatoService.alternarFavorito(id); // Solicita ao service a inversão do estado atual
            redirect.addFlashAttribute("sucesso", "Favorito atualizado com sucesso."); // Informa o resultado ao usuário
        } catch (IllegalArgumentException e) { // Captura contatos inexistentes ou profissionais
            redirect.addFlashAttribute("erro", e.getMessage()); // Mostra a causa sem gerar uma página técnica de erro
        }
        return "redirect:/contatos"; // Volta para a agenda depois da operação
    }

    @PostMapping("/contatos/{id}/excluir") // Mapeia o botão responsável pela exclusão
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) { // Recebe o identificador do contato selecionado
        try { // Trata registros que eventualmente já tenham sido removidos
            contatoService.excluir(id); // Solicita à camada service que remova o registro do SQLite
            redirect.addFlashAttribute("sucesso", "Contato excluído com sucesso."); // Informa que a exclusão foi concluída
        } catch (IllegalArgumentException e) { // Captura um id que não existe mais
            redirect.addFlashAttribute("erro", e.getMessage()); // Mostra uma mensagem compreensível ao usuário
        }
        return "redirect:/contatos"; // Retorna à lista após a operação
    }
}
