import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // إضافة معاملة جديدة لقاعدة البيانات
    public boolean insertTransaction(Transaction transaction) {
        String sql = "INSERT INTO TbTransactions (TransactionID, TimeStamp, Type, Amount, SourceAccountID, DestinationAccountID, Status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, transaction.getTransactionId());
            pstmt.setTimestamp(2, Timestamp.valueOf(transaction.getTimestamp()));
            pstmt.setString(3, transaction.getType());
            pstmt.setDouble(4, transaction.getAmount());

            // ممكن يكون الحساب المصدر أو الوجهة null (مثلاً في حالة الإيداع أو السحب)
            if (transaction.getSourceAccount() != null) {
                pstmt.setString(5, transaction.getSourceAccount().getAccountNumber());
            } else {
                pstmt.setNull(5, Types.VARCHAR);
            }

            if (transaction.getDestinationAccount() != null) {
                pstmt.setString(6, transaction.getDestinationAccount().getAccountNumber());
            } else {
                pstmt.setNull(6, Types.VARCHAR);
            }

            pstmt.setString(7, transaction.getStatus());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to insert transaction: " + e.getMessage());
            return false;
        }
    }
//    -------------------------------------------------
public static List<Transaction> getAllTransactions(BankSystem bankSystem) {
    List<Transaction> transactions = new ArrayList<>();
    String sql = "SELECT * FROM TbTransactions ORDER BY TimeStamp DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            String transactionId = rs.getString("TransactionID");
            LocalDateTime timestamp = rs.getTimestamp("TimeStamp").toLocalDateTime();
            String type = rs.getString("Type");
            double amount = rs.getDouble("Amount");
            String sourceAccountId = rs.getString("SourceAccountID");
            String destinationAccountId = rs.getString("DestinationAccountID");
            String status = rs.getString("Status");

            // جلب الحسابات المرتبطة بالمعاملة
            Account sourceAccount = bankSystem.findAccount(sourceAccountId);
            Account destinationAccount = bankSystem.findAccount(destinationAccountId);

            Transaction transaction = new Transaction(type, amount, sourceAccount, destinationAccount, status);
            transaction.setTransactionId(transactionId);
            transaction.setTimestamp(timestamp);

            transactions.add(transaction);
        }
    } catch (SQLException e) {
        System.out.println("❌ Failed to get all transactions: " + e.getMessage());
    }

    return transactions;
}
//---------------------------------------------------------------------------------------------------
public static List<Transaction> getTransactionsByAccountId(String accountId, BankSystem bankSystem) {
    List<Transaction> transactions = new ArrayList<>();
    String sql = "SELECT * FROM TbTransactions WHERE SourceAccountID = ? OR DestinationAccountID = ? ORDER BY TimeStamp DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, accountId);
        pstmt.setString(2, accountId);

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            String transactionId = rs.getString("TransactionID");
            LocalDateTime timestamp = rs.getTimestamp("TimeStamp").toLocalDateTime();
            String type = rs.getString("Type");
            double amount = rs.getDouble("Amount");
            String sourceAccountId = rs.getString("SourceAccountID");
            String destinationAccountId = rs.getString("DestinationAccountID");
            String status = rs.getString("Status");

            Account sourceAccount = bankSystem.findAccount(sourceAccountId);
            Account destinationAccount = bankSystem.findAccount(destinationAccountId);

            Transaction transaction = new Transaction(type, amount, sourceAccount, destinationAccount, status);
            transaction.setTransactionId(transactionId);
            transaction.setTimestamp(timestamp);

            transactions.add(transaction);
        }
    } catch (SQLException e) {
        System.out.println("❌ Failed to get transactions by account ID: " + e.getMessage());
    }

    return transactions;
}
//-----------------------------------------------------------------------------------------------------
public static boolean updateTransactionStatus(String transactionId, String newStatus) {
    String sql = "UPDATE TbTransactions SET Status = ? WHERE TransactionID = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, newStatus);
        pstmt.setString(2, transactionId);

        int affectedRows = pstmt.executeUpdate();
        return affectedRows > 0;

    } catch (SQLException e) {
        System.out.println("❌ Failed to update transaction status: " + e.getMessage());
        return false;
    }
}
// --------------------------------------------------------------------------------------
}
