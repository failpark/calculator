package operation;

public final class Division extends Operation {

	@Override
	public CalculationResult calculate(double operand1, double operand2) {
		double result = operand1 / operand2;
		return CalculationResult.success(result);
	}

	@Override
	public String getSymbol() {
		return "/";
	}

	/**
	 * Overrides base validation to add division-by-zero check.
	 * Demonstrates method overriding and calling parent implementation.
	 */
	@Override
	protected CalculationResult validateOperands(double operand1, double operand2) {
		CalculationResult baseValidation = super.validateOperands(operand1, operand2);
		if (!baseValidation.isValid()) {
			return baseValidation;
		}

		if (operand2 == 0.0) {
			return CalculationResult.failure("Division by zero is not allowed");
		}

		return CalculationResult.success(0.0);
	}
}