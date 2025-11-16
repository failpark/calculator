import operation.CalculationResult;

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

			if (this.isExit(input1)) {
				return false;
			}

			double operand1 = parseDouble(input1);

			System.out.print("Enter operator (+, -, *, /): ");
			String operator = scanner.nextLine().trim();

			if (this.isExit(operator)) {
				return false;
			}

			System.out.print("Enter second operand: ");
			String input2 = scanner.nextLine().trim();

			if (this.isExit(input2)) {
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

	private boolean isExit(String input) {
		return input.equalsIgnoreCase("exit");
	}

	private CalculationResult performOperation(double operand1, String operator, double operand2) {
		return calculator.calculate(operand1, operator, operand2);
	}

	private void displayResult(CalculationResult result) {
		if (result.isValid()) {
			System.out.println("Result: " + result.getValue());
		} else {
			System.err.println("Error: " + result.getErrorMessage());
		}
	}
}