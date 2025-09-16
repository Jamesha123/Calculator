package com.calculator;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import static javax.swing.WindowConstants.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * CalculatorUI class that creates and adds buttons, event handling for the buttons, and calls calculator
 * methods and functions for logic when necessary
 * @author Soria, Steckler, Tesic, Metsis
 */

public class CalculatorUI implements ActionListener {
	private final JFrame frame;
	private final JPanel panel;
	private final JTextArea text;
	private final JButton jButtons[], add, sub, mult, div, equal, cancel, sqrRt, sqr, inverse, 
									  cos, sin, tan, inverseCos, inverseSin, inverseTan, signed, dot;
	private final String[] buttonValue = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };
	private final Calculator calc;
	private final PrimitiveOperators primitive;
	private final TrigonometricOperators trig;
	private final CommonFunctions cFunc;

	/**
	 * The main top level GUI of the calculator and it's frame, button, and text area for # display
	 */
	public CalculatorUI() {
		frame = new JFrame("Calculator");
		frame.setResizable(true);
		panel = new JPanel(new GridBagLayout());
		primitive = new PrimitiveOperators();
		trig = new TrigonometricOperators();
		cFunc = new CommonFunctions();
		text = new JTextArea();
		text.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		text.setLayout(new GridBagLayout());
		// allows only int in the text field
		text.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
               char c = e.getKeyChar();
               if ( ((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {
                  e.consume();  // ignore event
               }
            }
         });

		jButtons = new JButton[10];

		for (int i = 0; i < 10; i++) {
			jButtons[i] = new JButton(String.valueOf(i));
			jButtons[i].addActionListener(this);
			jButtons[i].setForeground(Color.BLACK);
			jButtons[i].setBackground(Color.WHITE);
			jButtons[i].setFont(new Font(String.valueOf(i), 0, 20));
		}

		add = primitive.additionButton(this);
		sub = primitive.subButton(this);
		mult = primitive.multiplyButton(this);
		div = primitive.divideButton(this);
		equal = primitive.equalButton(this);
		sqrRt = cFunc.sqrtButton(this);
		sqr = cFunc.sqrButton(this);
		inverse = cFunc.inverseButton(this);
		cancel = cFunc.clearButton(this);
		signed = cFunc.signButton(this);
		dot = cFunc.dotButton(this);
		cos = trig.cosButton(this);
		sin = trig.sinButton(this);
		tan = trig.tanButton(this);
		inverseCos = trig.inverseCosButton(this);
		inverseSin = trig.inverseSinButton(this);
		inverseTan = trig.inverseTanButton(this);

		calc = new Calculator();
	}

	/**
	 * Initializes and sets the frame size, buttons, panels. The main runner method of the UI class.
	 */
	public void init() {
		frame.setSize(450, 400);
		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.add(panel);
		
		calculatorFormatting();

		frame.setVisible(true);
	}

	/**
	 * Event handling implementation for Calculator button pressing
	 * @param e
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		final Object source = e.getSource();
		// check 0-9 and update textfield
		for (int i = 0; i < 10; i++) {
			if (source == jButtons[i]) {
				text.replaceSelection(buttonValue[i]);
				return;
			}
		}
		if (source == add) {
			writer(calc.twoOpCaller(Calculator.twoOperator.add, reader()));
		}
		else if (source == sub) {
			writer(calc.twoOpCaller(Calculator.twoOperator.subtract, reader()));
		}
		else if (source == mult) {
			writer(calc.twoOpCaller(Calculator.twoOperator.multiply, reader()));
		}
		else if (source == div) {
			writer(calc.twoOpCaller(Calculator.twoOperator.divide, reader()));
		}
		else if (source == sqr) {
			writer(calc.calcScience(Calculator.singleOperator.square, reader()));
		}
		else if (source == sqrRt) {
			writer(calc.calcScience(Calculator.singleOperator.squareRoot, reader()));
		}
		else if (source == inverse) {
			writer(calc.calcScience(Calculator.singleOperator.oneDevidedBy, reader()));
		}
		else if (source == cos) {
			writer(calc.calcScience(Calculator.singleOperator.cos, reader()));
		}
		else if (source == sin) {
			writer(calc.calcScience(Calculator.singleOperator.sin, reader()));
		}
		else if (source == tan) {
			writer(calc.calcScience(Calculator.singleOperator.tan, reader()));
		}
		else if (source == inverseCos) {
			writer(calc.calcScience(Calculator.singleOperator.inverseCos, reader()));
		}
		else if (source == inverseSin) {
			writer(calc.calcScience(Calculator.singleOperator.inverseSin, reader()));
		}
		else if (source == inverseTan) {
			writer(calc.calcScience(Calculator.singleOperator.inverseTan, reader()));
		}
		else if (source == signed) {
			writer(calc.calcScience(Calculator.singleOperator.signed, reader()));
		}
		else if (source == dot) {
			String str = String.valueOf(text.getText()) + ".";
			text.setText(str);
		}
		else if (source == equal) {
			writer(calc.calculateEqual(reader()));
		}
		else if (source == cancel) {
			writer(calc.reset());
		}

		// for easy continued calculations/copy
		text.selectAll();
	}


	/**
	 * Helper function that gets the texfield area and updates the number input
	 * @return the updated number
	 */
	public Double reader() {
		Double num;
		String str;
		str = text.getText();
		num = Double.valueOf(str);

		return num;
	}

	/**
	 * Helper function that sets the textfield with the number, and avoids NaN issues
	 * @param num
	 */
	public void writer(final Double num) {
		if (Double.isNaN(num)) {
			text.setText("");
		} else {
			text.setText(Double.toString(num));
		}
	}


	// Helper Function for init that formats the calculator
	private void calculatorFormatting(){
		panel.setBackground(Color.LIGHT_GRAY);
		GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
		c.gridwidth = 5;
		panel.add(text, c);

		c.gridx = 1;
		c.gridy = 3;
		c.gridwidth = 1;
		for (int i = 1; i < 10; i++) {
			panel.add(jButtons[i], c);
			if (c.gridx < 4){
				c.gridx++; 
			}
			if (c.gridx == 4){
				c.gridx = 1;
				c.gridy++;
			}
		}

		c.gridx = 1;
		c.gridy = 6;
		c.gridwidth = 2;
		panel.add(jButtons[0], c);

		// add operand buttons
		c.gridx = 1;
        c.gridy = 1;
		c.gridwidth = 1;
		panel.add(cos, c);

		c.gridx = 2;
        c.gridy = 1;
		panel.add(sin, c);

		c.gridx = 3;
        c.gridy = 1;
		panel.add(tan, c);

		c.gridx = 4;
        c.gridy = 1;
		panel.add(cancel, c);

		c.gridx = 0;
        c.gridy = 2;
		panel.add(sqr, c);

		c.gridx = 0;
        c.gridy = 3;
		panel.add(sqrRt, c);

		c.gridx = 0;
        c.gridy = 4;
		panel.add(inverse, c);
		
		c.gridx = 4;
        c.gridy = 2;
		panel.add(div, c);

		c.gridx = 4;
        c.gridy = 3;
		panel.add(mult, c);

		c.gridx = 4;
        c.gridy = 4;
		panel.add(sub, c);

		c.gridx = 4;
        c.gridy = 5;
		panel.add(add, c);

		c.gridx = 4;
        c.gridy = 6;
		panel.add(equal, c);

		c.gridx = 1;
		c.gridy = 2;
		panel.add(inverseCos, c);

		c.gridx = 2;
		c.gridy = 2;
		panel.add(inverseSin, c);

		c.gridx = 3;
		c.gridy = 2;
		panel.add(inverseTan, c);

		c.gridx = 0;
		c.gridy = 1;
		panel.add(signed, c);

		c.gridx = 3;
		c.gridy = 6;
		panel.add(dot, c);
	}
}
