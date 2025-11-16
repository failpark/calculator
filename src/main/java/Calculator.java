/**
 * Core calculator logic.
 * Pure computation - no I/O dependencies.
 */
public final class Calculator {

	public CalculationResult add(double operand1, double operand2) {
		return CalculationResult.success(operand1 + operand2);
	}

	public CalculationResult subtract(double operand1, double operand2) {
		return CalculationResult.success(operand1 - operand2);
	}

	public CalculationResult multiply(double operand1, double operand2) {
		return CalculationResult.success(operand1 * operand2);
	}

	public CalculationResult divide(double dividend, double divisor) {
		if (divisor == 0.0) {
			return CalculationResult.failure("Division by zero is not allowed");
		}
		return CalculationResult.success(dividend / divisor);
	}
}