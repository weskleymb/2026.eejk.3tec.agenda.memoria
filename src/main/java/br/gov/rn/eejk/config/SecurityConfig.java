package br.gov.rn.eejk.config; // Define que esta classe pertence ao pacote de configurações

import br.gov.rn.eejk.service.CustomUserDetailsService; // Importa o serviço que carrega usuários do SQLite
import org.springframework.context.annotation.Bean; // Importa a anotação usada para registrar objetos gerenciados pelo Spring
import org.springframework.context.annotation.Configuration; // Importa a anotação que identifica uma classe de configuração
import org.springframework.security.authentication.dao.DaoAuthenticationProvider; // Importa o provedor que autentica usuários com UserDetailsService e PasswordEncoder
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // Importa o objeto usado para configurar as regras de segurança HTTP
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Importa o algoritmo BCrypt solicitado para proteger as senhas
import org.springframework.security.crypto.password.PasswordEncoder; // Importa o contrato de codificação de senhas
import org.springframework.security.web.SecurityFilterChain; // Importa a cadeia de filtros responsável pela segurança das requisições

@Configuration // Informa ao Spring que esta classe fornece configurações para a aplicação
public class SecurityConfig { // Centraliza as regras de autenticação e autorização

    @Bean // Registra o codificador para que possa ser injetado em outros componentes
    PasswordEncoder passwordEncoder() { // Cria o componente responsável por codificar e comparar senhas
        return new BCryptPasswordEncoder(); // Usa BCrypt para que as senhas não sejam armazenadas em texto puro
    }

    @Bean // Registra o provedor que liga a autenticação ao banco de dados
    DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService userDetailsService, PasswordEncoder passwordEncoder) { // Recebe o serviço de usuários e o BCrypt por injeção
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService); // Cria o provedor usando nosso serviço que consulta a tabela usuarios
        provider.setPasswordEncoder(passwordEncoder); // Informa que as senhas devem ser verificadas com BCrypt
        return provider; // Devolve o provedor pronto para o Spring Security
    }

    @Bean // Registra a cadeia principal de segurança web
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // Configura quais páginas são públicas e como o login funciona
        http // Inicia a configuração fluente do Spring Security
            .authorizeHttpRequests(auth -> auth // Define as regras de autorização por endereço
                .requestMatchers("/login", "/css/**").permitAll() // Permite acesso à tela de login e ao CSS sem autenticação
                .anyRequest().authenticated() // Exige login para qualquer outra página da Agenda
            )
            .formLogin(form -> form // Configura autenticação baseada em formulário HTML
                .loginPage("/login") // Usa nossa própria página Thymeleaf de login
                .defaultSuccessUrl("/contatos", true) // Envia o usuário autenticado diretamente para a agenda
                .permitAll() // Garante que todos possam acessar os endpoints necessários ao processo de login
            )
            .logout(logout -> logout // Configura a operação de saída da aplicação
                .logoutSuccessUrl("/login?logout") // Após sair, volta para a tela de login com uma mensagem visual
            );

        return http.build(); // Finaliza a configuração e entrega a cadeia de filtros ao Spring
    }
}
