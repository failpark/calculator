package operation;

public final class Multiplication extends Operation {

	@Override
	public CalculationResult calculate(double operand1, double operand2) {
		double result = operand1 * operand2;
		return CalculationResult.success(result);
	}

	@Override
	public String getSymbol() {
		return "*";
	}
}