package br.gov.rn.eejk.service; // Define que esta classe pertence à camada de serviços

import br.gov.rn.eejk.dto.ContatoDTO; // Importa o objeto usado para transportar dados dos formulários
import br.gov.rn.eejk.model.Contato; // Importa a entidade base dos contatos
import br.gov.rn.eejk.model.ContatoPessoal; // Importa a entidade usada para contatos pessoais
import br.gov.rn.eejk.model.ContatoProfissional; // Importa a entidade usada para contatos profissionais
import br.gov.rn.eejk.model.TipoContato; // Importa os tipos válidos de contato
import br.gov.rn.eejk.repository.ContatoRepository; // Importa o repository que conversa com o SQLite por meio do JPA
import java.util.List; // Importa o tipo usado para devolver vários contatos
import org.springframework.stereotype.Service; // Importa a anotação que registra a classe como serviço
import org.springframework.transaction.annotation.Transactional; // Importa a anotação que controla as transações do banco

@Service // Registra a classe como responsável pelas regras de negócio de contatos
public class ContatoService { // Centraliza as decisões entre controller, entidades e repository

    private final ContatoRepository contatoRepository; // Guarda o componente responsável pelo acesso aos dados

    public ContatoService(ContatoRepository contatoRepository) { // Recebe o repository por injeção de dependência
        this.contatoRepository = contatoRepository; // Guarda a dependência recebida para utilizar nas operações
    }

    @Transactional(readOnly = true) // Abre uma transação somente de leitura para a listagem
    public List<Contato> listar(String busca) { // Lista todos os contatos ou filtra pelo nome
        if (busca == null || busca.isBlank()) { // Verifica se o usuário não informou nenhum filtro
            return contatoRepository.findAllByOrderByNomeAsc(); // Retorna todos os contatos em ordem alfabética
        }
        return contatoRepository.findByNomeContainingIgnoreCaseOrderByNomeAsc(busca.trim()); // Executa a busca parcial pelo nome informado
    }

    @Transactional(readOnly = true) // Indica que a operação apenas consulta o banco
    public Contato buscarPorId(Long id) { // Localiza um contato específico pelo identificador
        return contatoRepository.findById(id) // Procura o id usando o CRUD fornecido pelo Spring Data JPA
                .orElseThrow(() -> new IllegalArgumentException("Contato não encontrado.")); // Gera erro controlado quando o registro não existe
    }

    @Transactional(readOnly = true) // Indica que a operação apenas consulta o banco
    public ContatoDTO prepararEdicao(Long id) { // Converte uma entidade existente para o DTO usado pelo formulário
        Contato contato = buscarPorId(id); // Busca o contato que será editado
        ContatoDTO dto = new ContatoDTO(); // Cria o objeto que preencherá o formulário
        dto.setId(contato.getId()); // Copia o identificador para manter referência ao registro existente
        dto.setTipo(contato.getTipo()); // Copia o tipo real do contato
        dto.setNome(contato.getNome()); // Copia o nome atual
        dto.setTelefone(contato.getTelefone()); // Copia o telefone atual

        if (contato instanceof ContatoPessoal pessoal) { // Verifica se o objeto real é um contato pessoal
            dto.setFavorito(pessoal.isFavorito()); // Copia o estado de favorito
        }
        if (contato instanceof ContatoProfissional profissional) { // Verifica se o objeto real é um contato profissional
            dto.setEmpresa(profissional.getEmpresa()); // Copia o nome da empresa
        }
        return dto; // Devolve os dados prontos para o formulário Thymeleaf
    }

    @Transactional // Mantém criação ou atualização dentro de uma única transação
    public Contato salvar(ContatoDTO dto) { // Cria um novo contato ou atualiza um registro existente
        if (dto.getId() == null) { // Identifica um cadastro novo pela ausência de id
            return contatoRepository.save(criarContato(dto)); // Cria a entidade correta e manda o repository persistir
        }

        Contato atual = buscarPorId(dto.getId()); // Busca a entidade existente que será atualizada
        if (atual.getTipo() != dto.getTipo()) { // Impede trocar a classe concreta de uma entidade já persistida
            throw new IllegalArgumentException("O tipo do contato não pode ser alterado durante a edição."); // Mantém a hierarquia consistente no banco
        }

        atual.setNome(dto.getNome().trim()); // Atualiza o nome da entidade existente
        atual.setTelefone(dto.getTelefone().trim()); // Atualiza o telefone da entidade existente

        if (atual instanceof ContatoPessoal pessoal) { // Aplica regras específicas aos contatos pessoais
            if (dto.isFavorito()) { pessoal.favoritar(); } else { pessoal.desfavoritar(); } // Sincroniza o estado de favorito com o formulário
        }
        if (atual instanceof ContatoProfissional profissional) { // Aplica regras específicas aos contatos profissionais
            profissional.setEmpresa(limpar(dto.getEmpresa())); // Atualiza a empresa sem guardar espaços desnecessários
        }

        return contatoRepository.save(atual); // Confirma a atualização usando o repository
    }

    private Contato criarContato(ContatoDTO dto) { // Constrói a subclasse correta a partir dos dados recebidos
        String nome = dto.getNome().trim(); // Remove espaços extras do nome antes de persistir
        String telefone = dto.getTelefone().trim(); // Remove espaços extras do telefone antes de persistir

        if (dto.getTipo() == TipoContato.PESSOAL) { // Verifica se o formulário pediu um contato pessoal
            return new ContatoPessoal(nome, telefone, dto.isFavorito()); // Cria a entidade pessoal preservando a opção de favorito
        }
        return new ContatoProfissional(nome, telefone, limpar(dto.getEmpresa())); // Cria a entidade profissional com sua empresa
    }

    private String limpar(String valor) { // Normaliza textos opcionais antes de enviá-los ao banco
        return valor == null ? null : valor.trim(); // Mantém null quando não existe valor e remove espaços quando existe
    }

    @Transactional // Executa a exclusão dentro de uma transação
    public void excluir(Long id) { // Remove permanentemente um contato do banco
        if (!contatoRepository.existsById(id)) { // Verifica se o registro existe antes da exclusão
            throw new IllegalArgumentException("Contato não encontrado."); // Evita informar sucesso para um id inexistente
        }
        contatoRepository.deleteById(id); // Solicita ao repository a exclusão do registro
    }

    @Transactional // Mantém a mudança de favorito dentro de uma transação
    public void alternarFavorito(Long id) { // Alterna entre favorito e não favorito
        Contato contato = buscarPorId(id); // Busca o contato informado
        if (!(contato instanceof ContatoPessoal pessoal)) { // Impede que contatos profissionais usem comportamento que não implementam
            throw new IllegalArgumentException("Somente contatos pessoais podem ser favoritos."); // Explica a regra de negócio violada
        }
        if (pessoal.isFavorito()) { pessoal.desfavoritar(); } else { pessoal.favoritar(); } // Inverte o estado atual
        contatoRepository.save(pessoal); // Persiste o novo estado no SQLite
    }
}
