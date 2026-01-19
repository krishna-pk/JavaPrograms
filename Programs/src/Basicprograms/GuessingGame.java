package Basicprograms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessingGame extends JFrame implements ActionListener {
    private JTextField guessField;
    private JButton guessButton, resetButton;
    private JLabel messageLabel;
    private int numberToGuess;
    private int attempts;

    public GuessingGame() {
        // Frame setup
        setTitle("🎯 Number Guessing Game");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        // Widgets
        messageLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        guessField = new JTextField();
        guessButton = new JButton("Guess");
        resetButton = new JButton("Reset");

        // Add listeners
        guessButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Add to frame
        add(messageLabel);
        add(guessField);
        add(guessButton);
        add(resetButton);

        // Start game
        resetGame();
    }

    private void resetGame() {
        Random rand = new Random();
        numberToGuess = rand.nextInt(100) + 1;
        attempts = 0;
        messageLabel.setText("Guess a number between 1 and 100");
        guessField.setText("");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == guessButton) {
            try {
                int userGuess = Integer.parseInt(guessField.getText());
                attempts++;

                if (userGuess < numberToGuess) {
                    messageLabel.setText("Too low! Try again.");
                } else if (userGuess > numberToGuess) {
                    messageLabel.setText("Too high! Try again.");
                } else {
                    messageLabel.setText("✅ Correct in " + attempts + " tries!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number!");
            }
        } else if (e.getSource() == resetButton) {
            resetGame();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuessingGame().setVisible(true));
    }
}

