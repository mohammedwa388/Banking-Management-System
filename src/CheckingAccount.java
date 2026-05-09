
//6. CheckingAccount (Extends Account)
//• Responsibility: Implements checking account specific behavior
//• Key Methods: withdraw() (unlimited)

public class CheckingAccount extends Account{
    public CheckingAccount(String accountNumber, Customer owner) {
        super(accountNumber, owner);
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "balance=" + balance +
                "} " + super.toString();
    }
}
