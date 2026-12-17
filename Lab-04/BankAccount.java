public class BankAccount {

    private String accountName;
    private double initialBalance;
    private double totalDeposit;
    private double totalWithdraw;
    private double balance;
    private String withdrawNote = "";

    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.initialBalance = balance;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            totalDeposit += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            totalWithdraw += amount;
        } else if (amount > balance) {
            withdrawNote = " (ไม่สามารถถอน " + amount + " ได้ ยอดเงินไม่พอ)";
        }
    }

    public double getBalance() {
        return balance;
    }

    public void displayInfo() {
        System.out.println("ชื่อ: " + accountName);
        System.out.println("เงินเริ่มต้น: " + initialBalance);
        System.out.println("เงินฝาก: " + totalDeposit);
        System.out.println("เงินถอน: " + totalWithdraw + withdrawNote);
        System.out.println("ยอดเงินคงเหลือ: " + getBalance());
        System.out.println("-----------------");
    }
}