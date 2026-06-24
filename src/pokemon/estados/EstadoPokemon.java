package pokemon.estados;

import pokemon.Pokemon;

/**
 * Interface que define o Padrão State.
 * 
 * NOTA DO GoF: (Capítulo 5, na seção do padrão State, item 3)
 * Compartilhamento de objetos de estado.
 * Se os objetos de Estado não possuem variáveis de instância — ou seja,
 * o estado que eles representam está codificado inteiramente em seu tipo —,
 * então os contextos podem compartilhar um objeto de Estado.
 * Quando os estados são compartilhados desta maneira,
 * eles são essencialmente flyweights sem estado intrínseco, apenas
 * comportamento.
 */
public interface EstadoPokemon {
    void atacar();

    void verificarEvolucao(Pokemon context);

    void exibirVisual();

    String getNome();
}
