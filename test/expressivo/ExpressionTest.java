package expressivo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Comprehensive tests for the Expression ADT.
 * Covers numbers, variables, operators, structure, hashing, and parsing.
 */
public class ExpressionTest {

    /* ---------------------------------------------------------
     * 1. Number equality + toString normalization
     * --------------------------------------------------------- */
    @Test
    public void testNumberNormalization() {
        Expression n1 = new NumberExpr(2);
        Expression n2 = new NumberExpr(2.0);

        assertEquals("2", n1.toString());
        assertEquals(n1, n2);
        assertEquals(n1.hashCode(), n2.hashCode());
    }

    /* ---------------------------------------------------------
     * 2. Variable equality and inequality
     * --------------------------------------------------------- */
    @Test
    public void testVariableEquality() {
        Expression x1 = new VariableExpr("x");
        Expression x2 = new VariableExpr("x");
        Expression y = new VariableExpr("y");

        assertEquals(x1, x2);
        assertNotEquals(x1, y);
    }

    /* ---------------------------------------------------------
     * 3. Plus structure + toString
     * --------------------------------------------------------- */
    @Test
    public void testPlusStructure() {
        Expression e = new PlusExpr(new NumberExpr(1), new VariableExpr("x"));
        assertEquals("(1 + x)", e.toString());
    }

    /* ---------------------------------------------------------
     * 4. Plus structural equality
     * --------------------------------------------------------- */
    @Test
    public void testPlusStructuralEquality() {
        Expression e1 = new PlusExpr(new NumberExpr(1), new VariableExpr("x"));
        Expression e2 = new PlusExpr(new NumberExpr(1.0), new VariableExpr("x"));

        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    /* ---------------------------------------------------------
     * 5. Different grouping must NOT be equal
     * --------------------------------------------------------- */
    @Test
    public void testGroupingInequality() {
        Expression leftGroup =
                new PlusExpr(
                        new PlusExpr(new NumberExpr(3), new NumberExpr(4)),
                        new NumberExpr(5));

        Expression rightGroup =
                new PlusExpr(
                        new NumberExpr(3),
                        new PlusExpr(new NumberExpr(4), new NumberExpr(5)));

        assertNotEquals(leftGroup, rightGroup);
    }

    /* ---------------------------------------------------------
     * 6. Times equality and structure
     * --------------------------------------------------------- */
    @Test
    public void testTimesStructure() {
        Expression e = new TimesExpr(new VariableExpr("x"), new NumberExpr(3));
        assertEquals("(x * 3)", e.toString());
    }

    /* ---------------------------------------------------------
     * 7. Mixed expression: (x * 2) + 5
     * --------------------------------------------------------- */
    @Test
    public void testMixedExpression() {
        Expression e =
                new PlusExpr(
                        new TimesExpr(new VariableExpr("x"), new NumberExpr(2)),
                        new NumberExpr(5));

        assertEquals("((x * 2) + 5)", e.toString());
    }

    /* ---------------------------------------------------------
     * 8.test case you can add to your ExpressionTest.java.
     * --------------------------------------------------------- */
    @Test
    public void testNestedTimesAndPlus() {
        // Expression: (x * 3) + (y * 4)
        Expression e = new PlusExpr(
                            new TimesExpr(new VariableExpr("x"), new NumberExpr(3)),
                            new TimesExpr(new VariableExpr("y"), new NumberExpr(4))
                       );

        // Check toString
        assertEquals("((x * 3) + (y * 4))", e.toString());

        // Check equality with same structure
        Expression e2 = new PlusExpr(
                            new TimesExpr(new VariableExpr("x"), new NumberExpr(3.0)),
                            new TimesExpr(new VariableExpr("y"), new NumberExpr(4.0))
                        );
        assertEquals(e, e2);
        assertEquals(e.hashCode(), e2.hashCode());

        // Check inequality with different structure
        Expression e3 = new PlusExpr(
                            new TimesExpr(new NumberExpr(3), new VariableExpr("x")),
                            new TimesExpr(new VariableExpr("y"), new NumberExpr(4))
                        );
        assertNotEquals(e, e3);
    }
}
