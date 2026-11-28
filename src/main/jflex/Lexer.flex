package batalha;
import java_cup.runtime.Symbol;
%%
%class Lexer
%public
%cup
%line
%column

%{
public boolean temErro = false;

Symbol token(int tipo) {
    return new Symbol(tipo, yyline + 1, yycolumn + 1, yytext());
}
%}

digito = [0-9]
letra = [A-Za-z_]
numero = {digito}+
id = {letra}({letra}|{digito})*

%%
"atributo" { return token(sym.ATRIBUTO); }
"selo" { return token(sym.SELO); }
"teste" { return token(sym.TESTE); }
"combate" { return token(sym.COMBATE); }
"sucesso" { return token(sym.SUCESSO); }
"falha" { return token(sym.FALHA); }
"e" { return token(sym.E); }

"{" { return token(sym.ABRE_CHAVE); }
"}" { return token(sym.FECHA_CHAVE); }
"(" { return token(sym.ABRE_PAR); }
")" { return token(sym.FECHA_PAR); }
";" { return token(sym.PONTO_VIRGULA); }
"==" { return token(sym.IGUAL); }
"=" { return token(sym.ATRIB); }
"+" { return token(sym.MAIS); }
"-" { return token(sym.MENOS); }
"*" { return token(sym.MULT); }
">" { return token(sym.MAIOR); }
"<" { return token(sym.MENOR); }

{numero} { return token(sym.NUM); }
{id} { return token(sym.ID); }

[\s]+ { }
"//" .* { }

. {
    temErro = true;
    System.out.println("Erro lexico: caractere invalido '" + yytext()
        + "' (linha " + (yyline + 1) + ", coluna " + (yycolumn + 1) + ")");
}