package br.gov.rn.eejk.model; // Define que esta classe pertence à camada de modelo

import jakarta.persistence.Column; // Importa a anotação usada para configurar a coluna empresa
import jakarta.persistence.DiscriminatorValue; // Importa a anotação que identifica este tipo na herança SINGLE_TABLE
import jakarta.persistence.Entity; // Importa a anotação que transforma a classe em entidade JPA

@Entity // Informa ao JPA que contatos profissionais devem ser persistidos
@DiscriminatorValue("PROFISSIONAL") // Grava PROFISSIONAL na coluna tipo para registros desta classe
public class ContatoProfissional extends Contato { // Reaproveita os atributos e comportamentos comuns definidos em Contato

    @Column(length = 120) // Limita o tamanho do nome da empresa armazenado no SQLite
    private String empresa; // Guarda a empresa relacionada ao contato profissional

    protected ContatoProfissional() { // Construtor vazio usado pelo JPA ao reconstruir o objeto a partir do banco
    }

    public ContatoProfissional(String nome, String telefone, String empresa) { // Construtor usado pela aplicação ao cadastrar um contato profissional
        super(nome, telefone); // Envia nome e telefone para a classe mãe
        this.empresa = empresa; // Guarda o nome da empresa
    }

    public String getEmpresa() { // Permite consultar a empresa respeitando o encapsulamento
        return empresa; // Retorna o nome da empresa
    }

    public void setEmpresa(String empresa) { // Permite atualizar a empresa de forma controlada
        this.empresa = empresa; // Substitui a empresa atual pelo novo valor
    }

    @Override // Implementa o método abstrato herdado de Contato
    public TipoContato getTipo() { // Informa o tipo específico deste objeto
        return TipoContato.PROFISSIONAL; // Retorna o tipo PROFISSIONAL
    }
}
