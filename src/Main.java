import javax.swing.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.awt.GraphicsEnvironment;
import java.util.UUID;

//نعمل نفس الفكرة لـ Account و Transaction
//
//نضيف updateUser(...) و deleteUser(...) لو حبيت
//
//نربطها بالـ GUI لو هتكمل عليه

public class Main {
    public static void main(String[] args) {

//        DatabaseManager.createTables(); // ✅ إنشاء الجداول أول ما المشروع يشتغل
//        Admin admin = new Admin("A00112", "admin1", "pass123", "Ahmed Ali", "admin@email.com","5");
//
//        Customer customer1 = new Customer("cust01", "ali", "1234", "Ali Ahmed", "ali@gmail.com");
//        DatabaseManager.addUser(customer1); // لازم يكون العميل موجود الأول
//        Account acc1 = new CheckingAccount("acc001", customer1); // حسب اسم الكلاس بتاعك
//        Account acc2 = new CheckingAccount("acc002", customer1); // حسب اسم الكلاس بتاعك
//        DatabaseManager.addAccount(acc1);
//
//        Transaction t = new Transaction(
//                "Transfer",
//                300.0,
//                acc1,       // لازم يكون object من Account
//                acc2,  // برضو object من Account
//                "Success"
//        );
//
//        DatabaseManager.addTransaction(t);
//
//
//        ArrayList<User> loadedUsers = DatabaseManager.getAllUsers();
//        for (User u : loadedUsers) {
//            System.out.println("👤 " + u.getUsername() + " (" + u.getClass().getSimpleName() + ")");
//        }
//        DatabaseManager.addUser(admin);
        BankSystem bank = new BankSystem();
        bank.loadAllUsers();
        bank.loadAllAccounts();
        bank.loadAllTransactions();
        FileManager.loadUsers(bank);
        FileManager.loadAccounts(bank.getUsers(), bank);
        MyFrame myFrame = new MyFrame(bank);
//        -------------------------------------------------
        try {
            Connection conn = DatabaseConnection.getConnection();
            System.out.println("✅ الاتصال ناجح!");
            conn.close();
        } catch (SQLException e) {
            System.out.println("❌ فشل الاتصال: " + e.getMessage());
        }
//        --------------------------------------------------------------
//         إنشاء كائن من النوع Customer
//        Customer customer = new Customer (
//                "10011",
//                "user123",             // Username
//                "pass123",             // Password
//                "أحمد محمد",           // Name
//                "ahmed@example.com"    // Email
//        );
//
//        // إنشاء كائن من DAO
//        UserDAO userDAO = new UserDAO();
//
//        // تجربة الإضافة
//        boolean success = userDAO.insertUser(customer);
//
//        if (success) {
//            System.out.println("✅ تم إضافة المستخدم بنجاح!");
//        } else {
//            System.out.println("❌ فشل في إضافة المستخدم.");
//        }
//        --------------------------------------------------------------------------
        // إنشاء كائن من AccountDAO للتعامل مع قاعدة البيانات
//        AccountDAO accountDAO = new AccountDAO();
//
//        // إنشاء حساب جديد من النوع SavingAccount (ادخل بياناتك هنا)
//        Account newAccount = new SavingsAccount(
//                "BCC1005",     // رقم الحساب
//                customer,       // رقم المستخدم الموجود في قاعدة البيانات
//                0.2 , 100, 3
//        );
//
//        // محاولة إضافة الحساب
//        boolean isAdded = accountDAO.insertAccount(newAccount);
//
//        if (isAdded) {
//            System.out.println("✅ تم إضافة الحساب بنجاح!");
//        } else {
//            System.out.println("❌ فشل في إضافة الحساب!");
//        }
//        -----------------------------------------------------------------------
//        String accountNumber = "BCC1005"; // غيره برقم حقيقي موجود في الداتابيز عندك
//        AccountDAO accountDAO = new AccountDAO();
//        // محاولة جلب الحساب
//        Account account = accountDAO.getAccountByNumber(accountNumber,bank);
//
//        if (account != null) {
//            System.out.println("✅ تم جلب الحساب بنجاح:");
//            System.out.println("رقم الحساب: " + account.getAccountNumber());
//            System.out.println("ID المستخدم: " + account.getOwner().getUserId());
//            System.out.println("الرصيد: " + account.getBalance());
//            System.out.println("نوع الحساب: " + (account instanceof SavingsAccount ? "توفير" : "جاري"));
//        } else {
//            System.out.println("❌ لم يتم العثور على الحساب.");
//        }
//        AccountDAO accountDAO = new AccountDAO();
//
//        // اختبر حسابات مستخدم معين برقم ID معين (مثلاً 10011)
//        String testUserId = "10011";
//
//        List<Account> userAccounts = accountDAO.getAccountsByUserId(testUserId, bank);
//
//        if (userAccounts.isEmpty()) {
//            System.out.println("❌ لا يوجد حسابات للمستخدم ID: " + testUserId);
//        } else {
//            System.out.println("✅ تم جلب الحسابات للمستخدم ID: " + testUserId);
//            for (Account acc : userAccounts) {
//                System.out.println("رقم الحساب: " + acc.getAccountNumber() + " | الرصيد: " + acc.getBalance() + " | النوع: " +
//                        (acc instanceof SavingsAccount ? "توفير" : "جاري"));
//            }
//        }
//        AccountDAO accountDAO = new AccountDAO();
//        Account account = accountDAO.getAccountByNumber("BCC1005", bank);
//        if (account != null) {
//            System.out.println("قبل التحديث: رصيد الحساب = " + account.getBalance());
//
//            // نعدل الرصيد مثلاً نزود 500
//            account.setBalance(account.getBalance() + 500);
//
//            // نحدث الحساب في قاعدة البيانات
//            boolean updated = accountDAO.updateAccount(account);
//
//            if (updated) {
//                System.out.println("✅ تم تحديث الحساب بنجاح.");
//
//                // للتأكد، نعيد جلب الحساب ونعرض الرصيد بعد التحديث
//                Account updatedAccount =accountDAO.getAccountByNumber("BCC1005", bank);
//                if (updatedAccount != null) {
//                    System.out.println("بعد التحديث: رصيد الحساب = " + updatedAccount.getBalance());
//                }
//            } else {
//                System.out.println("❌ فشل في تحديث الحساب.");
//            }
//        } else {
//            System.out.println("❌ الحساب غير موجود.");
//        }
//        AccountDAO accountDAO = new AccountDAO();
//
//        String accountNumberToDelete = "9000010"; // رقم الحساب اللي عايز تحذفه
//
//        boolean deleted = accountDAO.deleteAccount(accountNumberToDelete);
//
//        if (deleted) {
//            System.out.println("✅ تم حذف الحساب رقم " + accountNumberToDelete + " بنجاح!");
//        } else {
//            System.out.println("❌ فشل في حذف الحساب رقم " + accountNumberToDelete + ".");
//        }
//        ------------------------------------------------------------------------------------------
//        Account source = bank.findAccount("BCC1005"); // غيّر الرقم حسب الموجود عندك
//        Account destination = bank.findAccount("BCC1006"); // برضو غيّره
//
//        if (source != null && destination != null) {
//            Transaction transaction = new Transaction(
//                    "Transfer",         // نوع العملية
//                    500.0,              // القيمة
//                    source,             // الحساب المرسل
//                    destination,        // الحساب المستلم
//                    "Success"           // الحالة
//            );
//
//            TransactionDAO transactionDAO = new TransactionDAO();
//            boolean success = transactionDAO.insertTransaction(transaction);
//
//            if (success) {
//                System.out.println("✅ تم إضافة المعاملة بنجاح!");
//            } else {
//                System.out.println("❌ فشل في إضافة المعاملة.");
//            }
//        } else {
//            System.out.println("❌ الحسابات غير موجودة!");
//        }
//        -------------------------------------------------------------------------------
        // 1. جلب كل المعاملات وطبعها
//        System.out.println("جلب كل المعاملات:");
//        List<Transaction> allTransactions = TransactionDAO.getAllTransactions(bank);
//        for (Transaction t : allTransactions) {
//            System.out.println("ID: " + t.getTransactionId() + " | Type: " + t.getType() +
//                    " | Amount: " + t.getAmount() + " | Status: " + t.getStatus() +
//                    " | Timestamp: " + t.getTimestamp());
//        }
//
//        // 2. جلب معاملات حساب معين (مثلاً BCC1005)
//        String testAccountId = "BCC1005";
//        System.out.println("\nجلب معاملات الحساب رقم: " + testAccountId);
//        List<Transaction> accountTransactions = TransactionDAO.getTransactionsByAccountId(testAccountId, bank);
//        for (Transaction t : accountTransactions) {
//            System.out.println("ID: " + t.getTransactionId() + " | Type: " + t.getType() +
//                    " | Amount: " + t.getAmount() + " | Status: " + t.getStatus() +
//                    " | Timestamp: " + t.getTimestamp());
//        }
//
//        // 3. تحديث حالة معاملة (نجرب نغير حالة أول معاملة لو موجودة)
//        if (!allTransactions.isEmpty()) {
//            Transaction firstTransaction = allTransactions.get(0);
//            System.out.println("\nتحديث حالة المعاملة رقم: " + firstTransaction.getTransactionId());
//            boolean updated = TransactionDAO.updateTransactionStatus(firstTransaction.getTransactionId(), "Success");
//            if (updated) {
//                System.out.println("✅ تم تحديث حالة المعاملة إلى Success");
//            } else {
//                System.out.println("❌ فشل في تحديث حالة المعاملة");
//            }
//        } else {
//            System.out.println("لا توجد معاملات لتحديث الحالة.");
//        }
    }
}