public class PaymentAccount {
    private double balance;

    public PaymentAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds: cannot withdraw " + amount);
        }
        balance -= amount;
    }

    public static void main(String[] args) {
        PaymentAccount acc = new PaymentAccount(1000);
        try {
            acc.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
