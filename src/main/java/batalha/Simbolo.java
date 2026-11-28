package batalha;

public class Simbolo {
    String nome;
    String tipo;
    String escopo;
    int linha;
    int coluna;

    public Simbolo(String nome, String tipo, String escopo, int linha, int coluna) {
        this.nome = nome;
        this.tipo = tipo;
        this.escopo = escopo;
        this.linha = linha;
        this.coluna = coluna;
    }
}