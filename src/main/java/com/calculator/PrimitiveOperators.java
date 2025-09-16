package com.calculator;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

public class PrimitiveOperators {
    private CalculatorButton createButton; 
    private JButton button;

    PrimitiveOperators () {
        createButton = new CalculatorButton();
    }

    public JButton additionButton(ActionListener listener) {
        button = createButton.initializeButton("+", listener);
        customizeButton(button);
        return button;
    }

    public JButton subButton(ActionListener listener) {
        button = createButton.initializeButton("-", listener);
        customizeButton(button);
        return button;
    }

    public JButton multiplyButton(ActionListener listener) {
        button = createButton.initializeButton("x", listener);
        customizeButton(button);
        return button;
    }
    public JButton divideButton(ActionListener listener) {
        button = createButton.initializeButton("\u00F7", listener);
        customizeButton(button);
        return button;
    }

    public JButton equalButton(ActionListener listener) {
        button = createButton.initializeButton("=", listener);
        customizeButton(button);
        return button;
    }

    private JButton customizeButton(JButton button) {
        button.setForeground(Color.BLACK);
        button.setBackground(Color.ORANGE);
        button.setFont(new Font(button.getName(), 0, 26));
        return button;
    }
}
