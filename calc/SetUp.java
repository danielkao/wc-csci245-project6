package calc;

/**
 * SetUp
 * 
 * Class to set up and start the calculator, plus
 * facilities for test-driving the calculator.
 *
 * @author Thomas VanDrunen
 *         CS 245, Wheaton College
 *         June 27, 2014
 */
public class SetUp {

	/**
	 * Method for initializing the calculator internals and
	 * connecting them to the calculator face.
	 * 
	 * @param face The component representing the user interface of
	 *             the calculator.
	 */
	public static void setUpCalculator(CalculatorFace face) {

		Calculator calc = new Calculator();

		// Set up action listeners for digit buttons (0-9)
		for (int i = 0; i <= 9; i++) {
			final int digit = i;
			face.addNumberActionListener(i, e -> {
				calc.pressDigit(digit);
				face.writeToScreen(calc.getDisplay());
			});
		}

		// Set up action listener for dot/enter button
		face.addActionListener('.', e -> {
			calc.pressDot();
			face.writeToScreen(calc.getDisplay());
		});

		// Set up action listeners for operator buttons
		face.addActionListener('+', e -> {
			calc.pressOperator('+');
			face.writeToScreen(calc.getDisplay());
		});

		face.addActionListener('-', e -> {
			calc.pressOperator('-');
			face.writeToScreen(calc.getDisplay());
		});

		face.addActionListener('*', e -> {
			calc.pressOperator('*');
			face.writeToScreen(calc.getDisplay());
		});

		face.addActionListener('/', e -> {
			calc.pressOperator('/');
			face.writeToScreen(calc.getDisplay());
		});

		// Set up action listener for clear button
		face.addActionListener('C', e -> {
			calc.pressClear();
			face.writeToScreen(calc.getDisplay());
		});

		// Set up action listener for plus/minus button
		face.addPlusMinusActionListener(e -> {
			calc.pressPlusMinus();
			face.writeToScreen(calc.getDisplay());
		});

		// Initialize display
		face.writeToScreen(calc.getDisplay());
	}

	/**
	 * This main method is for your testing of your calculator.
	 * It will *not* be used during grading. Any changes you make
	 * to this method will be ignored at grading.
	 */
	public static void main(String[] args) {
		setUpCalculator(new PlainCalculatorFace());
	}

}
