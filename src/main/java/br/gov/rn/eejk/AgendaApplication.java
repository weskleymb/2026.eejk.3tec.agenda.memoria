package br.gov.rn.eejk; // Define o pacote raiz para que o Spring encontre as demais camadas abaixo dele

import org.springframework.boot.SpringApplication; // Importa a classe que inicializa uma aplicação Spring Boot
import org.springframework.boot.autoconfigure.SpringBootApplication; // Importa a anotação principal do Spring Boot

@SpringBootApplication // Ativa configuração automática, escaneamento de componentes e configuração do projeto
public class AgendaApplication { // Declara a classe principal da aplicação web

    public static void main(String[] args) { // Define o ponto de entrada executado pelo Java
        SpringApplication.run(AgendaApplication.class, args); // Inicializa o Spring, o servidor web e todos os componentes da aplicação
    }
}
