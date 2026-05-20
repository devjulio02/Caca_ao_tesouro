package Antes;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class CacaTesouroJogo {

    public static void main(String[] args) {
        final int TAM = 6;
        ElementoTabuleiro[][] tabuleiro = new ElementoTabuleiro[TAM][TAM];
        Set<String> visitados = new HashSet<>();
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        // Preenche o tabuleiro com Vazio
        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                tabuleiro[i][j] = new Vazio();

        // Coloca 3 Tesouros e 3 Armadilhas aleatoriamente
        posicionar(tabuleiro, new Tesouro(), 3);
        posicionar(tabuleiro, new Armadilha(), 3);

        int x = 0, y = 0;
        int pontos = 0;
        int movimentos = 0;
        System.out.println("🎯 Bem-vindo ao Caça ao Tesouro!");
        while (movimentos < 10) {
            System.out.println("\nVocê está na posição (" + x + "," + y + ")");
            String pos = x + "," + y;

            if (!visitados.contains(pos)) {
                int resultado = tabuleiro[x][y].interagir();
                pontos += resultado;
                visitados.add(pos);
                System.out.println("Você encontrou: " + tabuleiro[x][y].simbolo() + " (Pontos: " + resultado + ")");
            } else {
                System.out.println("⚠️ Você já esteve aqui.");
            }

            System.out.println("Pontos atuais: " + pontos);
            System.out.print("Mover (W/A/S/D): ");
            String move = scanner.next().toUpperCase();

            switch (move) {
                case "W":
                    if (x > 0)
                        x--;
                    break;
                case "S":
                    if (x < TAM - 1)
                        x++;
                    break;
                case "A":
                    if (y > 0)
                        y--;
                    break;
                case "D":
                    if (y < TAM - 1)
                        y++;
                    break;
                default:
                    System.out.println("Movimento inválido.");
            }

            movimentos++;
        }

        System.out.println("🎮 Fim de jogo! Você fez " + pontos + " pontos.");
        scanner.close();
    }

    static void posicionar(ElementoTabuleiro[][] tabuleiro, ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;
        int tam = tabuleiro.length;

        while (colocados < quantidade) {
            int i = rand.nextInt(tam);
            int j = rand.nextInt(tam);
            if (tabuleiro[i][j] instanceof Vazio) {
                tabuleiro[i][j] = elemento;
                colocados++;
            }
        }
    }
}
