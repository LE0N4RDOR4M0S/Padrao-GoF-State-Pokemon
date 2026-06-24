package cli;

import java.util.Scanner;
import pokemon.Pokemon;

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_RED = "\u001B[31m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pokemon meuPokemon = new Pokemon();

        limparTela();
        System.out.println(ANSI_CYAN + "========================================" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + "   BEM-VINDO AO SIMULADOR DE POKÉMON!" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "========================================" + ANSI_RESET);

        meuPokemon.exibirStatus();
        esperarEnter(scanner);

        boolean rodando = true;

        while (rodando) {
            limparTela();
            System.out.println("\n" + ANSI_CYAN + "--- MENU INTERATIVO ---" + ANSI_RESET);
            System.out.println("1 - Atacar");
            System.out.println("2 - Treinar (Ganhar XP)");
            System.out.println("3 - Exibir Status");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();
            limparTela();

            switch (opcao) {
                case "1":
                    meuPokemon.realizarAtaque();
                    esperarEnter(scanner);
                    break;
                case "2":
                    meuPokemon.treinar();
                    esperarEnter(scanner);
                    break;
                case "3":
                    meuPokemon.exibirStatus();
                    esperarEnter(scanner);
                    break;
                case "0":
                    System.out.println("Encerrando o simulador... Até logo!");
                    rodando = false;
                    break;
                default:
                    System.out.println(ANSI_RED + "Opção inválida! Tente novamente." + ANSI_RESET);
                    esperarEnter(scanner);
            }
        }

        scanner.close();
    }

    private static void esperarEnter(Scanner scanner) {
        System.out.print("\n" + ANSI_CYAN + "[Pressione ENTER para continuar]" + ANSI_RESET);
        scanner.nextLine();
    }

    private static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
