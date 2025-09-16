package com.calculator;

import javax.swing.*;

import java.awt.Dimension;
import java.awt.event.*;

public class CalculatorButton {

    public JButton initializeButton(String name, ActionListener listener) {
        JButton button = new JButton(name);
        button.addActionListener(listener);
        button.setPreferredSize(new Dimension(50, 50));
        return button;
    }
}
