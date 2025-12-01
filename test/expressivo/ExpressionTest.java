// File: ExpressionTest.java
package expressivo;


import org.junit.Test;
import static org.junit.Assert.*;


/**
* Basic tests for the Expression ADT.
* Add more partitions as needed.
*/
public class ExpressionTest {


@Test
public void testNumberToStringAndEquality() {
Expression n1 = new NumberExpr(1);
Expression n2 = new NumberExpr(1.0);
assertEquals("1", n1.toString());
assertEquals(n1, n2);
assertEquals(n1.hashCode(), n2.hashCode());
}


@Test
public void testVariable() {
Expression x = new VariableExpr("x");
Expression y = new VariableExpr("y");
assertEquals("x", x.toString());
assertNotEquals(x, y);
}


@Test
public void testPlusStructureEqualityAndToString() {
Expression e1 = new PlusExpr(new NumberExpr(1), new VariableExpr("x"));
Expression e2 = new PlusExpr(new NumberExpr(1.0), new VariableExpr("x"));
assertEquals(e1.toString(), "(1 + x)");
assertEquals(e1, e2);
}


@Test
public void testDifferentGroupingNotEqual() {
Expression a = new PlusExpr(new NumberExpr(3), new NumberExpr(4));
Expression groupedLeft = new PlusExpr(a, new NumberExpr(5)); // (3+4)+5
Expression groupedRight = new PlusExpr(new NumberExpr(3), new PlusExpr(new NumberExpr(4), new NumberExpr(5))); // 3+(4+5)
assertNotEquals(groupedLeft, groupedRight);
}
}