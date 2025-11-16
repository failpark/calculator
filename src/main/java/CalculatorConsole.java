import java.util.Scanner;

/**
 * Console interface for the calculator.
 * Handles all user interaction.
 */
public final class CalculatorConsole {
	private final Calculator calculator;
	private final Scanner scanner;

	public CalculatorConsole(Calculator calculator, Scanner scanner) {
		if (calculator == null) {
			throw new IllegalArgumentException("Calculator cannot be null");
		}
		if (scanner == null) {
			throw new IllegalArgumentException("Scanner cannot be null");
		}
		this.calculator = calculator;
		this.scanner = scanner;
	}

	public void run() {
		System.out.println("=== Basic Calculator ===");
		System.out.println("Operations: +, -, *, /");
		System.out.println("Type 'exit' to quit\n");

		boolean running = true;
		while (running) {
			running = processOneCalculation();
		}

		System.out.println("Calculator terminated.");
	}

	private boolean processOneCalculation() {
		try {
			System.out.print("Enter first operand: ");
			String input1 = scanner.nextLine().trim();

			if (input1.equalsIgnoreCase("exit")) {
				return false;
			}

			double operand1 = parseDouble(input1);

			System.out.print("Enter operator (+, -, *, /): ");
			String operator = scanner.nextLine().trim();

			if (operator.equalsIgnoreCase("exit")) {
				return false;
			}

			System.out.print("Enter second operand: ");
			String input2 = scanner.nextLine().trim();

			if (input2.equalsIgnoreCase("exit")) {
				return false;
			}

			double operand2 = parseDouble(input2);

			CalculationResult result = performOperation(operand1, operator, operand2);
			displayResult(result);

			System.out.println();
			return true;

		} catch (NumberFormatException e) {
			System.err.println("Error: Invalid number format");
			System.out.println();
			return true;
		}
	}

	private double parseDouble(String input) throws NumberFormatException {
		return Double.parseDouble(input);
	}

	private CalculationResult performOperation(double operand1, String operator, double operand2) {
		switch (operator) {
			case "+":
				return calculator.add(operand1, operand2);
			case "-":
				return calculator.subtract(operand1, operand2);
			case "*":
				return calculator.multiply(operand1, operand2);
			case "/":
				return calculator.divide(operand1, operand2);
			default:
				return CalculationResult.failure("Unknown operator: " + operator);
		}
	}

	private void displayResult(CalculationResult result) {
		if (result.isValid()) {
			System.out.println("Result: " + result.getValue());
		} else {
			System.err.println("Error: " + result.getErrorMessage());
		}
	}
}