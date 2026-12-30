import java.util.*;
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}
public class CustomException1 {
    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (!Double.isFinite(balance) || !Double.isFinite(amount))
            throw new InsufficientBalanceException("Balance and withdrawal amount must be finite");
        if (amount < 0)
            throw new InsufficientBalanceException("Withdrawal amount cannot be negative");
        if (amount > balance)
            throw new InsufficientBalanceException("Insufficient Balance");
        else {
            balance -= amount;
        }
        System.out.println("Remaining Balance = " + balance);
    }
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {
            double balance = sc.nextDouble();
            double amount = sc.nextDouble();
            try {
                withdraw(balance, amount);
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

