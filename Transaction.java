import java.time.LocalDateTime;

/**
 * Ang klase na ito ay kumakatawan sa isang transaksyon sa account.
 * Naglalaman ito ng uri, halaga, at petsa ng transaksyon.
 */
public class Transaction {
    private String type; // e.g., "Deposit", "Withdraw", "Transfer"
    private double amount;
    private LocalDateTime timestamp;
    private String description;

    /**
     * Constructor para sa Transaction.
     * 
     * @param type        Ang uri ng transaksyon.
     * @param amount      Ang halaga ng transaksyon.
     * @param description Ang paglalarawan ng transaksyon.
     */
    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    // Getters
    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Override ng toString para sa display.
     */
    @Override
    public String toString() {
        return timestamp + " - " + type + ": " + amount + " (" + description + ")";
    }
}
