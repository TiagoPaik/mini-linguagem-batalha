package batalha;

import java.io.FileReader;

public class Main {
    public static void main(String[] args) throws Exception {
        String arquivo = args.length > 0 ? args[0] : "batalha.txt";
        Lexer lexer = new Lexer(new FileReader(arquivo));
        Parser parser = new Parser(lexer);
        No arvore = (No) parser.parse().value;

        if (parser.temErro) {
            System.out.println("Analise interrompida por erro sintatico.");
            return;
        }

        System.out.println("ARVORE SINTATICA");
        arvore.imprimir();

        Semantico semantico = new Semantico();
        semantico.analisar(arvore);

        System.out.println();
        semantico.imprimirTabela();

        System.out.println();
        System.out.println("ERROS");
        if (lexer.temErro) {
            System.out.println("Houve erro lexico (veja no inicio da saida).");
        }
        for (String erro : semantico.getErros()) {
            System.out.println(erro);
        }
        if (!lexer.temErro && semantico.getErros().isEmpty()) {
            System.out.println("Nenhum erro encontrado. Programa valido!");
        }
    }
}