import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Main class para sa banking system.
 * Nagsisimula ng login at main UI.
 */
public class Main {
    public static void main(String[] args) {
        // Listahan ng accounts (sa memory lang)
        List<Account> accounts = new ArrayList<>();

        // Magdagdag ng sample accounts
        accounts.add(new Account(1, "Juan Dela Cruz", 1000.0));
        accounts.add(new Account(2, "Maria Santos", 2000.0));

        // Login dialog
        LoginDialog loginDialog = new LoginDialog(null);
        loginDialog.setVisible(true);

        if (loginDialog.isLoggedIn()) {
            // Kung nag-login, buksan ang main UI
            SwingUtilities.invokeLater(() -> {
                MainUI mainUI = new MainUI(accounts);
                mainUI.setVisible(true);
            });
        } else {
            // Kung hindi nag-login, exit
            System.exit(0);
        }
    }
}
