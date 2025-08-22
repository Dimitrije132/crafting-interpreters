package lox;

public class Token {
    final TokenType type; //tip iz enuma TokenType
    final String lexeme; //ono sto pise u fajlu "123", "+", "aaa"
    final Object literal; //imace onaj tip koji se zapravi trazi, za 123 int, za aaa string itd
    final int line;

    Token(TokenType type, String lexeme, Object literal, int line) {
        this.type = type;
        this.lexeme = lexeme;
        this.literal = literal;
        this.line = line;
    }
     public String toString() {
        return type + " " + lexeme + " " + literal;
     }
}
