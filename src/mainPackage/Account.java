package mainPackage;

public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(double balance, String holderName, String accountNumber) {
        this.balance = balance;
        this.holderName = holderName;
        this.accountNumber = accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }
}
