import com.banksimulation.model.BankAccount;
import com.banksimulation.patterns.AccountFactory;
import com.banksimulation.patterns.BankSingleton;
import com.banksimulation.patterns.ConsoleNotifier;
import com.banksimulation.patterns.EmailNotifier;

public class Main {
    public static void main(String[] args) {

        // Singleton test
        BankSingleton s1 = BankSingleton.getInstance();
        BankSingleton s2 = BankSingleton.getInstance();
        System.out.println("Singleton test: " + (s1 == s2));

        // Factory test
        BankAccount savings = AccountFactory.create("SAVINGS", "SA001", "Feraye", 1000);
        BankAccount checking = AccountFactory.create("CHECKING", "CA001", "Feraye", 500);

        // Observer test
        savings.addObserver(new ConsoleNotifier());
        savings.addObserver(new EmailNotifier("feraye@gmail.com"));

        System.out.println("\n--- Observer Test ---");
        savings.withdraw(950);

        System.out.println("\n--- Statements ---");
        savings.printStatement();
        checking.printStatement();
    }
}