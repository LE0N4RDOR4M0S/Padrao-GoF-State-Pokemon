# Padrão State: Evolução Pokémon

**Disciplina:** Tópicos Especiais em Sistemas de Informação

## Sobre o Projeto

Este projeto é uma implementação prática desenvolvida para a avaliação de Padrões de Projeto GoF da disciplina de **Tópicos Especiais em Sistemas de Informação**. O objetivo é demonstrar a aplicação do padrão de projeto comportamental **State** de forma limpa e compreensível, utilizando um cenário clássico: a evolução de um Pokémon.

## Escopo

O escopo do projeto consiste em uma aplicação interativa construída nativamente em **Java** para rodar via linha de comando (CLI). A simulação restringe-se a gerenciar a transição de estados de um único personagem (**Pichu ➔ Pikachu ➔ Raichu**) com base no acúmulo de experiência (XP).

A arquitetura foi desenhada para priorizar a engenharia de software rigorosa:
* **Sem condicionais complexas:** Remoção total de estruturas `if/else` longas para controle de comportamento.
* **Otimização:** Uso do padrão de criação **Singleton** em conjunto com o State, garantindo que os estados evolutivos não desperdicem memória sendo instanciados múltiplas vezes.

## Funcionamento

O sistema opera delegando as ações do personagem para a classe que representa o seu momento evolutivo atual. O funcionamento técnico divide-se em:

* **Contexto (`Pokemon`):** A classe principal que o usuário interage. Ela armazena o XP atual e mantém uma referência para a interface do estado ativo.
* **Interface (`EstadoPokemon`):** Define as regras e ações que toda evolução deve obrigatoriamente possuir (ex: `atacar()`, `treinar()`).
* **Estados Concretos (`Pichu`, `Pikachu`, `Raichu`):** Cada classe define como o Pokémon ataca ou ganha XP naquela fase. Quando o método `treinar()` atinge o limite de XP daquele estágio, a própria classe do estado atualiza o Contexto, trocando-o para a próxima evolução.

1. **Compile os arquivos** (na raiz do projeto):
   ```bash
   javac -d bin src/pokemon/*.java src/pokemon/estados/*.java src/cli/*.java
   ```

2. **Execute o programa**:
   ```bash
   java -cp bin cli.Main
   ```

## Ações

O simulador possui um menu interativo onde você pode:
1. **Atacar**: O dano e o tipo do ataque mudam conforme a evolução atual.
2. **Treinar (Ganhar XP)**: Acumula experiência para evoluir o seu Pokémon.
3. **Exibir Status**: Mostra o nível, HP, XP atual e a evolução do Pokémon.
0. **Sair**: Encerra o jogo.

---
*Feito para estudos de Padrões de Projeto.*
