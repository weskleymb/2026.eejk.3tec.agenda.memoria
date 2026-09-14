package br.gov.rn.eejk.controller; // Define que esta classe pertence à camada controller

import org.springframework.stereotype.Controller; // Importa a anotação usada em controllers que retornam páginas Thymeleaf
import org.springframework.web.bind.annotation.GetMapping; // Importa a anotação usada para responder requisições GET

@Controller // Registra a classe como responsável pela navegação da tela de autenticação
public class AuthController { // Controla páginas relacionadas ao acesso do usuário

    @GetMapping("/login") // Mapeia requisições GET feitas para /login
    public String login() { // Entrega a página personalizada de autenticação
        return "login"; // Solicita ao Thymeleaf o arquivo templates/login.html
    }

    @GetMapping("/") // Mapeia o endereço inicial da aplicação
    public String inicio() { // Define para onde o usuário autenticado será encaminhado
        return "redirect:/contatos"; // Redireciona a raiz para a listagem principal da agenda
    }
}
