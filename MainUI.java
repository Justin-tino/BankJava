import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Main UI para sa banking system.
 * Naglalaman ng table para sa accounts at buttons para sa CRUD at karagdagang
 * features.
 */
public class MainUI extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private List<Account> accounts;
    private JLabel statusLabel;

    /**
     * Constructor para sa MainUI.
     *
     * @param accounts Ang listahan ng accounts.
     */
    public MainUI(List<Account> accounts) {
        this.accounts = accounts;
        initializeComponents();
        setTitle("Banking System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Light blue background
    }

    /**
     * Inisyalisa ang mga komponent ng UI.
     */
    private void initializeComponents() {
        setLayout(new BorderLayout());

        // Menu bar
        setJMenuBar(createMenuBar());

        // Table para sa accounts
        String[] columnNames = { "Account Number", "Name", "Balance" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        table.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons para sa CRUD at features
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addButton = createStyledButton("Add Account", new Color(34, 139, 34));
        JButton updateButton = createStyledButton("Update Account", new Color(255, 165, 0));
        JButton deleteButton = createStyledButton("Delete Account", new Color(220, 20, 60));
        JButton depositButton = createStyledButton("Deposit", new Color(0, 191, 255));
        JButton withdrawButton = createStyledButton("Withdraw", new Color(255, 69, 0));
        JButton transferButton = createStyledButton("Transfer", new Color(128, 0, 128));
        JButton historyButton = createStyledButton("View History", new Color(75, 0, 130));

        addButton.addActionListener(new AddActionListener());
        updateButton.addActionListener(new UpdateActionListener());
        deleteButton.addActionListener(new DeleteActionListener());
        depositButton.addActionListener(new DepositActionListener());
        withdrawButton.addActionListener(new WithdrawActionListener());
        transferButton.addActionListener(new TransferActionListener());
        historyButton.addActionListener(new HistoryActionListener());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(transferButton);
        buttonPanel.add(historyButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Status bar
        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(BorderFactory.createLoweredBevelBorder());
        add(statusLabel, BorderLayout.NORTH);

        // I-refresh ang table
        refreshTable();
    }

    /**
     * Gumawa ng menu bar.
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(
                e -> JOptionPane.showMessageDialog(this, "Banking System v2.0\nDeveloped with Java Swing"));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    /**
     * Gumawa ng styled button.
     */
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    /**
     * I-refresh ang table gamit ang kasalukuyang accounts.
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Account account : accounts) {
            Object[] row = { account.getAccountNumber(), account.getName(), account.getBalance() };
            tableModel.addRow(row);
        }
        statusLabel.setText("Accounts loaded: " + accounts.size());
    }

    /**
     * ActionListener para sa Add button.
     */
    private class AddActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JTextField accountNumberField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField balanceField = new JTextField();

            Object[] message = {
                    "Account Number:", accountNumberField,
                    "Name:", nameField,
                    "Balance:", balanceField
            };

            int option = JOptionPane.showConfirmDialog(MainUI.this, message, "Add Account",
                    JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    int accountNumber = Integer.parseInt(accountNumberField.getText());
                    String name = nameField.getText();
                    double balance = Double.parseDouble(balanceField.getText());
                    accounts.add(new Account(accountNumber, name, balance));
                    refreshTable();
                    statusLabel.setText("Account added successfully");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainUI.this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * ActionListener para sa Update button.
     */
    private class UpdateActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Account account = accounts.get(selectedRow);
                JTextField nameField = new JTextField(account.getName());
                JTextField balanceField = new JTextField(String.valueOf(account.getBalance()));

                Object[] message = {
                        "Name:", nameField,
                        "Balance:", balanceField
                };

                int option = JOptionPane.showConfirmDialog(MainUI.this, message, "Update Account",
                        JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    try {
                        account.setName(nameField.getText());
                        account.setBalance(Double.parseDouble(balanceField.getText()));
                        refreshTable();
                        statusLabel.setText("Account updated successfully");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(MainUI.this, "Invalid input!", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select an account to update!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * ActionListener para sa Delete button.
     */
    private class DeleteActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int option = JOptionPane.showConfirmDialog(MainUI.this,
                        "Are you sure you want to delete this account?", "Delete Account", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    accounts.remove(selectedRow);
                    refreshTable();
                    statusLabel.setText("Account deleted successfully");
                }
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select an account to delete!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * ActionListener para sa Deposit button.
     */
    private class DepositActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Account account = accounts.get(selectedRow);
                String amountStr = JOptionPane.showInputDialog(MainUI.this, "Enter deposit amount:");
                try {
                    double amount = Double.parseDouble(amountStr);
                    if (amount > 0) {
                        account.setBalance(account.getBalance() + amount);
                        account.addTransaction(new Transaction("Deposit", amount, "Deposit to account"));
                        refreshTable();
                        statusLabel.setText("Deposit successful");
                    } else {
                        JOptionPane.showMessageDialog(MainUI.this, "Amount must be positive!", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainUI.this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select an account!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * ActionListener para sa Withdraw button.
     */
    private class WithdrawActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Account account = accounts.get(selectedRow);
                String amountStr = JOptionPane.showInputDialog(MainUI.this, "Enter withdrawal amount:");
                try {
                    double amount = Double.parseDouble(amountStr);
                    if (amount > 0 && amount <= account.getBalance()) {
                        account.setBalance(account.getBalance() - amount);
                        account.addTransaction(new Transaction("Withdraw", amount, "Withdrawal from account"));
                        refreshTable();
                        statusLabel.setText("Withdrawal successful");
                    } else {
                        JOptionPane.showMessageDialog(MainUI.this, "Invalid amount or insufficient balance!", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainUI.this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select an account!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * ActionListener para sa Transfer button.
     */
    private class TransferActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Account fromAccount = accounts.get(selectedRow);
                String toAccountStr = JOptionPane.showInputDialog(MainUI.this, "Enter recipient account number:");
                try {
                    int toAccountNumber = Integer.parseInt(toAccountStr);
                    Account toAccount = accounts.stream().filter(a -> a.getAccountNumber() == toAccountNumber)
                            .findFirst().orElse(null);
                    if (toAccount != null && toAccount != fromAccount) {
                        String amountStr = JOptionPane.showInputDialog(MainUI.this, "Enter transfer amount:");
                        double amount = Double.parseDouble(amountStr);
                        if (amount > 0 && amount <= fromAccount.getBalance()) {
                            fromAccount.setBalance(fromAccount.getBalance() - amount);
                            toAccount.setBalance(toAccount.getBalance() + amount);
                            fromAccount.addTransaction(
                                    new Transaction("Transfer", amount, "Transfer to account " + toAccountNumber));
                            toAccount.addTransaction(new Transaction("Transfer", amount,
                                    "Transfer from account " + fromAccount.getAccountNumber()));
                            refreshTable();
                            statusLabel.setText("Transfer successful");
                        } else {
                            JOptionPane.showMessageDialog(MainUI.this, "Invalid amount or insufficient balance!",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(MainUI.this, "Invalid recipient account!", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainUI.this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select a source account!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * ActionListener para sa History button.
     */
    private class HistoryActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                Account account = accounts.get(selectedRow);
                StringBuilder history = new StringBuilder(
                        "Transaction History for Account " + account.getAccountNumber() + ":\n\n");
                for (Transaction t : account.getTransactions()) {
                    history.append(t.toString()).append("\n");
                }
                if (account.getTransactions().isEmpty()) {
                    history.append("No transactions yet.");
                }
                JTextArea textArea = new JTextArea(history.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));
                JOptionPane.showMessageDialog(MainUI.this, scrollPane, "Transaction History",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(MainUI.this, "Please select an account!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
