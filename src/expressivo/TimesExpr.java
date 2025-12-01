// File: TimesExpr.java
package expressivo;


/**
* Representation of a binary product: (left * right)
*/
public final class TimesExpr extends BinaryExpr {
public TimesExpr(Expression left, Expression right) {
super(left, right);
}


@Override
public String toString() {
return "(" + left.toString() + " * " + right.toString() + ")";
}


@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (!(obj instanceof TimesExpr)) return false;
TimesExpr that = (TimesExpr) obj;
return this.left.equals(that.left) && this.right.equals(that.right);
}


@Override
public int hashCode() {
int h = 19;
h = 31 * h + left.hashCode();
h = 31 * h + right.hashCode();
return h + 2;
}
}