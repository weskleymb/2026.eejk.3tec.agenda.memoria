package br.gov.rn.eejk.model; // Define que a interface pertence à camada de modelo

public interface Favoritavel { // Define o contrato dos objetos que podem ser marcados como favoritos

    void favoritar(); // Obriga a classe a oferecer uma operação para marcar o objeto como favorito

    void desfavoritar(); // Obriga a classe a oferecer uma operação para remover a marcação de favorito

    boolean isFavorito(); // Obriga a classe a informar se o objeto está ou não marcado como favorito
}
