package batalha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class No {
    String nome;
    String valor;
    int linha;
    int coluna;
    List<No> filhos = new ArrayList<>();

    public No(String nome, No... filhos) {
        this.nome = nome;
        this.filhos.addAll(Arrays.asList(filhos));
    }

    public No(String nome, String valor, int linha, int coluna) {
        this.nome = nome;
        this.valor = valor;
        this.linha = linha;
        this.coluna = coluna;
    }

    public No pos(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
        return this;
    }

    public void imprimir() {
        System.out.println(rotulo());
        imprimirFilhos("");
    }

    private void imprimirFilhos(String prefixo) {
        for (int i = 0; i < filhos.size(); i++) {
            No filho = filhos.get(i);
            boolean ultimo = i == filhos.size() - 1;
            System.out.println(prefixo + (ultimo ? "└── " : "├── ") + filho.rotulo());
            filho.imprimirFilhos(prefixo + (ultimo ? "    " : "│   "));
        }
    }

    private String rotulo() {
        return valor != null ? nome + ": " + valor : nome;
    }
}