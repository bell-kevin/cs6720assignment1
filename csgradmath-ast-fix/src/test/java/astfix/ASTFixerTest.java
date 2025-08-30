package astfix;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.BinaryExpr;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link ASTFixer}.
 *
 * <p>The tests parse a temporary copy of {@code CSGradMath.java}, run
 * {@code ASTFixer} on it, then assert that the resulting AST contains the
 * expected changes.</p>
 */
public class ASTFixerTest {

    @Test
    public void testFixesAddAndSubtractMethods() throws Exception {
        Path original = Path.of("src/main/java/assignment/CSGradMath.java");
        Path tempDir = Files.createTempDirectory("astfix");
        Path copy = tempDir.resolve("CSGradMath.java");
        Files.copy(original, copy);

        // Run the ASTFixer against the temporary copy.
        ASTFixer.main(new String[]{copy.toString()});

        Path fixedFile = tempDir.resolve("CSGradMath.fixed.java");
        CompilationUnit cu = StaticJavaParser.parse(fixedFile);

        boolean hasSumAssignment = cu.findFirst(AssignExpr.class, ae ->
                ae.getTarget().toString().equals("sum")
                        && ae.getValue().isBinaryExpr()
                        && ae.getValue().asBinaryExpr().getOperator() == BinaryExpr.Operator.PLUS
                        && ae.getValue().asBinaryExpr().getLeft().toString().equals("a")
                        && ae.getValue().asBinaryExpr().getRight().toString().equals("b")
        ).isPresent();

        assertTrue("Expected to find 'sum = a + b;'", hasSumAssignment);

        boolean hasAnsMinusOne = cu.findFirst(AssignExpr.class, ae ->
                ae.getTarget().toString().equals("ans")
                        && ae.getValue().isBinaryExpr()
                        && ae.getValue().asBinaryExpr().getOperator() == BinaryExpr.Operator.MINUS
                        && ae.getValue().asBinaryExpr().getLeft().toString().equals("ans")
                        && ae.getValue().asBinaryExpr().getRight().isIntegerLiteralExpr()
                        && ae.getValue().asBinaryExpr().getRight().asIntegerLiteralExpr().asInt() == 1
        ).isPresent();

        assertFalse("Unexpected 'ans = ans - 1;' statement", hasAnsMinusOne);
    }
}

