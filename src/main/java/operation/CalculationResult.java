package operation;

/**
 * Represents the result of a calculation operation.
 * Immutable by design.
 */
public final class CalculationResult {
	private final double value;
	private final boolean isValid;
	private final String errorMessage;

	private CalculationResult(double value, boolean isValid, String errorMessage) {
		this.value = value;
		this.isValid = isValid;
		this.errorMessage = errorMessage;
	}

	public static CalculationResult success(double value) {
		return new CalculationResult(value, true, null);
	}

	public static CalculationResult failure(String errorMessage) {
		return new CalculationResult(0.0, false, errorMessage);
	}

	public double getValue() {
		if (!this.isValid()) {
			throw new IllegalStateException("Cannot get value from failed calculation");
		}
		return value;
	}

	public boolean isValid() {
		return this.isValid;
	}

	public String getErrorMessage() {
		return this.errorMessage;
	}
}