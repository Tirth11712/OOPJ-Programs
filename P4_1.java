class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    void openAccount() {
        System.out.println("Account opened for " + accountHolderName);
    }
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}
class SavingAccount extends BankAccount {
    SavingAccount(String accNo, String name, double bal) {
        super(accNo, name, bal);
    }
    void calculateInterest() {
        double interest = balance * 0.04;
        System.out.println("Interest: " + interest);
    }
}
class FixedDepositAccount extends BankAccount {
    int years;
    double rate;
    FixedDepositAccount(String accNo, String name, double bal, int years, double rate){
        super(accNo, name, bal);
        this.years = years;
        this.rate = rate;
    }
    void maturityAmount() {
        double amount = balance * Math.pow((1 + rate / 100), years);
        System.out.println("Maturity Amount: " + amount);
    }
}
class P4_1 {
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount("101", "Tirth", 5000);
        s.openAccount();
        s.deposit(1000);
        s.withdraw(500);
        s.checkBalance();
        s.calculateInterest();
        FixedDepositAccount f = new FixedDepositAccount("202", "Rahul", 10000, 3, 7);
        f.openAccount();
        f.checkBalance();
        f.maturityAmount();
    }
}

