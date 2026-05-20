package Refatorado;

import java.util.Random;

public class Tabuleiro {
    private ElementoTabuleiro[][] matriz;
    private final int TAM = 6;

    public Tabuleiro() {
        this.matriz = new ElementoTabuleiro[TAM][TAM];
        preencherComVazio();
        posicionarElementosAleatorios(new Tesouro(), 3);
        posicionarElementosAleatorios(new Armadilha(), 3);
    }

    private void preencherComVazio() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                matriz[i][j] = new Vazio();
            }
        }
    }

    private void posicionarElementosAleatorios(ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;

        while (colocados < quantidade) {
            int i = rand.nextInt(TAM);
            int j = rand.nextInt(TAM);

            if (matriz[i][j].estaVazio()) {
                matriz[i][j] = elemento;
                colocados++;
            }
        }
    }

    public ElementoTabuleiro getElemento(int x, int y) {
        return matriz[x][y];
    }

    public int getTamanho() {
        return TAM;
    }
}