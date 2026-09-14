package br.gov.rn.eejk.repository; // Define que esta interface pertence à camada de acesso a dados

import br.gov.rn.eejk.model.Contato; // Importa a entidade base que será persistida
import java.util.List; // Importa a lista usada nos resultados das consultas
import org.springframework.data.jpa.repository.JpaRepository; // Importa a interface que oferece CRUD pronto com JPA

public interface ContatoRepository extends JpaRepository<Contato, Long> { // Cria o repository responsável por acessar a tabela de contatos

    List<Contato> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome); // Busca contatos cujo nome contém o texto informado ignorando maiúsculas e minúsculas

    List<Contato> findAllByOrderByNomeAsc(); // Lista todos os contatos em ordem alfabética
}
