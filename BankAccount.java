
class BankAccount {

    private String accountHolder;
    private long accountNumber;
    private double balance;

    public BankAccount() {
    }

    public BankAccount(String accountHolder, long accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;

    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        if (accountNumber >= 1000000000L
                && accountNumber <= 9999999999L) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Invalid Account Number");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance > 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid Balance");
        }
    }

    public void deposite(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposite Amount :-" + amount);
        } else {
            System.out.println("Invalid Amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdraw Amount");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdraw Amount :- " + amount);
        }
    }

    public void displayDetails() {
        System.out.println("Account Holder Name :- " + this.accountHolder);
        System.out.println("Account Number :- " + this.accountNumber);
        System.out.println("Current Balance :- " + this.balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        b1.setBalance(5000);
        b1.setAccountHolder("Vivek kumar");
        b1.setAccountNumber(9087654321L);
        System.out.println("Initial Balance : " + b1.getBalance());

        b1.deposite(2000);
        b1.withdraw(1000);

        b1.displayDetails();
    }
}
