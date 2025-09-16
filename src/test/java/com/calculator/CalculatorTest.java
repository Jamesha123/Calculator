package com.calculator;

import org.junit.jupiter.api.Test;

import com.calculator.Calculator.twoOperator;

import static org.junit.jupiter.api.Assertions.*;


import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.Class;
import javax.swing.JButton;

class CalculatorTest {
    private static Calculator classUnderTest;
    private static CalculatorUI calculatorUI;

    @BeforeAll
    public static void setUp() {
        classUnderTest = new Calculator();
        calculatorUI = new CalculatorUI();
    }

    @DisplayName("Tests the square function")
    @Test
    void testSquare() {
        double num = 5.0;
        assertEquals(num*num, classUnderTest.calcScience(Calculator.singleOperator.square, num));
    }

    @DisplayName("Tests the square root function")
    @Test
    void testSquareRoot() {
        double num = 9.0;
        assertEquals(Math.sqrt(num), classUnderTest.calcScience(Calculator.singleOperator.squareRoot, num));
    }

    @DisplayName("Tests the 1/x function")
    @Test
    void testOneDividedBy() {
        double num = 2.0;
        assertEquals(1/num, classUnderTest.calcScience(Calculator.singleOperator.oneDevidedBy, num));
    }

    @DisplayName("Tests the cosine function in degrees")
    @Test
    void testCos() {
        double num = 45.0;
        assertEquals(Math.cos(num), classUnderTest.calcScience(Calculator.singleOperator.cos, num));
    }

    @DisplayName("Tests the sine function in degrees")
    @Test
    void testSin() {
        double num = 30.0;
        assertEquals(Math.sin(num), classUnderTest.calcScience(Calculator.singleOperator.sin, num));
    }

    @DisplayName("Tests the tangent function in degrees")
    @Test
    void testTan() {
        double num = 60.0;
        assertEquals(Math.tan(num), classUnderTest.calcScience(Calculator.singleOperator.tan, num));
    }

    @DisplayName("Tests whether an error is thrown if a null mode is passed")
    @Test
    void testThrowError() {
        assertThrows(Error.class, () -> classUnderTest.calcScience(null, 10.0));
    }

