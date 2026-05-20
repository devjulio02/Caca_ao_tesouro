package Refatorado;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Jogo {
    private Tabuleiro tabuleiro;
    private Set<String> visitados;
    private int x, y;
    private int pontos;
    private int movimentos;

    public Jogo() {
        this.tabuleiro = new Tabuleiro(); // O tabuleiro já se auto-preenche no construtor
        this.visitados = new HashSet<>();
        this.x = 0;
        this.y = 0;
        this.pontos = 0;
        this.movimentos = 0;
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🎯 Bem-vindo ao Caça ao Tesouro!");

        while (movimentos < 10) {
            System.out.println("\nVocê está na posição (" + x + "," + y + ")");
            String pos = x + "," + y;

            if (!visitados.contains(pos)) {
                // Pede a peça ao Tabuleiro, interagindo indiretamente
                ElementoTabuleiro elemento = tabuleiro.getElemento(x, y);
                int resultado = elemento.interagir();
                pontos += resultado;
                visitados.add(pos);
                System.out.println("Você encontrou: " + elemento.simbolo() + " (Pontos: " + resultado + ")");
            } else {
                System.out.println("⚠️ Você já esteve aqui.");
            }

            System.out.println("Pontos atuais: " + pontos);
            System.out.print("Mover (W/A/S/D): ");
            String move = scanner.next().toUpperCase();

            int tam = tabuleiro.getTamanho();

            switch (move) {
                case "W":
                    if (x > 0)
                        x--;
                    break;
                case "S":
                    if (x < tam - 1)
                        x++;
                    break;
                case "A":
                    if (y > 0)
                        y--;
                    break;
                case "D":
                    if (y < tam - 1)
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
}