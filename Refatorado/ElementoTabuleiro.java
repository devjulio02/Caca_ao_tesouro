package Refatorado;

abstract class ElementoTabuleiro {
    public abstract int interagir();

    public abstract String simbolo(); // Para exibir no tabuleiro

    public abstract boolean estaVazio();
}
