package br.gov.rn.eejk.dto; // Define que esta classe pertence à camada DTO

import br.gov.rn.eejk.model.TipoContato; // Importa os tipos válidos de contato
import jakarta.validation.constraints.NotBlank; // Importa a validação que impede textos vazios
import jakarta.validation.constraints.NotNull; // Importa a validação que impede valores nulos
import jakarta.validation.constraints.Size; // Importa a validação de tamanho do texto

public class ContatoDTO { // Transporta os dados entre formulário, controller e service sem expor diretamente a entidade

    private Long id; // Guarda o id quando o formulário estiver editando um contato existente

    @NotNull(message = "Selecione o tipo do contato.") // Exige que o usuário escolha entre pessoal e profissional
    private TipoContato tipo; // Guarda o tipo escolhido no formulário

    @NotBlank(message = "Informe o nome.") // Impede que o nome seja enviado vazio
    @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres.") // Mantém o tamanho compatível com a coluna do banco
    private String nome; // Guarda o nome digitado no formulário

    @NotBlank(message = "Informe o telefone.") // Impede que o telefone seja enviado vazio
    @Size(max = 30, message = "O telefone deve ter no máximo 30 caracteres.") // Mantém o tamanho compatível com a coluna do banco
    private String telefone; // Guarda o telefone digitado no formulário

    @Size(max = 120, message = "A empresa deve ter no máximo 120 caracteres.") // Mantém o tamanho compatível com a coluna do banco
    private String empresa; // Guarda a empresa quando o tipo for profissional

    private boolean favorito; // Guarda se um contato pessoal deve ser marcado como favorito

    public Long getId() { return id; } // Retorna o id transportado pelo DTO
    public void setId(Long id) { this.id = id; } // Atualiza o id do DTO
    public TipoContato getTipo() { return tipo; } // Retorna o tipo escolhido
    public void setTipo(TipoContato tipo) { this.tipo = tipo; } // Atualiza o tipo escolhido
    public String getNome() { return nome; } // Retorna o nome digitado
    public void setNome(String nome) { this.nome = nome; } // Atualiza o nome digitado
    public String getTelefone() { return telefone; } // Retorna o telefone digitado
    public void setTelefone(String telefone) { this.telefone = telefone; } // Atualiza o telefone digitado
    public String getEmpresa() { return empresa; } // Retorna a empresa digitada
    public void setEmpresa(String empresa) { this.empresa = empresa; } // Atualiza a empresa digitada
    public boolean isFavorito() { return favorito; } // Retorna se o contato pessoal está marcado como favorito
    public void setFavorito(boolean favorito) { this.favorito = favorito; } // Atualiza a escolha de favorito
}
