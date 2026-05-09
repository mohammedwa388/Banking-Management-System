import java.io.*;
import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

//10. FileManager
//• Responsibility: Handles data persistence using files
//• Key Methods: saveUsers(), loadUsers(), saveAccounts(), loadAccounts()

public class FileManager {

    private static final String USER_FILE = "D:\\Banking Management\\users.txt";
    private static final String ACCOUNT_FILE = "D:\\Banking Management\\Accounts.txt";

    public static String getUserFile() {
        return USER_FILE;
    }

    public static String getAccountFile() {
        return ACCOUNT_FILE;
    }
//    public static void saveUsers(ArrayList<User> users) {
    ////        try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(USER_FILE)))) {
    ////            String userType=null;
    ////            for (User user : users) {
    ////                if (user instanceof Admin) {
    ////                    userType = "Admin";
    ////                } else if (user instanceof Customer) {
    ////                    userType = "Customer";
    ////                } else {
    ////                    userType = "Employee";
    ////                }
    ////                writer.write(userType + "," + user.getUserId() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getName() + "," + user.getEmail());
    ////                writer.newLine();
    ////            }
    ////            System.out.println("✅ Users saved successfully.");
    ////        } catch (IOException e) {
    ////            System.out.println("❌ Error saving users: " + e.getMessage());
    ////        }
    ////    }

    public static void saveUsers(ArrayList<User> users) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(new File(USER_FILE)))) {
            String userType = null;
            for (User user : users) {
                if (user instanceof Admin) {
                    userType = "Admin";
                } else if (user instanceof Customer) {
                    userType = "Customer";
                } else {
                    userType = "Employee";
                }
//                writer.write(userType + "," + user.getUserId() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getName() + "," + user.getEmail());
//                writer.println();
                writer.println(userType + "," + user.getUserId() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getName() + "," + user.getEmail());
            }
            System.out.println("✅ Users saved successfully.");
        } catch (IOException e) {
            System.out.println("❌ Error saving users: " + e.getMessage());
        }
    }
//    -------------------------------------------------------------------------------------------------

    public static ArrayList<User> loadUsers(BankSystem bankSystem) {
        Scanner scanner =new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                User user = null;
                if (data[0].equals("Customer")) {
                    String accountnumber=data[1];
                    user = new Customer(accountnumber, data[2], data[3], data[4], data[5]); // إنشاء كائن Customer
                    bankSystem.addUser(user);
                } else if (data[0].equals("Employee")) {
                    user = new Employee(data[1], data[2], data[3], data[4], data[5]); // إنشاء كائن Employee
                    bankSystem.addUser(user);
                }else if (data[0].equals("Admin")){
                    user =new Admin(data[1], data[2], data[3], data[4], data[5]);
                    bankSystem.addUser(user);
                }
                if (user != null) {
                    users.add(user);
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Error loading users: " + e.getMessage());
        }
        return users;
    }

    //    --------------------------------------------------------------------------------------------------
    public static void saveAccounts(ArrayList<Account> accounts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(ACCOUNT_FILE)))) {
            for (Account account : accounts) {
                String accountType = account instanceof CheckingAccount ? "Checking" : "Savings"; // تحديد نوع الحساب
                writer.write(accountType + "," + account.getAccountNumber() + "," + account.getBalance() + "," + account.getOwner().getUsername()+","+account.getStatus());
                writer.newLine();
            }
//            System.out.println("✅ Accounts saved successfully.");
        } catch (IOException e) {
//            System.out.println("❌ Error saving accounts: " + e.getMessage());
        }
    }
//    ---------------------------------------------------------------------------------------------------
public static ArrayList<Account> loadAccounts(ArrayList<User> users ,BankSystem bankSystem) {
    ArrayList<Account> accounts = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(new File(ACCOUNT_FILE)))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            Account account = null;
            User owner = null;

            // البحث عن صاحب الحساب (المالك)
            for (User user : users) {
                if (user.getUsername().equalsIgnoreCase(data[3])) {
                    owner = user;
                    break;
                }
            }

            if (data[0].equalsIgnoreCase("Checking")) {
                account = new CheckingAccount(data[1], (Customer) owner);
            } else if (data[0].equalsIgnoreCase("Savings")) {
                account = new SavingsAccount(data[1], (Customer) owner,0.2 , 100, 3);
                account.setBalance(Double.parseDouble(data[2]));
            }

            if (account != null) {
                accounts.add(account);
                bankSystem.addAccount(account);
                ((Customer) owner).addAccount(account);
            }
        }
    } catch (IOException e) {
        System.out.println("❌ Error loading accounts: " + e.getMessage());
    }
    return accounts;
}
//   --------------------------------------------------------------------------------------

}


