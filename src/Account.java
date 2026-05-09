import java.awt.*;
import java.util.ArrayList;

//5. Account (Abstract Class)
//• Responsibility: Base class for all account types
//• Key Attributes: accountNumber, balance, status, owner, transactions
//• Key Methods: deposit(), withdraw(), getBalance(), getTransactionHistory()

public abstract class Account {
   private String accountNumber;
   protected double balance;
   private String status;
   private Customer owner;
   private ArrayList<Transaction> transactions;

   public Account(String accountNumber, Customer owner ) {
      this.accountNumber = accountNumber;
      this.setOwner(owner);
      this.balance = 0.0;
      this.status = "Active";
      this.transactions = new ArrayList<>();
   }

   public String getAccountNumber() {
      return accountNumber;
   }

   public void setAccountNumber(String accountNumber) {
      this.accountNumber = accountNumber;
   }

   public double getBalance() {
      return balance;
   }

   public void setBalance(double balance) {
      this.balance = balance;
   }

   public String getStatus() {
      return status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public Customer getOwner() {
      return owner;
   }

   public void setOwner(Customer owner) {
      this.owner = owner;
   }

   public ArrayList<Transaction> getTransactions() {
      return transactions;
   }

   public void setTransactions(ArrayList<Transaction> transactions) {
      this.transactions = transactions;
   }

   private void addTransaction(String type, double amount, Account destination, String status) {
      Transaction tx = new Transaction(type, amount, this, destination, status);
      transactions.add(tx);
   }

   public boolean deposit(double amount) {
      if (amount <= 0) {
         System.out.println("❌ Invalid deposit amount.");
//         -----
         addTransaction("Deposit", amount, null, "Failed");
//         -----
         return false;
      }
      balance += amount;
//      -------
      addTransaction("Deposit", amount, null, "Success");
//      -------
      System.out.println("💰 Deposited: $" + amount + " | New Balance: $" + balance);
      return true;
   }

   public boolean withdraw(double amount) {
      if (amount <= 0 || amount > balance) {
         System.out.println("❌ Invalid or insufficient balance.");
//         -----------
         addTransaction("Withdrawal", amount, null, "Failed");
//         -----------
         return false;
      }
      balance -= amount;
      System.out.println("✅ $" + amount + " withdrawn. New balance: $" + balance);
//      ------------
      addTransaction("Withdrawal", amount, null, "Success");
//      -----------
      return true;
   }

   public abstract String getAccountType();

   @Override
   public String toString() {
      return "Account{" +
              "accountNumber='" + accountNumber + '\'' +
              ", balance=" + balance +
              ", status='" + status + '\'' +
              ", owner=" + owner +
              ", transactions=" + transactions +
              '}';
   }
}
