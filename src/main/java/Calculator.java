import operation.CalculationResult;
import operation.Operation;
import operation.OperationFactory;

public final class Calculator {

	/**
	 * Performs calculation using polymorphic operation instances.
	 */
	public CalculationResult calculate(double operand1, String operatorSymbol, double operand2) {
		try {
			Operation operation = OperationFactory.createOperation(operatorSymbol);
			return operation.execute(operand1, operand2);
		} catch (IllegalArgumentException e) {
			return CalculationResult.failure("Unknown operator: " + operatorSymbol);
		}
	}

	public CalculationResult add(double operand1, double operand2) {
		return calculate(operand1, "+", operand2);
	}

	public CalculationResult subtract(double operand1, double operand2) {
		return calculate(operand1, "-", operand2);
	}

	public CalculationResult multiply(double operand1, double operand2) {
		return calculate(operand1, "*", operand2);
	}

	public CalculationResult divide(double dividend, double divisor) {
		return calculate(dividend, "/", divisor);
	}
}