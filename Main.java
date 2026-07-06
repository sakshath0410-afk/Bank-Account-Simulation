public class Main {

    public static void main(String[] args) {

        SavingsAccount account = new SavingsAccount("Sakshath", 5000);

        account.showBalance();

        account.deposit(2000);

        account.withdraw(1000);

        account.withdraw(6000);

        account.showBalance();

        account.showTransactionHistory();

    }

}