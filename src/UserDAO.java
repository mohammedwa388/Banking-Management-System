import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // إضافة مستخدم (أي نوع من User subclasses)
    public boolean insertUser(User user) {
        String sql = "INSERT INTO TbUsers (UsersID, UserName, Password, Name, Email, Type) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getName());
            pstmt.setString(5, user.getEmail());
            pstmt.setString(6, user.getType());  // type ممكن تكون "admin" أو "customer" أو غيرها

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0 ;

        } catch (SQLException e) {
            System.out.println("❌ Failed to insert user: " + e.getMessage());
            return false;
        }
    }

    // الحصول على مستخدم بواسطة الـ ID
    public User getUserById(String id) {
        String sql = "SELECT * FROM users WHERE UserID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String type = rs.getString("type");
                User user = null;

                if (type.equalsIgnoreCase("customer")) {
                    user = new Customer(
                            rs.getString("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                } else if (type.equalsIgnoreCase("admin")) {
                    // Admin يرث من Employee
                    user = new Admin(
                            rs.getString("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                } else if (type.equalsIgnoreCase("employee")) {
                    user = new Employee(
                            rs.getString("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                }

                return user;
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to get user by id: " + e.getMessage());
        }
        return null;
    }

    // الحصول على كل المستخدمين
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM TbUsers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String type = rs.getString("Type");
                User user = null;

                switch (type.toLowerCase()) {
                    case "customer":
                        user = new Customer(
                                rs.getString("UsersID"),
                                rs.getString("UserName"),
                                rs.getString("Password"),
                                rs.getString("Name"),
                                rs.getString("Email")
                        );
                        break;
                    case "employee":
                        user = new Employee(
                                rs.getString("UsersID"),
                                rs.getString("UserName"),
                                rs.getString("Password"),
                                rs.getString("Name"),
                                rs.getString("Email")
                        );
                        break;
                    case "admin":
                        user = new Admin (
                                rs.getString("UsersID"),
                                rs.getString("UserName"),
                                rs.getString("Password"),
                                rs.getString("Name"),
                                rs.getString("Email")
                        );
                        break;
                }
                if (user != null) users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to get all users: " + e.getMessage());
        }
        return users;
    }

    // تحديث بيانات مستخدم
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET username = ?, password = ?, name = ?, email = ?, type = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getName());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getType());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to update user: " + e.getMessage());
            return false;
        }
    }

    // حذف مستخدم
    public boolean deleteUser(String id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to delete user: " + e.getMessage());
            return false;
        }
    }
}