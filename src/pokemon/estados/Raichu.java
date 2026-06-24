package pokemon.estados;

import pokemon.Pokemon;

public class Raichu implements EstadoPokemon {

    // Como esta classe não possui estado interno (variáveis de instância),
    // ela é compartilhada em memória usando o padrão Singleton para otimização
    private static final Raichu INSTANCIA = new Raichu();

    private Raichu() {}

    public static Raichu getInstancia() {
        return INSTANCIA;
    }

    @Override
    public String getNome() {
        return "Raichu";
    }

    @Override
    public void exibirVisual() {
        System.out.println("\u001B[33m");
        System.out.println("       /\\___/\\");
        System.out.println("      (  O O  )");
        System.out.println("      (   _   )  \\");
        System.out.println("       \\_---_/    /");
        System.out.println("      (\")___(\")__/");
        System.out.println("\u001B[0m");
    }

    @Override
    public void atacar() {
        System.out.println("\u001B[31m> Raichu usou Catastropika! (Dano massivo: 90 HP)\u001B[0m");
    }

    @Override
    public void verificarEvolucao(Pokemon context) {
        // Estado máximo, não faz nada com o XP acumulado
    }
}
