
//7. SavingsAccount (Extends Account)
//• Responsibility: Implements savings account specific behavior
//• Key Attributes: interestRate, minimumBalance, withdrawalLimit, withdrawalsThisMonth
//• Key Methods: withdraw() (limited), calculateInterest(), applyMonthlyInterest()

public class SavingsAccount extends Account {

    private double interestRate;//سعر الفائدة
    private double minimumBalance;
    private int withdrawalLimit; // عدد مرات السحب المسموح بيها في الشهر
    private int withdrawalsThisMonth;//سحوبات هذا الشهر

    public SavingsAccount(String accountNumber, Customer owner, double interestRate, double minimumBalance, int withdrawalLimit) {
        super(accountNumber, owner);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
        this.withdrawalLimit = withdrawalLimit;
        this.withdrawalsThisMonth = 0;
    }


//      ----------------------------------------------------------------------
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    public int getWithdrawalLimit() {
        return withdrawalLimit;
    }

    public void setWithdrawalLimit(int withdrawalLimit) {
        this.withdrawalLimit = withdrawalLimit;
    }

    public int getWithdrawalsThisMonth() {
        return withdrawalsThisMonth;
    }

    public void setWithdrawalsThisMonth(int withdrawalsThisMonth) {
        this.withdrawalsThisMonth = withdrawalsThisMonth;
    }

//    --------------------------------------------------------------------------------------------------

    @Override
    public boolean withdraw(double amount) {
        if (withdrawalsThisMonth >= withdrawalLimit) {
            System.out.println("❌ Withdrawal limit reached for this month.");
            return false;
        }
    if ((this.getBalance() - amount) < minimumBalance) {
        System.out.println("❌ Cannot withdraw. Minimum balance of $" + minimumBalance + " must be maintained.");
        return false;
    }

    boolean success = super.withdraw(amount);
        if (success) {
        withdrawalsThisMonth++;
    }
        return success;
}
    @Override
    public String getAccountType() {
        return "Savings";
    }

    public void calculateInterest() {
        double interest = this.getBalance() * interestRate;
        System.out.println("💡 Calculated interest: $" + interest);
    }
    public void applyMonthlyInterest() {
        double interest = getBalance() * interestRate;
        this.balance += interest;
        withdrawalsThisMonth = 0; // نبدأ من أول وجديد للشهر الجاي
        System.out.println("✅ Interest applied. New balance: $" + getBalance());
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "interestRate=" + interestRate +
                ", minimumBalance=" + minimumBalance +
                ", withdrawalLimit=" + withdrawalLimit +
                ", withdrawalsThisMonth=" + withdrawalsThisMonth +
                "} " + super.toString();
    }
}
