package expressivo;

/**
 * An immutable data type representing a polynomial expression of:
 *   + and *
 *   nonnegative integers and floating-point numbers
 *   variables (case-sensitive nonempty strings of letters)
 * 
 * PS3 instructions: this is a required ADT interface.
 * You MUST NOT change its name or package or the names or type signatures of existing methods.
 * You may add additional methods or strengthen documentation.
 */
public interface Expression {

    // Datatype definition
    // Expression = Number(n: double)
    //            + Variable(name: String)
    //            + Plus(left: Expression, right: Expression)
    //            + Times(left: Expression, right: Expression)
    //
    // Abstraction Function:
    //   AF(e) = the mathematical expression represented by the recursive tree.
    //
    // Rep Invariant:
    //   - Number(n) must be finite, not NaN or infinite.
    //   - Variable names are nonempty letters-only strings.
    //   - For Plus and Times, left and right are non-null Expressions.
    //
    // Safety from rep exposure:
    //   - All implementing classes must be immutable.
    //   - Constructors must defensively copy inputs.
    
    /**
     * Parse an expression.
     */
    public static Expression parse(String input) {
        throw new RuntimeException("unimplemented");
        // later: return Parser.parse(input);
    }

    @Override 
    public String toString();

    @Override
    public boolean equals(Object thatObject);

    @Override
    public int hashCode();
}
