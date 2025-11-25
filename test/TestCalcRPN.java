package test;

import org.junit.Test;

import calc.CalculatorFace;

public class TestCalcRPN extends TestCalcAbs {

    @Test
    public void oneOp() {
        testSequence("1.1+", new String[] { "2" });
    }

    @Test
    public void oneOp2() {
        testSequence("1.3+", new String[] { "4" });
    }

    @Test
    public void oneOp3() {
        testSequence("13.93+", new String[] { "106" });
    }

    @Test
    public void oneOp4() {
        testSequence("13.0*", new String[] { "0" });
    }

    @Test
    public void oneOp5() {
        testSequence("13.0*", new String[] { "0" });
    }

    @Test
    public void trailingDot() {
        testSequence("1.3.+", new String[] { "4" });
    }

    @Test
    public void stackedOps() {
        testSequence("5.2.8+*", new String[] { "50" });
    }

    @Test
    public void stackedOps2() {
        testSequence("5.8.3-*", new String[] { "25" });
    }

    @Test
    public void stackedOpsZero() {
        testSequence("5.13.0*+", new String[] { "5" });
    }

    @Test
    public void sequentialOps() {
        testSequence("5.2+8*", new String[] { "56" });
    }

    @Test
    public void sequentialOps2() {
        testSequence("15.2+8*", new String[] { "136" });
    }

    @Test
    public void sequentialOpsZero() {
        testSequence("15.2+0*", new String[] { "0" });
    }

    @Test
    public void division() {
        testSequence("16.9+5/", new String[] { "5" });
    }

    @Test
    public void divisionTruncate() {
        testSequence("16.12+5/", new String[] { "5" });
    }

    @Test
    public void divisionOfNotByZero() {
        testSequence("16.0.2/", new String[] { "0" });
    }

    @Test
    public void divisionOfNotByZero2() {
        testSequence("12.4.0.2/+/", new String[] { "3" });
    }

    @Test
    public void inlineClear() {
        testSequence("5C12.3-", new String[] { "9" });
    }

    @Test
    public void inlineClear2() {
        testSequence("5.1.6.3+C2.1+", new String[] { "3" });
    }

    @Test
    public void fullReset() {
        testSequence("5.1.6.3+C2+1", new String[] { "21" });
    }

    @Test
    public void fullReset2() {
        testSequence("5.1.6.3+C2+1.3-", new String[] { "18" });
    }

    @Test
    public void opFirst() {
        testSequence("+5*2.3+", new String[] { "55" });
    }

    @Test
    public void pmEntry() {
        testSequence("3" + CalculatorFace.PLUS_MINUS, new String[] { "-3" });
    }

    @Test
    public void pmTwoDigit() {
        testSequence("35" + CalculatorFace.PLUS_MINUS, new String[] { "-35" });
    }

    @Test
    public void pmPushes() {
        testSequence("3" + CalculatorFace.PLUS_MINUS + "5", new String[] { "5" });
    }

    @Test
    public void pmPushesUse() {
        testSequence("3" + CalculatorFace.PLUS_MINUS + "5+", new String[] { "2" });
    }

    @Test
    public void pmPops() {
        testSequence("3." + CalculatorFace.PLUS_MINUS + "5+", new String[] { "2" });
    }

    @Test
    public void pmSecondEntry() {
        testSequence("3.5" + CalculatorFace.PLUS_MINUS, new String[] { "-5" });
    }

    @Test
    public void pmSecondEntryUse() {
        testSequence("3.5" + CalculatorFace.PLUS_MINUS + "+", new String[] { "-2" });
    }

    @Test
    public void pmPopsResult() {
        testSequence("3.5+" + CalculatorFace.PLUS_MINUS, new String[] { "-8" });
    }

    @Test
    public void pmTwiceResult() {
        testSequence("3.5+" + CalculatorFace.PLUS_MINUS + CalculatorFace.PLUS_MINUS, new String[] { "8" });
    }

    @Test
    public void subtraction() {
        testSequence("10.3-", new String[] { "7" });
    }

