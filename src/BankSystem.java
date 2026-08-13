import java.util.*;
//import java.util.InputMismatchException;
//import java.util.Scanner;



// Custom Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Interface
interface Transaction {
    void deposit(double amount);
    void withdraw(double amount) throws InsufficientBalanceException;
}

// Base Class
abstract class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
}

// Derived Class
class SavingsAccount extends Account implements Transaction {

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: Rs." + amount + ". New Balance: Rs." + balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Error: Insufficient funds for withdrawal of Rs." + amount);
        }
        balance -= amount;
        System.out.println("Withdrawn: Rs." + amount + ". Remaining Balance: Rs." + balance);
    }
}

// Main Class
public class BankSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SavingsAccount myAccount = new SavingsAccount("SBI12345", 5000.00);

        System.out.println("Account created with balance: Rs. 5000.00");

        try {
            System.out.print("Enter amount to withdraw: ");
            double withdrawAmount = scanner.nextDouble(); // May throw InputMismatchException

            myAccount.withdraw(withdrawAmount);           // May throw InsufficientBalanceException

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter a numerical value.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Transaction attempt finished.");
        }
    }
}