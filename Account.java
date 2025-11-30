import java.util.ArrayList;
import java.util.List;

/**
 * Ang klase na ito ay kumakatawan sa isang bank account.
 * Naglalaman ito ng account number, pangalan, balanse, at listahan ng
 * transaksyon.
 */
public class Account {
    private int accountNumber;
    private String name;
    private double balance;
    private List<Transaction> transactions;

    /**
     * Constructor para sa Account.
     * 
     * @param accountNumber Ang numero ng account.
     * @param name          Ang pangalan ng may-ari.
     * @param balance       Ang balanse ng account.
     */
    public Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    // Getters at setters
    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    /**
     * Magdagdag ng transaksyon sa account.
     * 
     * @param transaction Ang transaksyon na idadagdag.
     */
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    /**
     * Override ng toString para sa display.
     */
    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }
}
