package br.gov.rn.eejk.service; // Define que esta classe pertence à camada de serviços

import br.gov.rn.eejk.model.Usuario; // Importa a entidade que representa os usuários do sistema
import br.gov.rn.eejk.repository.UsuarioRepository; // Importa o repository usado para buscar o usuário no SQLite
import org.springframework.security.core.userdetails.User; // Importa a implementação de usuário entendida pelo Spring Security
import org.springframework.security.core.userdetails.UserDetails; // Importa o contrato que descreve os dados usados na autenticação
import org.springframework.security.core.userdetails.UserDetailsService; // Importa o serviço exigido pelo Spring Security para carregar usuários
import org.springframework.security.core.userdetails.UsernameNotFoundException; // Importa a exceção usada quando o login não existe
import org.springframework.stereotype.Service; // Importa a anotação que registra esta classe como serviço do Spring

@Service // Permite que o Spring crie e injete automaticamente este serviço
public class CustomUserDetailsService implements UserDetailsService { // Integra nossa tabela usuarios ao mecanismo de autenticação

    private final UsuarioRepository usuarioRepository; // Guarda a dependência responsável por consultar usuários

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) { // Recebe o repository por injeção de dependência
        this.usuarioRepository = usuarioRepository; // Guarda a dependência recebida para uso nos métodos
    }

    @Override // Informa que estamos implementando o método exigido por UserDetailsService
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException { // Carrega os dados necessários para o Spring validar o login
        Usuario usuario = usuarioRepository.findByUsername(username) // Procura o usuário informado dentro do SQLite
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado.")); // Interrompe a autenticação quando o usuário não existe

        return User.withUsername(usuario.getUsername()) // Inicia a criação do objeto que o Spring Security compreende
                .password(usuario.getPassword()) // Informa o hash BCrypt armazenado no banco
                .roles(usuario.getRole()) // Converte o papel ADMIN em uma autoridade ROLE_ADMIN
                .disabled(!usuario.isEnabled()) // Bloqueia o login quando a conta estiver desabilitada
                .build(); // Finaliza e devolve o usuário de segurança
    }
}
