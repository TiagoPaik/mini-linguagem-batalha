package batalha;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Semantico {
    private final List<Map<String, Simbolo>> escopos = new ArrayList<>();
    private final List<String> nomesEscopos = new ArrayList<>();
    private final List<Simbolo> tabela = new ArrayList<>();
    private final List<String> erros = new ArrayList<>();
    private int contadorBlocos = 0;

    public void analisar(No programa) {
        abrirEscopo("global");
        visitar(programa);
        fecharEscopo();
    }

    private void visitar(No no) {
        switch (no.nome) {
            case "bloco":
                contadorBlocos++;
                abrirEscopo("bloco " + contadorBlocos);
                visitarFilhos(no);
                fecharEscopo();
                break;
            case "declaracao":
                declarar(no);
                break;
            case "atribuicao":
                atribuir(no);
                break;
            case "teste":
            case "combate":
                String tipo = tipoDe(no.filhos.get(0));
                if (tipo != null && !tipo.equals("selo")) {
                    erro(no, "a condicao do '" + no.nome + "' deve ser selo, mas e " + tipo);
                }
                visitar(no.filhos.get(1));
                break;
            default:
                visitarFilhos(no);
        }
    }

    private void visitarFilhos(No no) {
        for (No filho : no.filhos) {
            visitar(filho);
        }
    }

    private void declarar(No no) {
        String tipo = no.filhos.get(0).valor;
        No id = no.filhos.get(1);
        String tipoValor = tipoDe(no.filhos.get(2));

        Map<String, Simbolo> atual = escopos.get(escopos.size() - 1);
        if (atual.containsKey(id.valor)) {
            erro(id, "variavel '" + id.valor + "' ja foi declarada neste escopo");
            return;
        }

        Simbolo s = new Simbolo(id.valor, tipo, nomesEscopos.get(nomesEscopos.size() - 1), id.linha, id.coluna);
        atual.put(id.valor, s);
        tabela.add(s);

        if (tipoValor != null && !tipoValor.equals(tipo)) {
            erro(id, "nao e possivel atribuir " + tipoValor + " a variavel '" + id.valor + "' do tipo " + tipo);
        }
    }

    private void atribuir(No no) {
        No id = no.filhos.get(0);
        Simbolo s = buscar(id);
        String tipoValor = tipoDe(no.filhos.get(1));

        if (s != null && tipoValor != null && !tipoValor.equals(s.tipo)) {
            erro(id, "nao e possivel atribuir " + tipoValor + " a variavel '" + id.valor + "' do tipo " + s.tipo);
        }
    }

    private String tipoDe(No no) {
        switch (no.nome) {
            case "num":
                return "atributo";
            case "sucesso":
            case "falha":
                return "selo";
            case "id":
                Simbolo s = buscar(no);
                return s == null ? null : s.tipo;
            case "+":
            case "-":
            case "*":
                return operador(no, "atributo", "atributo");
            case ">":
            case "<":
                return operador(no, "atributo", "selo");
            case "e":
                return operador(no, "selo", "selo");
            case "==":
                String a = tipoDe(no.filhos.get(0));
                String b = tipoDe(no.filhos.get(1));
                if (a != null && b != null && !a.equals(b)) {
                    erro(no, "o operador '==' compara " + a + " com " + b);
                }
                return "selo";
            default:
                return null;
        }
    }

    private String operador(No no, String esperado, String resultado) {
        String a = tipoDe(no.filhos.get(0));
        String b = tipoDe(no.filhos.get(1));
        if ((a != null && !a.equals(esperado)) || (b != null && !b.equals(esperado))) {
            erro(no, "o operador '" + no.nome + "' espera " + esperado);
        }
        return resultado;
    }

    private Simbolo buscar(No id) {
        for (int i = escopos.size() - 1; i >= 0; i--) {
            Simbolo s = escopos.get(i).get(id.valor);
            if (s != null) {
                return s;
            }
        }
        erro(id, "variavel '" + id.valor + "' nao foi declarada");
        return null;
    }

    private void abrirEscopo(String nome) {
        escopos.add(new HashMap<>());
        nomesEscopos.add(nome);
    }

    private void fecharEscopo() {
        escopos.remove(escopos.size() - 1);
        nomesEscopos.remove(nomesEscopos.size() - 1);
    }

    private void erro(No no, String mensagem) {
        erros.add("Erro semantico: " + mensagem + " (linha " + no.linha + ", coluna " + no.coluna + ")");
    }

    public void imprimirTabela() {
        System.out.println("SIMBOLOS");
        System.out.printf("%-16s%-10s%-12s%-8s%s%n", "Nome", "Tipo", "Escopo", "Linha", "Coluna");
        for (Simbolo s : tabela) {
            System.out.printf("%-16s%-10s%-12s%-8d%d%n", s.nome, s.tipo, s.escopo, s.linha, s.coluna);
        }
    }

    public List<String> getErros() {
        return erros;
    }
}