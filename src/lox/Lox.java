package lox;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
    static boolean hadError = false;
    public static void main(String[] args) throws IOException {
        if(args.length > 1){
            System.out.println("Usage: jlox [script]");
            System.exit(64);
        } else if (args.length == 1) { //pokreni fajl
            runFile(args[0]);
        }else{ //sam daj komande
            runPrompt();
        }
    }

    private static void runFile(String path) throws IOException {
        //readAllBytes procita ceo fajl i onda poziva run
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes,Charset.defaultCharset()));

        if(hadError)System.exit(65);
    }
    private static void runPrompt() throws IOException {
        //pisemo komande liniju po liniju i izvrsavaju se
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        for (;;){
            System.out.println("> ");
            String line = reader.readLine();
            if(line == null)break;
            run(line);
            hadError = false;
        }
    }

    private static void run(String source){ //prosledjen string tj ceo fajl kao text
        //scanner nije java.util nego nasa klasa koju pravimo sa tekstom fajla koji pokrecemo
        Scanner scanner = new Scanner(source);

        //pozivamo funkciju scanTokens koja ce da "rastavi" text fajla na tokene koji zapravo
        //znace nesto npr: (,+,),-,*,print,if...
        List<Token> tokens = scanner.scanTokens();

        for (Token token: tokens){
            System.out.println(token);
        }
    }
    static void error(int line, String message){
        report(line, "", message);
    }
    private static void report(int line, String where, String message){
        System.err.println(
                "[line " + line +"] Error" + where + ": " + message);
        hadError = true;
    }

}
