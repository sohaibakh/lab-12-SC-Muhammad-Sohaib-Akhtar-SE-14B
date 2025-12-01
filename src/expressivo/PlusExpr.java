package expressivo;


/**
* Representation of a binary plus: (left + right)
*
* AF: represents the sum of left and right
* RI: left and right non-null
*/
public final class PlusExpr extends BinaryExpr {
public PlusExpr(Expression left, Expression right) {
super(left, right);
}


@Override
public String toString() {
return "(" + left.toString() + " + " + right.toString() + ")";
}


@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (!(obj instanceof PlusExpr)) return false;
PlusExpr that = (PlusExpr) obj;
return this.left.equals(that.left) && this.right.equals(that.right);
}


@Override
public int hashCode() {
// Do not use instanceof. Combine children hashCodes and a tag.
int h = 17;
h = 31 * h + left.hashCode();
h = 31 * h + right.hashCode();
// add a small class-specific constant tag
return h + 1;
}
}