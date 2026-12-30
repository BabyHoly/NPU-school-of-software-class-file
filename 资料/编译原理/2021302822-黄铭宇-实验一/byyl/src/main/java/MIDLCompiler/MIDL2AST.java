package MIDLCompiler;

import MIDL.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;
import java.nio.file.*;

public class MIDL2AST {
    private static final String INPUT_PATH = "E:\\ideaiu\\byyl\\src\\main\\input\\ex1\\case1.txt";
    private static final String OUTPUT_PATH = "./src/output/ex1OUT.txt";

    public static void main(String[] args) {
        Path inputPath = Paths.get(INPUT_PATH);
        Path outputPath = Paths.get(OUTPUT_PATH);

        if (!Files.isRegularFile(inputPath)) {
            System.out.println("Error: Input file does not exist.");
            return;
        }

        System.out.println("Working Directory: " + System.getProperty("user.dir"));
        System.out.println("Reading from: " + INPUT_PATH);

        try (BufferedReader reader = Files.newBufferedReader(inputPath);
             BufferedWriter writer = Files.newBufferedWriter(outputPath)) {

            String lineContent;
            int testNumber = 1;
            while ((lineContent = reader.readLine()) != null) {
                System.out.printf("Test Case %d: %s%n", testNumber, lineContent);

                CharStream stream = CharStreams.fromString(lineContent);
                MIDL1Lexer midlLexer = new MIDL1Lexer(stream);
                CommonTokenStream tokenStream = new CommonTokenStream(midlLexer);
                MIDL1Parser midlParser = new MIDL1Parser(tokenStream);
                ParseTree parseTree = midlParser.specification();
                My_ASTVisitor visitor = new My_ASTVisitor();
                visitor.visit(parseTree);

                System.out.println("AST Parse Tree:\n" + visitor.astParseTree);
                System.out.println("===========================================================");

                writer.write("===========================================================\n");
                writer.write(String.format("Test Case %d: %s%n", testNumber, lineContent));
                writer.write("AST Parse Tree:\n");
                writer.write(visitor.astParseTree + "\n");
                testNumber++;
            }
        } catch (IOException e) {
            System.err.println("File handling error: " + e.getMessage());
        }
    }
}
