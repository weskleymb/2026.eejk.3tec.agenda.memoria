package br.gov.rn.eejk.repository; // Define que esta interface pertence à camada de acesso a dados

import br.gov.rn.eejk.model.Usuario; // Importa a entidade de usuário
import java.util.Optional; // Importa o tipo que representa um resultado que pode ou não existir
import org.springframework.data.jpa.repository.JpaRepository; // Importa a interface que oferece operações CRUD prontas

public interface UsuarioRepository extends JpaRepository<Usuario, Long> { // Cria o repository usado pelo Spring Security para localizar usuários

    Optional<Usuario> findByUsername(String username); // Busca um usuário pelo nome informado na tela de login
}
