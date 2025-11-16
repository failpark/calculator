import java.util.Scanner;

/**
 * Application entry point.
 */
public final class Main {
	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		Scanner scanner = new Scanner(System.in);

		CalculatorConsole console = new CalculatorConsole(calculator, scanner);
		console.run();
		scanner.close();
	}
}