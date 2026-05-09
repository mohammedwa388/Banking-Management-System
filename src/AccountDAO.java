import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    // إضافة حساب جديد
    public boolean insertAccount(Account account) {
        String sql = "INSERT INTO TbAccounts (AccountID, UsersID, Balance, AccountType,Status) VALUES (?, ?, ?, ?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, account.getAccountNumber());
            pstmt.setString(2, account.getOwner().userId);
            pstmt.setDouble(3, account.getBalance());
            pstmt.setString(5, account.getStatus());

            // نكتب نوع الحساب بناءً على كلاس الحساب (SavingAccount أو CheckingAccount)
            if (account instanceof SavingsAccount) {
                pstmt.setString(4, "Saving");
            } else if (account instanceof CheckingAccount) {
                pstmt.setString(4, "Checking");
            } else {
                pstmt.setString(4, "Unknown");
            }

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to insert account: " + e.getMessage());
            return false;
        }
    }
// -----------------------------------------------------------------------------------
    // جلب حساب برقم الحساب وإرجاع النوع الصحيح (وراثة)
public Account getAccountByNumber(String accountNumber, BankSystem bankSystem) {
    String sql = "SELECT * FROM TbAccounts WHERE AccountID = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, accountNumber);
        System.out.println("🔍 Executing query for AccountID = " + accountNumber);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            System.out.println("✅ Account record found!");

            String userId = rs.getString("UsersID");
            double balance = rs.getDouble("Balance");
            String accountType = rs.getString("AccountType");
            String status = rs.getString("Status");

            System.out.println("🧾 userId: " + userId + ", balance: " + balance + ", type: " + accountType);

            User user = bankSystem.findUserById(userId);
            if (user != null && user instanceof Customer) {
                System.out.println("🔍 User found, type: " + user.getClass().getSimpleName());
                Customer customer = (Customer) user;

                if ("Saving".equalsIgnoreCase(accountType)) {
                    return new SavingsAccount(accountNumber, customer, 0.2, 100, 3);
                } else if ("Checking".equalsIgnoreCase(accountType)) {
                    return new CheckingAccount(accountNumber, customer);
                } else {
                    System.out.println("⚠️ Unknown account type.");
                    return null;
                }
            } else {
                System.out.println("❌ User not found or not a Customer.");
            }
        } else {
            System.out.println("❌ No account found with this AccountID.");
        }

    } catch (SQLException e) {
        System.out.println("❌ Failed to get account: " + e.getMessage());
    }
    return null;
}

    //  ----------------------------------------------
    // جلب كل حسابات مستخدم معين بنفس الطريقة
    public List<Account> getAccountsByUserId(String userId, BankSystem bankSystem) {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM TbAccounts WHERE UsersID = ?"; // تأكد اسم الجدول والعمود مضبوط
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String accountNumber = rs.getString("AccountID");
                double balance = rs.getDouble("Balance");
                String accountType = rs.getString("AccountType");
                String status = rs.getString("Status");

                // نجيب المستخدم من الـ BankSystem عشان نربط الحساب بالمستخدم الصحيح
                User user = bankSystem.findUserById(userId);

                if (user != null && user instanceof Customer) {
                    Customer customer = (Customer) user;

                    if ("Saving".equalsIgnoreCase(accountType)) {
                        accounts.add(new SavingsAccount(accountNumber, customer, 0.2, 100, 3));
                    } else if ("Checking".equalsIgnoreCase(accountType)) {
                        accounts.add(new CheckingAccount(accountNumber, customer));
                    }
                } else {
                    System.out.println("❌ المستخدم غير موجود أو ليس من نوع Customer.");
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to get accounts by userId: " + e.getMessage());
        }
        return accounts;
    }
// --------------------------------------------------------------------------------------
// تحديث بيانات حساب معين في قاعدة البيانات
public boolean updateAccount(Account account) {
    // استعلام SQL لتحديث بيانات الحساب (رقم المستخدم، الرصيد، نوع الحساب)
    String sql = "UPDATE TbAccounts SET UsersID = ?, Balance = ?, AccountType = ? WHERE AccountID = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        // نحدد قيم المعاملات في الاستعلام من كائن الحساب المرسل
        pstmt.setString(1, account.getOwner().userId);  // تحديث رقم المستخدم المرتبط بالحساب
        pstmt.setDouble(2, account.getBalance()); // تحديث الرصيد

        // تحديث نوع الحساب حسب نوع الكلاس (ادخار أو جاري)
        if (account instanceof SavingsAccount) {
            pstmt.setString(3, "Saving");
        } else if (account instanceof CheckingAccount) {
            pstmt.setString(3, "Checking");
        } else {
            pstmt.setString(3, "Unknown");
        }

        // تحديد رقم الحساب الذي نريد تحديثه
        pstmt.setString(4, account.getAccountNumber());

        // تنفيذ التحديث، وإرجاع true إذا تم تحديث صف واحد على الأقل
        int affectedRows = pstmt.executeUpdate();
        return affectedRows > 0;

    } catch (SQLException e) {
        System.out.println("❌ Failed to update account: " + e.getMessage());
        return false;
    }
}
//--------------------------------------------------------------------------------------------------------
//    // حذف حساب
public boolean deleteAccount(String accountNumber) {
    String checkSql = "SELECT COUNT(*) FROM TbAccounts WHERE AccountID = ?";
    String deleteSql = "DELETE FROM TbAccounts WHERE AccountID = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement checkStmt = conn.prepareStatement(checkSql);
         PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {

        // تحقق أولاً من وجود الحساب
        checkStmt.setString(1, accountNumber);
        ResultSet rs = checkStmt.executeQuery();
        if (rs.next() && rs.getInt(1) == 0) {
            System.out.println("❌ الحساب رقم " + accountNumber + " غير موجود.");
            return false;
        }

        // لو الحساب موجود، نحذفه
        deleteStmt.setString(1, accountNumber);
        int affectedRows = deleteStmt.executeUpdate();

        return affectedRows > 0;

    } catch (SQLException e) {
        System.out.println("❌ فشل في حذف الحساب: " + e.getMessage());
        return false;
    }
}
}
