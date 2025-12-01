// File: VariableExpr.java
package expressivo;


/**
* Representation of a variable.
*
* AF(name) = the variable named 'name'
* RI: name != null && name.length() > 0
*/
public final class VariableExpr implements Expression {
private final String name;


public VariableExpr(String name) {
if (name == null) throw new NullPointerException("name");
this.name = name;
checkRep();
}


private void checkRep() {
assert name != null;
assert name.length() > 0;
}


@Override
public String toString() {
return name;
}


@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (!(obj instanceof VariableExpr)) return false;
VariableExpr that = (VariableExpr) obj;
return this.name.equals(that.name);
}


@Override
public int hashCode() {
// avoid instanceof; base only on name
return name.hashCode();
}
}