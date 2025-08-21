package Atm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMStyledGUI extends JFrame {
    private Bank bank;
    private Account currentAccount;

    private JTextField userIdField;
    private JPasswordField pinField;
    private JTextArea displayArea;
    private JTextField amountField;
    private JTextField receiverField;

    private JPanel mainPanel;
    private CardLayout cardLayout;

    public ATMStyledGUI(Bank bank) {
        this.bank = bank;

        // Frame setup
        setTitle("ATM Interface");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(createMenuPanel(), "Menu");

        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150));

        JLabel userLabel = new JLabel("User ID:");
        JLabel pinLabel = new JLabel("PIN:");

        userIdField = new JTextField();
        pinField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> {
            String userId = userIdField.getText();
            String pin = new String(pinField.getPassword());
            currentAccount = bank.authenticate(userId, pin);

            if (currentAccount != null) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                cardLayout.show(mainPanel, "Menu");
                updateDisplay("Welcome " + userId + "!\nBalance: " + currentAccount.getBalance());
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        });

        panel.add(userLabel);
        panel.add(userIdField);
        panel.add(pinLabel);
        panel.add(pinField);
        panel.add(new JLabel(""));
        panel.add(loginBtn);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        panel.add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        
        amountField = new JTextField();
        receiverField = new JTextField();

        JButton balanceBtn = new JButton("Balance");
        balanceBtn.addActionListener(e -> updateDisplay("Balance: " + currentAccount.getBalance()));

        JButton depositBtn = new JButton("Deposit");
        depositBtn.addActionListener(e -> {
            String amtStr = JOptionPane.showInputDialog("Enter amount to deposit:");
            try {
                double amt = Double.parseDouble(amtStr);
                currentAccount.deposit(amt);
                updateDisplay("Deposited: " + amt + "\nBalance: " + currentAccount.getBalance());
            } catch (Exception ex) {
                updateDisplay("Invalid amount!");
            }
        });

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.addActionListener(e -> {
            String amtStr = JOptionPane.showInputDialog("Enter amount to withdraw:");
            try {
                double amt = Double.parseDouble(amtStr);
                if (currentAccount.withdraw(amt)) {
                    updateDisplay("Withdrew: " + amt + "\nBalance: " + currentAccount.getBalance());
                } else {
                    updateDisplay("Insufficient balance!");
                }
            } catch (Exception ex) {
                updateDisplay("Invalid amount!");
            }
        });

        JButton transferBtn = new JButton("Transfer");
        transferBtn.addActionListener(e -> {
            String receiver = JOptionPane.showInputDialog("Enter receiver userId:");
            String amtStr = JOptionPane.showInputDialog("Enter amount to transfer:");
            try {
                double amt = Double.parseDouble(amtStr);
                Account recvAcc = bank.getAccount(receiver);
                if (recvAcc != null && currentAccount.transfer(recvAcc, amt)) {
                    updateDisplay("Transferred " + amt + " to " + receiver + 
                                  "\nBalance: " + currentAccount.getBalance());
                } else {
                    updateDisplay("Transfer failed!");
                }
            } catch (Exception ex) {
                updateDisplay("Invalid amount!");
            }
        });

        JButton historyBtn = new JButton("History");
        historyBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (String txn : currentAccount.getTransactions()) {
                sb.append(txn).append("\n");
            }
            updateDisplay(sb.toString());
        });

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            currentAccount = null;
            cardLayout.show(mainPanel, "Login");
            updateDisplay("Logged out.");
        });

        buttonPanel.add(balanceBtn);
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(transferBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(logoutBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void updateDisplay(String text) {
        displayArea.setText(text);
    }
}
