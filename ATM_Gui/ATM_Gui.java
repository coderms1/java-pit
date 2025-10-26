// Program: ATM w/ GUI Interface
// Class: Java (CIT-215) w/ Professor Hoffman
// Author: Matthew Simone
// Due Date: 3/18/2025


// File: ATM_Gui.java

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class ATM_Gui extends JFrame {
    private final ATM account;
    private JPanel mainPanel;
    private JLabel nameLabel;
    private JLabel numberLabel;
    private JLabel balanceLabel;
    private JLabel statusLabel;
    private JTextField amountField;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton exitButton;
    private JLabel amountFieldLabel;

    public ATM_Gui() {
        account = new ATM("John Smith", 100769, 500.0);
        setTitle("STCC Student Union Bank ATM");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // BRING IN THE COMPONENTS from .form file
        add(mainPanel, BorderLayout.CENTER);

        // Here are the ATM Action listeners
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double amount = getAmountFromField();
                if (amount >= 0) {
                    String result = account.deposit(amount);
                    updateLabels();
                    statusLabel.setText(result);
                }
            }
        });

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double amount = getAmountFromField();
                if (amount >= 0) {
                    String result = account.withdraw(amount);
                    updateLabels();
                    statusLabel.setText(result);
                }
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Exit the program
            }
        });

        updateLabels();
        setSize(875, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private double getAmountFromField() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if (amount < 0) {
                statusLabel.setText("Error: amount cannot be negative");
                return -1;
            }
            return amount;
        } catch (NumberFormatException ex) {
            statusLabel.setText("Please enter a valid number!");
            return -1;
        }
    }

    private void updateLabels() {
        nameLabel.setText("🆔 Owner: " + (account.getAccountHolderName() != null ? account.getAccountHolderName() : "Unknown"));
        numberLabel.setText("🔢 Account #: " + account.getAccountNumber());
        balanceLabel.setText("💰Balance: $" + String.format("%.2f", account.getBalance()));
    }

    public static void main(String[] args) {
        new ATM_Gui();
    }
}