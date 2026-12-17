public class BankAccountDemo {

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Alice", 1000);
        BankAccount account2 = new BankAccount("Kew", 5000);
        BankAccount account3 = new BankAccount("Mello", 500);

        account1.deposit(500);
        account1.withdraw(300);
        account1.displayInfo();

        account2.deposit(2000000);
        account2.withdraw(1500);
        account2.displayInfo();

        account3.deposit(2000);
        account3.withdraw(1000);
        account3.displayInfo();
    }
}