    /*****************************
     * actionPerformed() unit test
     *****************************/
    @DisplayName("Test 1: Test if a number button was pressed and written to text")
    @Test
    void testNumberButtons() throws Exception {
        // Access private variables 
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);
        // call actionPerformed and mimic button 5 press
        calculatorUI.actionPerformed(new ActionEvent(jButtons[5], ActionEvent.ACTION_PERFORMED, ""));
        // if 5 is press then 5 should be in text
        assertEquals("5", text.getText());
    }

    @DisplayName("Test 2: Test if add button works correctly")
    @Test
    void testAddButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("add");
        field.setAccessible(true);
        JButton add = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("equal");
        field.setAccessible(true);
        JButton equal = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);

        // 1 is pressed into the calculator
        calculatorUI.actionPerformed(new ActionEvent(jButtons[1], ActionEvent.ACTION_PERFORMED, ""));
        // Addition button is pressed
        calculatorUI.actionPerformed(new ActionEvent(add, ActionEvent.ACTION_PERFORMED, ""));
        // 2 is pressed into the calculator
        calculatorUI.actionPerformed(new ActionEvent(jButtons[2], ActionEvent.ACTION_PERFORMED, ""));
        // Equal button is pressed
        calculatorUI.actionPerformed(new ActionEvent(equal, ActionEvent.ACTION_PERFORMED, ""));
        // Expected 3.0 on display
        assertEquals("3.0", text.getText());
    }

    @DisplayName("Test 3: Test if subtraction button works")
    @Test
    void testSubtractionButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("sub");
        field.setAccessible(true);
        JButton sub = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("equal");
        field.setAccessible(true);
        JButton equal = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);
        
        calculatorUI.actionPerformed(new ActionEvent(jButtons[5], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(sub, ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(jButtons[3], ActionEvent.ACTION_PERFORMED, "")); 
        calculatorUI.actionPerformed(new ActionEvent(equal, ActionEvent.ACTION_PERFORMED, ""));

        assertEquals("2.0", text.getText());
    }

    @DisplayName("Test 4: Test if division button works")
    @Test
    void testDivisionButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("div");
        field.setAccessible(true);
        JButton div = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("equal");
        field.setAccessible(true);
        JButton equal = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);

        calculatorUI.actionPerformed(new ActionEvent(jButtons[8], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(div, ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(jButtons[2], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(equal, ActionEvent.ACTION_PERFORMED, ""));
        assertEquals("4.0", text.getText());
    }

    @DisplayName("Test 5: Test if multiplcation button works")
    @Test
    void testMultiplicationButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("mult");
        field.setAccessible(true);
        JButton mult = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("equal");
        field.setAccessible(true);
        JButton equal = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);

        calculatorUI.actionPerformed(new ActionEvent(jButtons[1], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(jButtons[1], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(mult, ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(jButtons[2], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(equal, ActionEvent.ACTION_PERFORMED, ""));
        assertEquals("22.0", text.getText());
    }

    @DisplayName("Test 6: Test if the dot button works")
    @Test
    void testDotButon() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("dot");
        field.setAccessible(true);
        JButton dot = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);

        calculatorUI.actionPerformed(new ActionEvent(jButtons[3], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(dot, ActionEvent.ACTION_PERFORMED, ""));
        assertEquals("3.", text.getText());
    }

    @DisplayName("Test 7: test if the sqr button works")
    @Test
    void testSqrButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("cancel");
        field.setAccessible(true);
        JButton cancel = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("sqr");
        field.setAccessible(true);
        JButton sqr = (JButton) field.get(calculatorUI);
        field.setAccessible(true);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);
        
        calculatorUI.actionPerformed(new ActionEvent(cancel, ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(jButtons[3], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(sqr, ActionEvent.ACTION_PERFORMED, ""));
        assertEquals("9.0", text.getText());
    }

    @DisplayName("Test 8: Test if cancel button works")
    @Test
    void testCancelButton() throws Exception {
        Class cls = calculatorUI.getClass();
        Field field = cls.getDeclaredField("jButtons");
        field.setAccessible(true);
        JButton jButtons[] = (JButton[]) field.get(calculatorUI);
        field = cls.getDeclaredField("cancel");
        field.setAccessible(true);
        JButton cancel = (JButton) field.get(calculatorUI);
        field = cls.getDeclaredField("text");
        field.setAccessible(true);
        JTextArea text = (JTextArea) field.get(calculatorUI);

        calculatorUI.actionPerformed(new ActionEvent(jButtons[1], ActionEvent.ACTION_PERFORMED, ""));
        calculatorUI.actionPerformed(new ActionEvent(cancel, ActionEvent.ACTION_PERFORMED, ""));
        assertEquals("", text.getText());
    }



    /************************************************************************************************/
    /*****************************
     * twoOpOperations() unit test
     *****************************/
    @DisplayName("Test 1: 1 + 2 = 3")
    @Test
    void test1TwoOpOperations() throws Exception {
        // Access to the private method
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        // Use a function in Calculator to set num1, num2, and mode
        classUnderTest.setNumUsedForTesting(1.0, 2.0, twoOperator.add);
        assertEquals(3.0, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 2: 1 + 3 * 5 = 6")
    @Test
    void test2TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(1.0, 2.0, twoOperator.add);
        Double num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 2.0, twoOperator.multiply);
        assertEquals(6.0, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 3: 6 + 2 - 3 * 4 / 5 = 4")
    @Test
    void test3TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(6.0, 2.0, twoOperator.add);
        Double num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 3.0, twoOperator.subtract);
        num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 4.0, twoOperator.multiply);
        num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 5.0, twoOperator.divide);
        assertEquals(4.0, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 4: 1 - 2 + 7 / 3 = 2")
    @Test
    void test4TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(1.0, 2.0, twoOperator.subtract);
        Double num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 7.0, twoOperator.add);
        num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 3.0, twoOperator.divide);
        assertEquals(2.0, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 5: sqrt(40 x 40) = 40")
    @Test
    void test5TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(40.0, 40.0, twoOperator.multiply);
        Double num = (Double) method.invoke(classUnderTest);
        assertEquals(40.0, classUnderTest.calcScience(Calculator.singleOperator.squareRoot, num));
    }
    @DisplayName("Test 6: 2 / 0 = NaN")
    @Test
    void test6TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(2.0, 0.0, twoOperator.divide);
        assertEquals(Double.NaN, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 7: 0 / 2 = 0")
    @Test
    void test7TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(0.0, 2.0, twoOperator.divide);
        assertEquals(0.0, (Double) method.invoke(classUnderTest));
    }
    @DisplayName("Test 8: 0 * 2 / 0 = NaN")
    @Test
    void test8TwoOpOperations() throws Exception {
        Method method = classUnderTest.getClass().getDeclaredMethod("twoOpOperations", new Class<?>[0]);
        method.setAccessible(true);
        classUnderTest.setNumUsedForTesting(0.0, 2.0, twoOperator.multiply);
        Double num = (Double) method.invoke(classUnderTest);
        classUnderTest.setNumUsedForTesting(num, 0.0, twoOperator.divide);
        assertEquals(Double.NaN, (Double) method.invoke(classUnderTest));
    }
    /*******************************************************************************************************/
    /*****************************
     * twoOpCaller test
     *****************************/
    @DisplayName("Test 1: Test if normal mode returns NaN ")
    @Test
    void test1TwoOpCaller() throws Exception{
        Double num = 3.0;
        classUnderTest.setNumUsedForTesting(0.0,0.0,Calculator.twoOperator.normal);
        assertEquals(Double.NaN, classUnderTest.twoOpCaller(Calculator.twoOperator.normal, num));
      
    }
    @DisplayName("Test 2: Test if twoOpCaller correctly return 4 * 3 = 12")
    @Test
    void test2TwoOpCaller() {
        Double num1 = 4.0;
        Double num2 = 3.0;
        classUnderTest.setNumUsedForTesting(0.0,0.0,Calculator.twoOperator.normal);
        classUnderTest.twoOpCaller(Calculator.twoOperator.multiply, num1);        
        assertEquals(num1 * num2, classUnderTest.twoOpCaller(Calculator.twoOperator.normal, num2));
    }
    /*******************************************************************************************************/
    /*****************************
     * inverse trig function test
     *****************************/
    @DisplayName("Tests the arc sine function")
    @Test
    void testArcSin() {
        double num = 0.5;
        assertEquals(Math.asin(num), classUnderTest.calcScience(Calculator.singleOperator.inverseSin, num));
    }

    @DisplayName("Tests the arc cosine function")
    @Test
    void testArcCos() {
        double num = 0.5;
        assertEquals(Math.acos(num), classUnderTest.calcScience(Calculator.singleOperator.inverseCos, num));
    }

    @DisplayName("Tests the arc tangent function")
    @Test
    void testTanCos() {
        double num = 0.5;
        assertEquals(Math.atan(num), classUnderTest.calcScience(Calculator.singleOperator.inverseTan, num));
    }
    /**************************************************************************************************/
}
