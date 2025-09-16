package com.calculator;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

public class CommonFunctions {
    private CalculatorButton createButton; 
    private JButton button;

    CommonFunctions () {
        createButton = new CalculatorButton();
    }

    public JButton sqrtButton(ActionListener listener){
        button = createButton.initializeButton("\u221Ax\u0304", listener);
        customizeButton(button);
        return button;
    }

    public JButton sqrButton(ActionListener listener){
        button = createButton.initializeButton("x\u00B2", listener);
        customizeButton(button);
        return button;
    }

    public JButton inverseButton(ActionListener listener){
        button = createButton.initializeButton("1/x", listener);
        customizeButton(button);
        return button;
    }

    public JButton clearButton(ActionListener listener) {
        button = createButton.initializeButton("C", listener);
        customizeButton(button);
        button.setForeground(Color.RED);
        return button;
    }

    public JButton signButton(ActionListener listener) {
        button = createButton.initializeButton("+/-", listener);
        customizeButton(button);
        return button;
    }

    public JButton dotButton(ActionListener listener) {
        button = createButton.initializeButton(".", listener);
        customizeButton(button);
        button.setBackground(Color.WHITE);
        return button;
    }

    public JButton customizeButton(JButton button) {
        button.setForeground(Color.BLACK);
        button.setBackground(Color.LIGHT_GRAY);
        button.setFont(new Font(button.getName(), 0, 22));
        return button;
    }
}
