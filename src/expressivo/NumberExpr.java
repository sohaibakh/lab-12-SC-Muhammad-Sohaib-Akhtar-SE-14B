package expressivo;


/**
* Representation of a numeric literal.
*
* Abstraction function:
* AF(value) = the numeric literal with double value
*
* Rep invariant:
* - value is finite (not NaN, not infinite)
*
* Safety from rep exposure:
* - all fields are private and final; no mutators.
*/
public final class NumberExpr implements Expression {
private final double value;


/**
* Create a NumberExpr with the given value.
*/
public NumberExpr(double value) {
this.value = value;
checkRep();
}


private void checkRep() {
assert !Double.isNaN(value);
assert !Double.isInfinite(value);
}


@Override
public String toString() {
// Print integers without decimal point when exact
if (value == Math.rint(value)) {
return String.valueOf((long) value);
}
return Double.toString(value);
}


@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (!(obj instanceof NumberExpr)) return false;
NumberExpr that = (NumberExpr) obj;
return Double.compare(this.value, that.value) == 0;
}


@Override
public int hashCode() {
// Must not use instanceof; rely only on value's bits
long bits = Double.doubleToLongBits(value);
return (int) (bits ^ (bits >>> 32));
}
}