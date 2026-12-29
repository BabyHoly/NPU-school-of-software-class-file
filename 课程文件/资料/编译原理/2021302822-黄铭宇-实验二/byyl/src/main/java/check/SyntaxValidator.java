package check;

import MIDL.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class SyntaxValidator {
    public static final String inputFileName = "src/main/input/ex2/case3.txt";
    public static SemanticAnalyzer semanticChecker;

    public SyntaxValidator() {
    }

    public static void check() throws IOException {
        StringBuilder codes = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(inputFileName))) {
            String line;
            int cnt = 1;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.printf("[%03d]: %s%n", cnt++, line);
                codes.append(line).append("\n");
            }
        }

        CharStream input = CharStreams.fromString(codes.toString());
        MIDL1Lexer lexer = new MIDL1Lexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MIDL1Parser parser = new MIDL1Parser(tokens);
        ParseTree tree = parser.specification();
        semanticChecker = new SemanticAnalyzer();
        semanticChecker.visit(tree);

        StringBuilder output = new StringBuilder();
        output.append("\n════════════════════ Errors TraceBack ════════════════════\n");

        // 在此处加入红色文本ANSI代码
        output.append("\u001B[31m"); // ANSI红色文本开始
        output.append(semanticChecker.diagnosticLogger.getErrString());
        output.append("\u001B[0m"); // ANSI重置，结束红色文本

        output.append("══════════════════════════════════════════════════════════\n\n");
        output.append("═════════════════════ SymbolTable ══════════════════════\n");
        output.append(semanticChecker.symbolRegistry.toString());
        output.append("══════════════════════════════════════════════════════════\n");

        System.out.println(output.toString());
    }

    public static void main(String[] args) throws IOException {
        check();
    }
}
