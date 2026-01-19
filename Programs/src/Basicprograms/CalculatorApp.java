package Basicprograms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {
    // Components
    JTextField t1, t2, result;
    JButton addBtn, subBtn, mulBtn, divBtn, clearBtn;

    CalculatorApp() {
        // Frame settings
        setTitle("Simple Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Widgets
        JLabel l1 = new JLabel("First Number:");
        JLabel l2 = new JLabel("Second Number:");
        JLabel l3 = new JLabel("Result:");

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        addBtn = new JButton("Add");
        subBtn = new JButton("Subtract");
        mulBtn = new JButton("Multiply");
        divBtn = new JButton("Divide");
        clearBtn = new JButton("Clear");

        // Add listeners
        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        // Add to frame
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(result);
        add(addBtn); add(subBtn);
        add(mulBtn); add(divBtn);
        add(clearBtn);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double res = 0;

            if (e.getSource() == addBtn) {
                res = num1 + num2;
            } else if (e.getSource() == subBtn) {
                res = num1 - num2;
            } else if (e.getSource() == mulBtn) {
                res = num1 * num2;
            } else if (e.getSource() == divBtn) {
                if (num2 != 0)
                    res = num1 / num2;
                else
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
            } else if (e.getSource() == clearBtn) {
                t1.setText("");
                t2.setText("");
                result.setText("");
                return;
            }

            result.setText(String.valueOf(res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculatorApp().setVisible(true);
        });
    }
}