    @Test
    public void subtractionLarger() {
        testSequence("3.10-", new String[] { "-7" });
    }

    @Test
    public void subtractionSequential() {
        testSequence("20.5-3-", new String[] { "12" });
    }

    @Test
    public void subtractionZero() {
        testSequence("5.0-", new String[] { "5" });
    }

    @Test
    public void divisionByZero() {
        testSequence("5.0/", new String[] { "0", "5" });
    }

    @Test
    public void divisionByZeroKeepsStack() {
        testSequence("12.0/3+", new String[] { "3", "12" });
    }

    @Test
    public void multipleAdditions() {
        testSequence("1.2.3.4+5", new String[] { "5" });
    }

    @Test
    public void complexExpression() {
        testSequence("15.7.1.1.+--", new String[] { "10" });
    }

    @Test
    public void multiplicationChain() {
        testSequence("2.3.4**", new String[] { "24" });
    }

    @Test
    public void mixedOperations() {
        testSequence("10.5.3*-", new String[] { "-5" });
    }

    @Test
    public void mixedOperations2() {
        testSequence("100.10.5/+", new String[] { "102" });
    }

    @Test
    public void largeNumbers() {
        testSequence("999.111+", new String[] { "1110" });
    }

    @Test
    public void largeMultiplication() {
        testSequence("100.100*", new String[] { "10000" });
    }

    @Test
    public void zeroAddition() {
        testSequence("0.0+", new String[] { "0" });
    }

    @Test
    public void zeroMultiplication() {
        testSequence("0.0*", new String[] { "0" });
    }

    @Test
    public void clearAfterOperation() {
        testSequence("5.3+C", new String[] { "0" });
    }

    @Test
    public void clearDuringEntry() {
        testSequence("12C5", new String[] { "5" });
    }

    @Test
    public void singleDigit() {
        testSequence("7", new String[] { "7" });
    }

    @Test
    public void multiDigitEntry() {
        testSequence("123", new String[] { "123" });
    }

    @Test
    public void dotPushesValue() {
        testSequence("42.", new String[] { "42" });
    }

    @Test
    public void multipleDots() {
        testSequence("5...3", new String[] { "3" });
    }

    @Test
    public void negativeResult() {
        testSequence("3.7-", new String[] { "-4" });
    }

    @Test
    public void pmOnZero() {
        testSequence("0" + CalculatorFace.PLUS_MINUS, new String[] { "0" });
    }

    @Test
    public void pmOnNegative() {
        testSequence("5.10-" + CalculatorFace.PLUS_MINUS, new String[] { "5" });
    }

    @Test
    public void complexRPN() {
        testSequence("5.1.2.+.4.*+3.-", new String[] { "14" });
    }

    @Test
    public void divisionTruncation() {
        testSequence("7.2/", new String[] { "3" });
    }

    @Test
    public void divisionExact() {
        testSequence("20.4/", new String[] { "5" });
    }

    @Test
    public void operatorWithoutEnoughOperands() {
        testSequence("5+", new String[] { "5" });
    }

    @Test
    public void operatorOnEmptyStack() {
        testSequence("+", new String[] { "0" });
    }

    @Test
    public void sequentialClears() {
        testSequence("5.3+CC", new String[] { "0" });
    }

    @Test
    public void pmAfterClear() {
        testSequence("5C3" + CalculatorFace.PLUS_MINUS, new String[] { "-3" });
    }

    @Test
    public void threeNumberStack() {
        testSequence("1.2.3++", new String[] { "6" });
    }

    @Test
    public void fourNumberStack() {
        testSequence("1.2.3.4++", new String[] { "10" });
    }

    @Test
    public void longChainOperations() {
        testSequence("2.2.2.2.**", new String[] { "16" });
    }

    @Test
    public void mixedPmAndOps() {
        testSequence("5" + CalculatorFace.PLUS_MINUS + ".3+", new String[] { "-2" });
    }

    @Test
    public void pmBeforeAndAfterOp() {
        testSequence("10" + CalculatorFace.PLUS_MINUS + ".5" + CalculatorFace.PLUS_MINUS + "+", new String[] { "-15" });
    }
}