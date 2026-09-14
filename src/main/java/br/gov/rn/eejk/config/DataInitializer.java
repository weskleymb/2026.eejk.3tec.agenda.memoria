package br.gov.rn.eejk.config; // Define que esta classe pertence ao pacote de configurações

import br.gov.rn.eejk.model.Usuario; // Importa a entidade que representa usuários do sistema
import br.gov.rn.eejk.repository.UsuarioRepository; // Importa o repository que grava usuários no SQLite
import org.springframework.beans.factory.annotation.Value; // Importa a anotação usada para ler propriedades da aplicação
import org.springframework.boot.CommandLineRunner; // Importa o contrato executado automaticamente após a inicialização do Spring
import org.springframework.security.crypto.password.PasswordEncoder; // Importa o codificador BCrypt configurado para as senhas
import org.springframework.stereotype.Component; // Importa a anotação que permite ao Spring criar este componente automaticamente

@Component // Faz o Spring executar este inicializador sempre que a aplicação iniciar
public class DataInitializer implements CommandLineRunner { // Cria o usuário administrativo inicial somente quando necessário

    private final UsuarioRepository usuarioRepository; // Guarda o repository utilizado para verificar e salvar o usuário
    private final PasswordEncoder passwordEncoder; // Guarda o componente BCrypt usado para transformar a senha em hash

    @Value("${agenda.admin.username}") // Lê o nome do usuário inicial definido no application.properties ou no ambiente
    private String adminUsername; // Guarda o nome de login inicial

    @Value("${agenda.admin.password}") // Lê a senha inicial sem obrigar que ela fique fixa dentro do código Java
    private String adminPassword; // Guarda temporariamente a senha somente durante a criação do usuário

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) { // Recebe as dependências pelo construtor
        this.usuarioRepository = usuarioRepository; // Guarda o acesso à tabela de usuários
        this.passwordEncoder = passwordEncoder; // Guarda o codificador BCrypt
    }

    @Override // Informa que estamos implementando o método exigido por CommandLineRunner
    public void run(String... args) { // Executa depois que o Spring terminou de preparar a aplicação
        if (usuarioRepository.findByUsername(adminUsername).isEmpty()) { // Evita criar o mesmo usuário toda vez que o sistema reinicia
            String senhaCriptografada = passwordEncoder.encode(adminPassword); // Gera um hash BCrypt diferente do texto original da senha
            Usuario admin = new Usuario(adminUsername, senhaCriptografada, "ADMIN", true); // Monta a entidade do administrador habilitado
            usuarioRepository.save(admin); // Persiste o usuário no arquivo SQLite
        }
    }
}
