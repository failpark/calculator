package operation;

/**
 * Abstract base class for all calculator operations.
 */
public abstract class Operation {

	/**
	 * Performs the specific calculation defined by the concrete implementation.
	 */
	public abstract CalculationResult calculate(double operand1, double operand2);

	/**
	 * Returns the symbol representing this operation.
	 * Used for display and factory pattern selection.
	 */
	public abstract String getSymbol();

	/**
	 * Template method that validates operands before calculation.
	 * Subclasses can override for specific validation needs.
	 */
	protected CalculationResult validateOperands(double operand1, double operand2) {
		if (Double.isNaN(operand1) || Double.isNaN(operand2)) {
			return CalculationResult.failure("Invalid operand: NaN not allowed");
		}
		if (Double.isInfinite(operand1) || Double.isInfinite(operand2)) {
			return CalculationResult.failure("Invalid operand: Infinity not allowed");
		}
		return CalculationResult.success(0.0);
	}

	/**
	 * Public method that performs validation before calculation.
	 * This demonstrates the Template Method pattern.
	 */
	public final CalculationResult execute(double operand1, double operand2) {
		CalculationResult validationError = validateOperands(operand1, operand2);
		if (!validationError.isValid()) {
			return validationError;
		}
		return calculate(operand1, operand2);
	}
}