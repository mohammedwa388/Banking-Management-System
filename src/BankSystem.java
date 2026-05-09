import javax.imageio.IIOException;
import java.io.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//9. Bank
//• Responsibility: Central management of the banking system
//• Key Attributes: users, accounts, transactions
//• Key Methods: createUser(), findUser(), createAccount(), processTransaction()

public class BankSystem {

    private ArrayList<User> users;
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;


    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

//    ---------------------------------------------------
    public void addUser(User user) {
        users.add(user);
    }
    public boolean removeUser(String removeUser){
        if (users.remove(findUser(removeUser))){
            return true;
        }
        return false;
    }
//    -----------------------------------------------------
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    //    -----------------------------------------------------------------------------------
    public BankSystem() {
        users = new ArrayList<>();
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void createUser(User user) {
        users.add(user);
        System.out.println("✅ User " + user.getUsername() + " created.");
    }

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("✅ Account " + account.getAccountNumber() + " created for " + account.getOwner().getUsername());
    }

    public User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    public User findUserById(String id) {
        for (User user : users) {
            if (user.getUserId().equalsIgnoreCase(id)) {
                return user;
            }
        }
        return null;
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

//    ------------------------------------------------------------------------------------------------------
    public boolean processTransaction(Account from, Account to, double amount) {
        // 1. التأكد من الحسابات
        if (from == null || to == null) {
            System.out.println("❌ One or both accounts are invalid.");
            return false;
        }

        // 2. التأكد من المبلغ
        if (amount <= 0) {
            System.out.println("❌ Invalid transaction amount.");
            return false;
        }

        // 3. تنفيذ السحب
        boolean withdrawn = from.withdraw(amount);
        if (!withdrawn) {
            System.out.println("❌ Transaction failed during withdrawal.");
            // نسجل العملية كـ فاشلة
            Transaction tx = new Transaction("Transfer", amount, from, to, "Failed");
            transactions.add(tx);
            return false;
        }

        // 4. تنفيذ الإيداع
        to.deposit(amount);

        // 5. تسجيل العملية كـ ناجحة
        Transaction tx = new Transaction("Transfer", amount, from, to, "Success");
        transactions.add(tx);

        System.out.println("✅ Transaction complete. $" + amount + " transferred from " + from.getAccountNumber() + " to " + to.getAccountNumber());
        return true;
    }

//    ------------------------------------------------------------------------------------------------------
    public User login(String username, String password) {
        for (User user : users) {
            if (user.login(username, password)) {
                return user;
            }
        }
        return null;
    }

//    ------------------------------------------------------------------------------------------------------
public void loadAllUsers() {
    UserDAO userDAO = new UserDAO();
    List<User> usersFromDB = userDAO.getAllUsers();
    users.clear(); // نفضي الـ ArrayList القديم
    users.addAll(usersFromDB); // نضيف الجديد
    System.out.println("✅ تم تحميل كل المستخدمين.");
    for (User user : users) {
        System.out.println("👤 ID: " + user.getUserId() + " | Name: " + user.getName() + " | Type: " + user.getClass().getSimpleName());
    }
}
//    ----------------------------------------------------------------------------------------------------------
public void loadAllAccounts() {
    AccountDAO accountDAO = new AccountDAO();
    String sql = "SELECT * FROM TbAccounts";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        accounts.clear(); // نفضي الحسابات القديمة

        while (rs.next()) {
            String accountId = rs.getString("AccountID");
            String userId = rs.getString("UsersID");
            double balance = rs.getDouble("Balance");
            String accountType = rs.getString("AccountType");
            String status = rs.getString("Status");

            User user = findUserById(userId);
            if (user instanceof Customer) {
                Customer customer = (Customer) user;

                if ("Saving".equalsIgnoreCase(accountType)) {
                    accounts.add(new SavingsAccount(accountId, customer, 0.2, 100, 3));
                } else if ("Checking".equalsIgnoreCase(accountType)) {
                    accounts.add(new CheckingAccount(accountId, customer));
                }
            }

        }

        System.out.println("✅ تم تحميل كل الحسابات.");
        for (Account acc : accounts) {
            System.out.println("رقم الحساب: " + acc.getAccountNumber());
        }

    } catch (SQLException e) {
        System.out.println("❌ فشل في تحميل الحسابات: " + e.getMessage());
    }
}
// ------------------------------------------------------------------------
public void loadAllTransactions() {
    TransactionDAO transactionDAO = new TransactionDAO();
    List<Transaction> transactionsFromDB = transactionDAO.getAllTransactions(this);
    transactions.clear();  // نفرغ اللي في ال ArrayList قبل الإضافة
    transactions.addAll(transactionsFromDB);  // نضيف كل المعاملات المحملة

    System.out.println("✅ تم تحميل كل المعاملات.");
//    for (Transaction t :transactions){
//        System.out.println(t.getTransactionDetails());
//    }
}

}