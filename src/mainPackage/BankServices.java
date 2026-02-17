package mainPackage;

import java.io.*;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankServices {

    private Scanner sc;
    private HashMap<String, Account> accounts = new HashMap<>();
    private HashMap<String, Transaction> transactions = new HashMap<>();

    public BankServices(Scanner sc) {
        this.sc = sc;
        loadAccountsFromFile();
        loadTransactionsFromFile();
    }

    String AccountsFileName = "Accounts.txt";
    String TransactionsFileName = "Transactions.txt";

    public void loadAccountsFromFile() {
        File file = new File(AccountsFileName);
        if (!file.exists()) {
            System.out.println("No accounts yet. Starting fresh.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String accNum = parts[0];
                String name = parts[1];
                double balance = Double.parseDouble(parts[2]);

                Account acc = new Account(accNum, name, balance);
                accounts.put(accNum, acc);
            }
        } catch (IOException e) {
            System.out.println("Error reading accounts file");
        }
    }

    public void loadTransactionsFromFile() {
        File file = new File(TransactionsFileName);
        if (!file.exists()) {
            System.out.println("No transactions yet. Starting fresh.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String transactionId = parts[0];
                String accNum = parts[1];
                String  type = parts[2];
                double amount = Double.parseDouble(parts[3]);
                double balanceAfter = Double.parseDouble(parts[4]);

              Transaction transaction = new Transaction(transactionId, accNum, type, amount, balanceAfter);
                transactions.put(transactionId, transaction);
            }
        } catch (IOException e) {
            System.out.println("Error reading transaction file");
        }

    }

    public void saveAccountsToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(AccountsFileName))) {
            for (Account acc : accounts.values()) {
                bw.write(acc.getAccountNumber() + "," + acc.getHolderName() + "," + acc.getBalance());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts file");
        }
    }

    public void saveTransactionsToFile() {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(TransactionsFileName))){
            for(Transaction transaction : transactions.values()){
                bw.write(transaction.getTransactionId()+","+transaction.getAccountNumber()+","
                +transaction.getType()+","+transaction.getAmount()
                +","+transaction.getBalanceAfter());
                bw.newLine();
            }
        } catch (IOException e){
            System.out.println("Error saving transactions file");
        }
    }

    public void createAccount() {
        try {
            System.out.println("Enter Account Number:");
            String accNum = sc.nextLine().trim(); // trim spaces
            if (accNum.isEmpty()) {
                System.out.println("Account Number cannot be empty");
                return;
            }

            if (accounts.containsKey(accNum)) {
                System.out.println("Account already exists");
                return;
            }

            System.out.println("Enter Account Name:");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Account Name cannot be empty");
                return;
            }

            System.out.println("Enter Account Balance:");
            double balance = sc.nextDouble();
            sc.nextLine(); // consume newline
            if (balance < 0) {
                System.out.println("Balance cannot be negative");
                return;
            }

            Account acc = new Account(accNum, name, balance);
            accounts.put(accNum, acc);
            saveAccountsToFile();

            System.out.println("Account created successfully for " + name + " with balance: " + balance);

        } catch (InputMismatchException e) {
            System.out.println("Invalid Input. Please enter a numeric value for balance.");
            sc.nextLine(); // clear scanner buffer
        }
    }


    public void deposit() {
        System.out.println("Enter Account Number:");
        String accNum = sc.nextLine();

        Account acc = accounts.get(accNum);
        if (acc == null) {
            System.out.println("Account not found. Please create the account first.");
            return;
        }

        System.out.println("Enter amount to deposit:");
        double amount = sc.nextDouble();
        sc.nextLine(); // consume newline

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive");
            return;
        }

        acc.setBalance(acc.getBalance() + amount);
        saveAccountsToFile();

        System.out.println("Deposit successful. New balance: " + acc.getBalance());
    }

    public void withdrawal() {
        System.out.println("Enter Account Number:");
        String accNum = sc.nextLine();

        Account acc = accounts.get(accNum);
        if (acc == null) {
            System.out.println("Account not found. Please create the account first.");
            return;
        }

        System.out.println("Enter amount to withdrawal:");
        double amount = sc.nextDouble();
        sc.nextLine(); // consume newline

        if (amount <= 0) {

            System.out.println("Withdrawl amount must be positive");
            return;
        }
        if (amount > acc.getBalance()) {
            System.out.println("Withdrawl amount cannot be greater than the account balance");
            return;
        }
        acc.setBalance(acc.getBalance() - amount);
        saveAccountsToFile();
        System.out.println("Withdrawl successful. New balance: " + acc.getBalance());
    }

    public void transfer() {
        System.out.println("Enter Account number of Sender : ");
        String sender = sc.nextLine();
        System.out.println("Enter Account number of Receiver : ");
        String receiver = sc.nextLine();
        if (sender.equals(receiver)) {
            System.out.println("Sender and Receiver cannot be the same");
            return;
        }
        if (sender.trim().isEmpty() || receiver.trim().isEmpty()) {
            System.out.println("Sender and Receiver cannot be empty");
            return;
        }

        if (!accounts.containsKey(sender)) {
            System.out.println("Sender does not exist");
            return;
        }
        if (!accounts.containsKey(receiver)) {
            System.out.println("Receiver does not exist");
            return;
        }

        System.out.println("Enter amount to transfer:");
        double amount = sc.nextDouble();
        sc.nextLine();
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive");
            return;
        }
        Account senderAccount = accounts.get(sender);
        Account receiverAccount = accounts.get(receiver);
        if (senderAccount.getBalance() < amount) {
            System.out.println("Transfer amount cannot be greater than the account balance");
            return;
        }
        receiverAccount.setBalance(receiverAccount.getBalance() + amount);
        senderAccount.setBalance(senderAccount.getBalance() - amount);
        saveAccountsToFile();
        System.out.println("Money transferred succesfully");
        System.out.println("Current balance of sender: " + senderAccount.getBalance());
        System.out.println("Current balance of receiver: " + receiverAccount.getBalance());
    }


}
