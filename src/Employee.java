import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

//3. Employee (Extends User)
//• Responsibility: Handles employee operations for managing customers
//• Key Attributes: employeeId, position
//• Key Methods: viewCustomerAccounts(), searchCustomer(), generateReport()

public class Employee extends User {
    private String employeeId;
    private String position;

    public Employee(String userId, String username, String password, String name, String email) {
        super(userId, username, password, name, email);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

//    public void viewCustomerAccounts(){
//        for (User user: bankSystem.getUsers()){
//            System.out.println(user instanceof Customer);
//            System.out.println(user.toString());
//        }
//    }

    public void viewCustomerAccounts(Customer customer , BankSystem bankSystem) {
        System.out.println("🔍 Viewing accounts for: " + customer.getUsername());
        customer.viewAccounts();
    }

    public Customer searchCustomer(String username, BankSystem bankSystem) {
        for (User user : bankSystem.getUsers()) {
            if (user instanceof Customer && user.getUsername().equals(username)) {
                System.out.println("✅ Customer found: " + user.getUsername());
                return (Customer) user;
            }
        }
        System.out.println("❌ Customer not found.");
        return null;
    }

    public void generateReport(Customer customer) {
        System.out.println("📄 Report for customer: " + customer.getUsername());
        for (Account acc : customer.getAccounts()) {
            System.out.println("Account: " + acc.getAccountNumber() + ", Balance: $" + acc.getBalance());
            for (Transaction tx : acc.getTransactions()) {
                System.out.println(tx.getTransactionDetails());
            }
        }
    }

//
public void showEmployeeMenu(BankSystem bankSystem) {
        EmployeeDialog employeeDialog =new EmployeeDialog(bankSystem );
//        employeeDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        employeeDialog.setModal(true);
        employeeDialog.setSize(500,500);
        employeeDialog.setLocationRelativeTo(null);

        employeeDialog.setResizable(false);
        employeeDialog.setVisible(true);
//    Scanner scanner = new Scanner(System.in);
//    int choice;
//
//    do {
//        System.out.println("\n📋 Employee Menu:");
//        System.out.println("1. View Customer Accounts");
//        System.out.println("2. Search Customer");
//        System.out.println("3. Generate Report");
//        /////
//        System.out.println("4. Change account status");
//        System.out.println("5. Change user password");
//        System.out.println("6. Modify account balance");
//        System.out.println("7. Logout");
//        System.out.print("Choose an option: ");
//        choice = scanner.nextInt();
//        scanner.nextLine();
//        switch (choice) {
//            case 1:
//                System.out.print("Enter Customer Username: ");
//                String username = scanner.next();
//                User user = bankSystem.findUser(username);
//                if (user instanceof Customer) {
//                    ((Customer) user).viewAccounts();
//                } else {
//                    System.out.println("❌ Customer not found.");
//                }
//                break;
//
//            case 2:
//                System.out.println("Enter User Name Search Customer");
//                String userName=scanner.nextLine();
//                searchCustomer(userName, bankSystem);
//                break;
//
//            case 3:
//                System.out.print("🔍 Enter customer username: ");
//                String inusername = scanner.nextLine();
//                User user2 = bankSystem.findUser(inusername);
//                if (user2 instanceof Customer) {
//                    Customer customer=(Customer) user2;
//                    generateReport((Customer) user2);
//                } else {
//                    System.out.println("❌ Customer not found.");
//                }
//                break;
//            case 4:
//                System.out.print("Enter the account number:  ");
//                String accountNum = scanner.nextLine();
//                Account accToChange = bankSystem.findAccount(accountNum);
//                if (accToChange != null) {
//                    System.out.print("Enter the new status(Active, Inactive, Frozen): ");
//                    String newStatus = scanner.nextLine();
//                    accToChange.setStatus(newStatus);
//                    System.out.println("✅ Status changed successfully ");
//                } else {
//                    System.out.println("❌ Account does not exist ");
//                }
//                break;
//            case 5 :
//                System.out.print("Enter your username to change your password: ");
//                String usernameChangePassword = scanner.nextLine();
//                User userToChange = bankSystem.findUser(usernameChangePassword);
//                if (userToChange != null) {
//                    System.out.print("Enter the new password: ");
//                    String newPassword = scanner.nextLine();
//                    userToChange.setPassword(newPassword);
//                    FileManager.saveUsers(bankSystem.getUsers());
//                    System.out.println("✅ The password has been changed.");
//                } else {
//                    System.out.println("❌ User does not exist");
//                }
//                break;
//            case 6:
//                System.out.print("Enter the account number:  ");
//                String accToEditBalance = scanner.nextLine();
//                Account account = bankSystem.findAccount(accToEditBalance);
//                if (account != null) {
//                    System.out.print("Enter the new balance: ");
//                    double newBalance = scanner.nextDouble();
//                    scanner.nextLine();
//                    account.setBalance(newBalance);
//                    FileManager.saveAccounts(bankSystem.getAccounts());
//                    FileManager.saveUsers(bankSystem.getUsers());
//                    System.out.println("✅ The balance has been modified");
//                } else {
//                    System.out.println("❌ Account does not exist");
//                }
//                break;
//            case 7:
//                System.out.println("🚪 Logged out.");
//                break;
//
//            default:
//                System.out.println("❌ Invalid choice.");
//        }
//    } while (choice != 7);
}

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId='" + employeeId + '\'' +
                ", position='" + position + '\'' +
                "} " + super.toString();
    }
    public String getType(){
        return "Employee";
    }
}
