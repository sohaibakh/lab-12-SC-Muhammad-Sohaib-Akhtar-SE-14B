// File: BinaryExpr.java
package expressivo;


/**
* Helper abstract class for binary operators. Not part of the public API.
* Stores left and right subexpressions.
*/
abstract class BinaryExpr implements Expression {
protected final Expression left;
protected final Expression right;


BinaryExpr(Expression left, Expression right) {
if (left == null || right == null) throw new NullPointerException();
this.left = left;
this.right = right;
checkRep();
}


private void checkRep() {
assert left != null;
assert right != null;
}
}