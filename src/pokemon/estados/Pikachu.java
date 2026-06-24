package pokemon.estados;

import pokemon.Pokemon;

public class Pikachu implements EstadoPokemon {

    // Como esta classe não possui estado interno (variáveis de instância),
    // ela é compartilhada em memória usando o padrão Singleton para otimização
    private static final Pikachu INSTANCIA = new Pikachu();

    private Pikachu() {}

    public static Pikachu getInstancia() {
        return INSTANCIA;
    }

    @Override
    public String getNome() {
        return "Pikachu";
    }

    @Override
    public void exibirVisual() {
        System.out.println("\u001B[33m");
        System.out.println("      /\\___/\\");
        System.out.println("     ( o   o )");
        System.out.println("     (  =^=  )");
        System.out.println("     (\")___(\")");
        System.out.println("\u001B[0m");
    }

    @Override
    public void atacar() {
        System.out.println("\u001B[31m> Pikachu usou Thundershock! (Dano moderado: 40 HP)\u001B[0m");
    }

    @Override
    public void verificarEvolucao(Pokemon context) {
        if (context.getXp() >= 100) {
            System.out.println("\n\u001B[35m[!] Incrível! Pikachu está evoluindo...\u001B[0m");
            context.mudarEstado(Raichu.getInstancia());
        }
    }
}
