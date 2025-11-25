package calc;

import java.util.Stack;

public class Calculator {

    /**
     * Stack to hold operands in RPN order
     */
    private Stack<Integer> stack;

    /**
     * Current number being entered by the user
     */
    private String currentEntry;

    /**
     * Flag indicating whether the user is currently entering a number
     */
    private boolean isEnteringNumber;

    /**
     * The last operator that was pressed, or '\0' if none
     * Used to determine if consecutive operators should chain
     */
    private char lastOperator;

    /**
     * Constructor initializes the calculator with an empty stack
     * and no current entry.
     */
    public Calculator() {
        stack = new Stack<>();
        currentEntry = "";
        isEnteringNumber = false;
        lastOperator = '\0';
    }

    /**
     * Get the current display value
     * 
     * @return The string to display on the calculator screen
     */
    public String getDisplay() {
        if (isEnteringNumber && !currentEntry.isEmpty()) {
            return currentEntry;
        } else if (!stack.isEmpty()) {
            return String.valueOf(stack.peek());
        } else {
            return "0";
        }
    }

    /**
     * Handle a digit button press (0-9)
     * 
     * @param digit The digit that was pressed
     */
    public void pressDigit(int digit) {
        currentEntry += digit;
        isEnteringNumber = true;
        lastOperator = '\0';
    }

    /**
     * Handle the dot/enter button press
     * Pushes the current entry onto the stack
     */
    public void pressDot() {
        if (isEnteringNumber && !currentEntry.isEmpty()) {
            int value = Integer.parseInt(currentEntry);
            stack.push(value);
            currentEntry = "";
            isEnteringNumber = false;
        }
        lastOperator = '\0';
    }

    /**
     * Handle an operator button press (+, -, *, /)
     *
     * @param operator The operator character
     */
    public void pressOperator(char operator) {
        // Check if we have enough operands to execute the operation
        int operandCount = stack.size();
        if (isEnteringNumber && !currentEntry.isEmpty()) {
            operandCount++; // Will have one more after pushing current entry
        }

        // If we don't have at least 2 operands, ignore the operator
        // Stay in entering mode to allow continued number entry
        if (operandCount < 2) {
            lastOperator = '\0';
            return;
        }

        // Push current entry if we're entering a number
        if (isEnteringNumber && !currentEntry.isEmpty()) {
            int value = Integer.parseInt(currentEntry);
            stack.push(value);
            currentEntry = "";
            isEnteringNumber = false;
        }

        // If last operator was the SAME operator and we have multiple values on stack,
        // apply operator to ALL remaining values on the stack
        if (lastOperator == operator && stack.size() >= 2) {
            while (stack.size() > 1) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = 0;

                switch (operator) {
                    case '+':
                        result = operand1 + operand2;
                        break;
                    case '-':
                        result = operand1 - operand2;
                        break;
                    case '*':
                        result = operand1 * operand2;
                        break;
                    case '/':
                        if (operand2 != 0) {
                            result = operand1 / operand2;
                        } else {
                            // Handle division by zero - push operands back
                            stack.push(operand1);
                            stack.push(operand2);
                            lastOperator = operator;
                            return;
                        }
                        break;
                }

                stack.push(result);
            }
        } else {
            // Execute the operation with top 2 operands only
            if (stack.size() >= 2) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = 0;

                switch (operator) {
                    case '+':
                        result = operand1 + operand2;
                        break;
                    case '-':
                        result = operand1 - operand2;
                        break;
                    case '*':
                        result = operand1 * operand2;
                        break;
                    case '/':
                        if (operand2 != 0) {
                            result = operand1 / operand2;
                        } else {
                            // Handle division by zero - push operands back
                            stack.push(operand1);
                            stack.push(operand2);
                            lastOperator = operator;
                            return;
                        }
                        break;
                }

                stack.push(result);
            }
        }

        lastOperator = operator;
    }

    /**
     * Handle the clear button press
     * Clears the calculator state
     */
    public void pressClear() {
        stack.clear();
        currentEntry = "";
        isEnteringNumber = false;
        lastOperator = '\0';
    }

    /**
     * Handle the plus/minus button press
     * Toggles the sign of the current number
     */
    public void pressPlusMinus() {
        if (isEnteringNumber && !currentEntry.isEmpty()) {
            // Negate current entry, push it, and start fresh
            int value = Integer.parseInt(currentEntry);
            value = -value;
            stack.push(value);
            currentEntry = "";
            isEnteringNumber = false;
        } else if (!stack.isEmpty()) {
            // Toggle sign of top of stack
            int value = stack.pop();
            value = -value;
            stack.push(value);
        }
        lastOperator = '\0';
    }
}
