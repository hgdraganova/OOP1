package spreadsheet;
/**
 * Represents a subtraction operation.
 * Implements the Operation interface.
 */
public class Subtraction implements Operation {
    /**
     * Subtracts the second number from the first.
     *
     * @param a first operand
     * @param b second operand
     * @return result of a - b
     */
    public double calculate(double a, double b) {
        return a - b;
    }
}
