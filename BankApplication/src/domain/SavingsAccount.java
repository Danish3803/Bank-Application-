package domain;

public class SavingsAccount extends Account {

    private final double interestRate;

    public SavingsAccount(String accountNumber,
                          String customerId,
                          double balance,
                          AccountStatus status,
                          double interestRate) {

        super(accountNumber, customerId, balance, status);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}

