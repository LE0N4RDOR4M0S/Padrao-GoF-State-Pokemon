package pokemon.estados;

import pokemon.Pokemon;

public class Pichu implements EstadoPokemon {

    // Como esta classe não possui estado interno,
    // ela é compartilhada em memória usando o padrão Singleton para otimização
    private static final Pichu INSTANCIA = new Pichu();

    private Pichu() {}

    public static Pichu getInstancia() {
        return INSTANCIA;
    }

    @Override
    public String getNome() {
        return "Pichu";
    }

    @Override
    public void exibirVisual() {
        System.out.println("\u001B[33m");
        System.out.println("       \\(\\)");
        System.out.println("      (o.o)");
        System.out.println("      o_(\")(\")");
        System.out.println("\u001B[0m");
    }

    @Override
    public void atacar() {
        System.out.println("\u001B[31m> Pichu usou Tickle! (Dano leve: 15 HP)\u001B[0m");
    }

    @Override
    public void verificarEvolucao(Pokemon context) {
        if (context.getXp() >= 50) {
            System.out.println("\n\u001B[35m[!] O que é isso? Pichu está evoluindo...\u001B[0m");
            context.mudarEstado(Pikachu.getInstancia());
        }
    }
}
