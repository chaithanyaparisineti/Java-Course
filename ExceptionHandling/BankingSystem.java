package ExceptionHandling;

import java.util.*;

class InvalidAccountException extends Exception {
    InvalidAccountException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }
}

class BankAccount {

    private int accountNumber;
    private String holderName;
    private double balance;

    private List<String> history = new ArrayList<>();

    BankAccount(int accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Deposit amount must be positive"
            );
        }

        balance += amount;

        history.add("Deposited: " + amount);
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
                   InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Invalid withdrawal amount"
            );
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance"
            );
        }

        balance -= amount;

        history.add("Withdrawn: " + amount);
    }

    public void showHistory() {
        System.out.println("\nTransaction History:");

        for (String transaction : history) {
            System.out.println(transaction);
        }
    }

    public void printDetails() {
        System.out.println(
            accountNumber + " | " +
            holderName + " | Balance: " + balance
        );
    }
}

class Bank {

    private Map<Integer, BankAccount> accounts =
            new HashMap<>();

    public void addAccount(BankAccount account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            System.out.println("Account already exists");
            return;
        }

        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount getAccount(int accountNumber)
            throws InvalidAccountException {

        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            throw new InvalidAccountException(
                "Account not found: " + accountNumber
            );
        }

        return account;
    }

    public void transfer(int from, int to, double amount)
            throws InvalidAccountException,
                   InvalidAmountException,
                   InsufficientBalanceException {

        if (from == to) {
            throw new InvalidAmountException(
                "Cannot transfer to the same account"
            );
        }

        BankAccount sender = getAccount(from);
        BankAccount receiver = getAccount(to);

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Transfer amount must be positive"
            );
        }

        // Validate before changing either balance
        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException(
                "Transfer failed: insufficient balance"
            );
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("Transfer successful!");
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Bank bank = new Bank();

        bank.addAccount(
            new BankAccount(101, "Chaithanya", 10000)
        );

        bank.addAccount(
            new BankAccount(102, "Rahul", 5000)
        );

        try {

            bank.transfer(101, 102, 3000);

            bank.transfer(101, 102, 15000);

        }
        catch (InvalidAccountException |
               InvalidAmountException |
               InsufficientBalanceException e) {

            System.out.println("ERROR: " + e.getMessage());
        }

        try {

            bank.getAccount(101).printDetails();
            bank.getAccount(102).printDetails();

            bank.getAccount(101).showHistory();
            bank.getAccount(102).showHistory();

        }
        catch (InvalidAccountException e) {
            System.out.println(e.getMessage());
        }
    }
}