import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//2. Customer (Extends User)
//• Responsibility: Manages customer-specific operations
//• Key Attributes: address, accounts (list)
//• Key Methods: openAccount(), viewAccounts(), makeTransaction()


public class Customer extends User {

    private String address;
    private ArrayList<Account> accounts;


    public Customer(String userId, String username, String password, String name, String email) {
        super(userId, username, password, name, email);
        this.accounts = new ArrayList<>();
    }





    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }


    public void openAccount(Account account ) {
        accounts.add(account);
//        System.out.println("Account opened successfully");
//        System.out.println("Account Number: " + account.getAccountNumber());
    }

    public void addAccount(Account account ) {
        accounts.add(account);
    }

    public String viewAccounts() {
         if (accounts.isEmpty()) {
            return "!You have no accounts yet";
        } else {
            System.out.println("📄 Your Accounts:");
            for (Account account : accounts ) {
                return "• Account Number: " + account.getAccountNumber()+
               "  Balance: $" + account.getBalance()+
                "  Status: " + account.getStatus()+
                "--------------";
            }
        }
         return null;
    }


    public void makeTransaction(Account fromAccount, Account toAccount, double amount) {
        if (fromAccount.withdraw(amount)) {
            toAccount.deposit(amount);
            System.out.println("✅ Transaction of $" + amount + " completed.");
        } else {
            System.out.println("❌ Transaction failed. Insufficient balance.");
        }
    }

//    -------------------------------------------------------
public void showCustomerMenu(BankSystem bankSystem) {
    CustomerDialog dialog =new CustomerDialog(bankSystem ,this);
        dialog.setModal(true); // يخليه يمنعك من التفاعل مع الباقي
         dialog.setVisible(true);
//    Scanner scanner = new Scanner(System.in);
//    int choice;
//    do {
//        System.out.println("\n📋 Customer Menu:");
//        System.out.println("1. Open New Account");
//        System.out.println("2. View My Accounts");
//        System.out.println("3. Make Transaction");
//        System.out.println("4. View Transaction History");
//        System.out.println("5. Withdraw");
//        System.out.println("6. deposit");
//        System.out.println("7. Logout");
//        System.out.print("🔢 Enter your choice: ");
//        choice = scanner.nextInt();
//        scanner.nextLine();
//
//        switch (choice) {
//            case 1:
//                System.out.print("➕ Enter account type (Checking : C /Savings : S): ");
//                String type = scanner.nextLine();
//
//
//                Account account = null;
//                if (type.equalsIgnoreCase("C")) {
//                    System.out.println("Enter Account Number: ");
//                    String accountnumber=scanner.nextLine();
//                    account = new CheckingAccount(accountnumber ,this);
////                    -----------------------------
////                    this.addAccount(account);
//                    bankSystem.addAccount(account);
//                    FileManager.saveAccounts(bankSystem.getAccounts());
////                    ----------------------------------
//                } else if (type.equalsIgnoreCase("S")) {
//                    System.out.print("💵 Enter initial deposit > 100$ : ");
//                    double initial = scanner.nextDouble();
//                    scanner.nextLine();
//                    if (initial >= 100) {
////                        account.deposit(100);
//                        System.out.println("Enter Account Number: ");
//                        String accountnumber=scanner.nextLine();
//                        account = new SavingsAccount(accountnumber,this,0.3,100,5);
//                        account.deposit(initial);
////                        this.addAccount(account);
//                        bankSystem.addAccount(account);
//                        FileManager.saveAccounts(bankSystem.getAccounts());
//                    } else {
//                        System.out.println("❌ Savings Account requires a minimum of $100.");
//                        break;
//                    }
//                } else {
//                    System.out.println("❌ Invalid account type.");
//                    break;
//                }
//
//                openAccount(account);
//                break;
//
//            case 2:
//                viewAccounts();
//                break;
//
//            case 3:
//                viewAccounts();
//                System.out.print("Enter your account number: ");
//                String fromAccNum = scanner.nextLine();
//                System.out.print("Enter recipient account number: ");
//                String toAccNum = scanner.nextLine();
//                System.out.print("Enter amount to transfer: ");
//                double amount = scanner.nextDouble();
//                scanner.nextLine();
//
//                Account from = bankSystem.findAccount(fromAccNum);
//                Account to = bankSystem.findAccount(toAccNum);
//
//                if (from != null && to != null) {
//                    makeTransaction(from, to, amount);
//                    FileManager.saveAccounts(bankSystem.getAccounts());
//                } else {
//                    System.out.println("❌ Invalid account number(s).");
//                }
//                break;
//
//            case 4:
//                viewAccounts();
//                System.out.print("Enter account number to view transactions: ");
//                String accNum = scanner.nextLine();
//
//                Account acc = bankSystem.findAccount(accNum);
//                if (acc != null && getAccounts().contains(acc)) {
//                    for (Transaction tx : acc.getTransactions()) {
//                        System.out.println(tx.getTransactionDetails());
//                    }
//                } else {
//                    System.out.println("❌ Account not found or not yours.");
//                }
//                break;
//            case 5:
//                System.out.println("Enter Your Account Number: ");
//                String witAccountNumber=scanner.nextLine();
//                System.out.println("Enter amount:");
//                String witamount =scanner.nextLine();
//                Account account1 =bankSystem.findAccount(witAccountNumber);
//                if (account1!=null){
//                    account1.withdraw(Double.parseDouble(witamount));
//
//                    FileManager.saveAccounts(bankSystem.getAccounts());
//                }else {
//                    System.out.println("try again: ");
//                }
//                break;
//            case 6:
//                System.out.println("Enter Your Account Number: ");
//                String depAccountNumber=scanner.nextLine();
//                System.out.println("Enter amount:");
//                String depamount =scanner.nextLine();
//                Account depaccount =bankSystem.findAccount(depAccountNumber);
//                if (depaccount != null){
//                    depaccount.deposit(Double.parseDouble(depamount));
//
//                    FileManager.saveAccounts(bankSystem.getAccounts());
//                }else {
//                    System.out.println("try again: ");
//                }
//                break;
//            case 7:
//                System.out.println("👋 Logging out...");
//                break;
//
//            default:
//                System.out.println("❌ Invalid option.");
//        }
//    } while (choice != 7);
}

    @Override
    public String toString() {
        return "Customer{" +
                "address='" + address + '\'' +
                ", accounts=" + accounts +
                "} " + super.toString();
    }
    public String getType(){
        return "Customer";
    }
}

