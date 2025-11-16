package operation;

public final class Addition extends Operation {

	public CalculationResult calculate(double operand1, double operand2) {
		double result = operand1 + operand2;
		return CalculationResult.success(result);
	}

	public String getSymbol() {
		return "+";
	}
}