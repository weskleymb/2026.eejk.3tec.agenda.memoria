// Define que esta interface pertence ao pacote model (uma "pasta" que organiza classes relacionadas)
package model;

/**
 * Interface Favoritavel.
 *
 * Representa um "contrato": toda classe que implementar esta interface
 * é obrigada a fornecer uma forma de marcar e verificar se um item é favorito.
 * Usada aqui pela classe ContatoPessoal.
 */
// Uma interface é como um contrato: quem assinar (implementar) esse contrato promete ter esses métodos
// Cria a interface chamada Favoritavel
public interface Favoritavel {

    // Promete que vai existir um método para marcar algo como favorito
    void favoritar();

    // Promete que vai existir um método que responde se está favoritado (true) ou não (false)
    boolean isFavorito();
}
