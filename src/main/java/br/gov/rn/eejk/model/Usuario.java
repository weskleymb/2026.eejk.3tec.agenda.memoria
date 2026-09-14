package br.gov.rn.eejk.model; // Define que esta classe pertence à camada de modelo

import jakarta.persistence.Column; // Importa a anotação usada para configurar as colunas
import jakarta.persistence.Entity; // Importa a anotação que transforma a classe em entidade JPA
import jakarta.persistence.GeneratedValue; // Importa a anotação usada para gerar o id automaticamente
import jakarta.persistence.GenerationType; // Importa a estratégia de geração do id
import jakarta.persistence.Id; // Importa a anotação da chave primária
import jakarta.persistence.Table; // Importa a anotação usada para definir o nome da tabela

@Entity // Informa ao JPA que usuários serão armazenados no banco
@Table(name = "usuarios") // Define usuarios como a tabela usada para autenticação
public class Usuario { // Representa um usuário capaz de entrar no sistema

    @Id // Define id como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Solicita ao SQLite a geração automática do id
    private Long id; // Guarda o identificador único do usuário

    @Column(nullable = false, unique = true, length = 80) // Torna o nome de usuário obrigatório e impede duplicidade
    private String username; // Guarda o nome usado no login

    @Column(nullable = false, length = 100) // Reserva espaço suficiente para armazenar o hash BCrypt da senha
    private String password; // Guarda somente a senha codificada, nunca a senha em texto puro

    @Column(nullable = false, length = 30) // Torna o papel do usuário obrigatório
    private String role; // Guarda a autoridade que será entregue ao Spring Security

    @Column(nullable = false) // Garante que o estado da conta sempre seja conhecido
    private boolean enabled; // Informa se a conta pode realizar login

    protected Usuario() { // Construtor vazio exigido pelo JPA
    }

    public Usuario(String username, String password, String role, boolean enabled) { // Construtor usado para criar usuários da aplicação
        this.username = username; // Guarda o nome de usuário
        this.password = password; // Guarda o hash BCrypt recebido
        this.role = role; // Guarda o papel do usuário
        this.enabled = enabled; // Guarda se a conta está habilitada
    }

    public Long getId() { return id; } // Retorna o identificador do usuário
    public String getUsername() { return username; } // Retorna o nome usado no login
    public String getPassword() { return password; } // Retorna o hash da senha para o Spring Security comparar durante o login
    public String getRole() { return role; } // Retorna o papel associado ao usuário
    public boolean isEnabled() { return enabled; } // Retorna se a conta está habilitada
}
