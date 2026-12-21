import com.banksimulation.model.BankAccount;
import com.banksimulation.patterns.AccountFactory;
import com.banksimulation.patterns.BankSingleton;
import com.banksimulation.patterns.ConsoleNotifier;
import com.banksimulation.patterns.EmailNotifier;
import com.banksimulation.service.Bank;

public class Main {
    public static void main(String[] args) {
        // Singleton: the whole app uses the same Bank instance
        Bank bank = BankSingleton.getInstance().getBank();

        // Factory: the account type is chosen by a string
        BankAccount savings = AccountFactory.create("SAVINGS", "SA001", "Alice", 1000);
        BankAccount checking = AccountFactory.create("CHECKING", "CA001", "Bob", 500);
        bank.addAccount(savings);
        bank.addAccount(checking);

        // Observer: notifiers are told when the balance drops below the threshold
        savings.addObserver(new ConsoleNotifier());
        savings.addObserver(new EmailNotifier("alice@example.com"));

        System.out.println("\n--- Deposit and withdraw ---");
        checking.deposit(200);
        savings.withdraw(950);

        System.out.println("\n--- Transfers ---");
        bank.transfer("CA001", "SA001", 300);
        bank.transfer("SA001", "CA001", 5000); // fails: not enough money

        System.out.println("\n--- Monthly interest and fees ---");
        bank.applyInterestToAll();

        System.out.println();
        bank.printAllStatements();
    }
}
