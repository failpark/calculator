package operation;

/**
 * Factory class for creating Operation instances.
 * Demonstrates the Factory Pattern for object creation.
 */
public final class OperationFactory {

	/**
	 * Creates the appropriate Operation instance based on the operator symbol.
	 */
	public static Operation createOperation(String operatorSymbol) {
		if (operatorSymbol == null) {
			throw new IllegalArgumentException("Operator symbol cannot be null");
		}

		return switch (operatorSymbol.trim()) {
			case "+" -> new Addition();
			case "-" -> new Subtraction();
			case "*" -> new Multiplication();
			case "/" -> new Division();
			default -> throw new IllegalArgumentException("Unsupported operator: " + operatorSymbol);
		};
	}

	/**
	 * Checks if the given operator symbol is supported.
	 */
	public static boolean isSupported(String operatorSymbol) {
		try {
			createOperation(operatorSymbol);
			return true;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}

	/**
	 * Private constructor to prevent instantiation.
	 * Factory classes should not be instantiated.
	 */
	private OperationFactory() {
		throw new UnsupportedOperationException("Factory classes cannot be instantiated");
	}
}