package com.calculator;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.*;

public class TrigonometricOperators {
    private CalculatorButton createButton; 
    private JButton button;

    TrigonometricOperators () {
        createButton = new CalculatorButton();
    }

    public JButton sinButton(ActionListener listener) {
        button = createButton.initializeButton("sin", listener);
        customizeButton(button);
        return button;
    }

    public JButton cosButton(ActionListener listener) {
        button = createButton.initializeButton("cos", listener);
        customizeButton(button);
        return button;
    }

    public JButton tanButton(ActionListener listener) {
        button = createButton.initializeButton("tan", listener);
        customizeButton(button);
        return button;
    }

    public JButton inverseSinButton(ActionListener listener) {
        button = createButton.initializeButton("sin\u207b\u00b9", listener);
        customizeButton(button);
        return button;
    }

    public JButton inverseCosButton(ActionListener listener) {
        button = createButton.initializeButton("cos\u207b\u00b9", listener);
        customizeButton(button);
        return button;
    }

    public JButton inverseTanButton(ActionListener listener) {
        button = createButton.initializeButton("tan\u207b\u00b9", listener);
        customizeButton(button);
        return button;
    }

    private JButton customizeButton(JButton button) {
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(165, 165, 165)); // Light gray for functions
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(90, 90));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(185, 185, 185)); // Lighter gray on hover
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(165, 165, 165)); // Back to original gray
            }
        });
        
        return button;
    }
}
