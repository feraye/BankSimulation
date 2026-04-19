import com.banksimulation.model.BankAccount;
import com.banksimulation.model.SavingsAccount;
import com.banksimulation.model.CheckingAccount;
import com.banksimulation.service.Bank;

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank("MyBank");

        SavingsAccount savings = new SavingsAccount("SA001", "Feraye", 1000.0, 0.05);
        CheckingAccount checking = new CheckingAccount("CA001", "Feraye", 500.0, 300.0);

        bank.addAccount(savings);
        bank.addAccount(checking);

        System.out.println("\n--- Initial Statements ---");
        bank.printAllStatements();

        System.out.println("\n--- Transactions ---");
        savings.deposit(500);
        savings.withdraw(200);
        checking.withdraw(700);
        checking.deposit(100);

        System.out.println("\n--- Transfer ---");
        bank.transfer("SA001", "CA001", 300);

        System.out.println("\n--- Apply Interest ---");
        bank.applyInterestToAll();

        System.out.println("\n--- Insufficient Funds Test ---");
        bank.transfer("CA001", "SA001", 99999);

        System.out.println("\n--- Final Statements ---");
        bank.printAllStatements();
    }
}