package pokemon;

import pokemon.estados.EstadoPokemon;
import pokemon.estados.Pichu;

/**
 * Classe de Contexto do Padrão State.
 * Mantém uma referência para uma instância de EstadoPokemon que define o estado atual.
 */
public class Pokemon {
    private EstadoPokemon estadoAtual;
    private int xp;

    public Pokemon() {
        this.xp = 0;
        this.estadoAtual = Pichu.getInstancia();
    }

    public void mudarEstado(EstadoPokemon novoEstado) {
        this.estadoAtual = novoEstado;
        this.estadoAtual.exibirVisual();
    }

    public void realizarAtaque() {
        this.estadoAtual.atacar();
    }

    public void treinar() {
        int ganhoXp = 25; 
        this.xp += ganhoXp;
        System.out.println("\n\u001B[32m> Treino concluído! Você ganhou " + ganhoXp + " XP.\u001B[0m");
        System.out.println("\u001B[32m> XP Atual: " + this.xp + "\u001B[0m");
        
        this.estadoAtual.verificarEvolucao(this);
    }
    
    public void exibirStatus() {
        System.out.println("\n\u001B[34m=== STATUS DO POKÉMON ===\u001B[0m");
        System.out.println("\u001B[34mXP Atual:\u001B[0m " + this.xp);
        System.out.println("\u001B[34mForma Atual:\u001B[0m " + this.estadoAtual.getNome());
        this.estadoAtual.exibirVisual();
    }
    
    public int getXp() {
        return this.xp;
    }

    public EstadoPokemon getEstadoAtual() {
        return this.estadoAtual;
    }
}
