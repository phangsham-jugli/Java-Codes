package task1;
public class Main {
    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("Rahul", "ACC101", 5000);

        acc1.checkBalance();
        acc1.deposit(2000);
        acc1.withdraw(3000);
        acc1.withdraw(10000);
        acc1.checkBalance();
    }
}


