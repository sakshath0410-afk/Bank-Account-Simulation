public class SavingsAccount extends Account {

    public SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (balance - amount < 500) {
            System.out.println("Minimum balance of ₹500 must be maintained.");
        } else {
            super.withdraw(amount);
        }

    }

}