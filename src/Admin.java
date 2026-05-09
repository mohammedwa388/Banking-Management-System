//4. Admin (Extends Employee)
//• Responsibility: System administration and management
//• Key Attributes: securityClearance, adminPrivileges
//• Key Methods: createEmployee(), modifySystemSettings(), overrideTransactionLimits()

import java.util.Scanner;

public class Admin extends Employee {
    private String securityClearance;
    private boolean adminPrivileges;

    public Admin(String userId, String username, String password, String name, String email) {
        super(userId, username, password, name, email);
        this.securityClearance = "5";
        this.setAdminPrivileges(true);
    }

//    -------------------------------------------------------------------------------
    public boolean isAdminPrivileges() {
        return adminPrivileges;
    }

    public void setAdminPrivileges(boolean adminPrivileges) {
        this.adminPrivileges = adminPrivileges;
    }

    public String getSecurityClearance() {
        return securityClearance;
    }

    public void setSecurityClearance(String securityClearance) {
        this.securityClearance = securityClearance;
    }

//    --------------------------------------------------------------------------------------------------------
    public Employee createEmployee(String userId, String username, String password, String name, String email
            , String employeeId, String position) {
        System.out.println("✅ New employee created: " + username);
        return new Employee(userId, username, password, name, email);
    }
//public void  createEmployee() {
//    Scanner scanner =new Scanner(System.in);
//    FileManager fileManager =new FileManager();
//    System.out.print("Enter new employee username: ");
//    String newUsername = scanner.nextLine();
//    System.out.print("Enter password: ");
//    String newPassword = scanner.nextLine();
//    System.out.print("Enter User Id: ");
//    String userid = scanner.nextLine();
//    System.out.print("Enter Name: ");
//    String name = scanner.nextLine();
//    System.out.print("Enter Email: ");
//    String email = scanner.nextLine();
//    if (newPassword.length() < 6) {
//        System.out.println("❌ Password must be at least 6 characters.");
//    }
//    User newEmployee = new Employee(newUsername, newPassword,userid , name, email);
//    bankSystem.addUser(newEmployee);
//    fileManager.saveUsersToFile(FileManager.getUserFile());
//    System.out.println("✅ Employee added successfully.");
//}


//----------------------------------------------------------------
    private String systemName = "Banking System";
    private boolean allowOverdraft = false;
    private double maxTransactionLimit = 10000.0;

        public void modifySystemSettings () {
            Scanner scanner = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n--- Modify System Settings ---");
                System.out.println("1. Change System Name");
                System.out.println("2. Toggle Overdraft Permission");
                System.out.println("3. Set Max Transaction Limit");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter new system name: ");
                        systemName = scanner.nextLine();
                        System.out.println("System name updated.");
                        break;
                    case 2:
                        allowOverdraft = !allowOverdraft;
                        System.out.println("Overdraft is now " + (allowOverdraft ? "enabled" : "disabled") + ".");
                        break;
                    case 3:
                        System.out.print("Enter new max transaction limit: ");
                        maxTransactionLimit = scanner.nextDouble();
                        System.out.println("Transaction limit updated.");
                        break;
                    case 0:
                        System.out.println("Exiting settings...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } while (choice != 0);
        }

    public String getSystemName() {
        return systemName;
    }

    public boolean isAllowOverdraft() {
        return allowOverdraft;
    }

    public double getMaxTransactionLimit() {
        return maxTransactionLimit;
    }
//-----------------------------------------------------------------------------------------------
        public boolean overrideTransactionLimits (SavingsAccount account){
            account.setWithdrawalsThisMonth(0);
            System.out.println("🔄 Transaction limits overridden for account: " + account.getAccountNumber());
            return true;
        }

        public void showAdminMenu (BankSystem bankSystem){
            AdminDialog adminDialog = new AdminDialog(bankSystem);
//        Scanner scanner = new Scanner(System.in);
//        int choice;
//        do {
//            System.out.println("\n🏛️ Admin Menu:");
//            System.out.println("1. View all users");
//            System.out.println("2. Add a new employee");
//            System.out.println("3. Delete user");
//            //
//            System.out.println("4. Search for a user");
//            System.out.println("5. Change user password");
//            System.out.println("6. View bank accounts");
//            System.out.println("7. Logout");
//            System.out.print("Choose an option: ");
//            choice = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (choice) {
//                case 1:
//                    for (User user : bankSystem.getUsers()) {
//                        System.out.println("Account Number: "+user.getUsername()+"|| Password: "+user.getPassword());
//                    }
//                    break;
//
//                case 2:
//                    System.out.print("Enter employee ID: ");
//                    String empId = scanner.nextLine();
//                    System.out.print("User Name: ");
//                    String empUsername = scanner.nextLine();
//                    System.out.print("Password: ");
//                    String empPass = scanner.nextLine();
//                    System.out.print("Name: ");
//                    String empName = scanner.nextLine();
//                    System.out.print("Email : ");
//                    String empEmail = scanner.nextLine();
//
//                    Employee newEmp = new Employee(empId, empUsername, empPass, empName, empEmail);
//                    bankSystem.addUser(newEmp);
//                    FileManager.saveUsers(bankSystem.getUsers());
//                    System.out.println("✅ The employee has been added successfully");
//                    break;
//
//                case 3:
//                    System.out.print("Enter username to delete: ");
//                    String delUsername = scanner.nextLine();
//                    boolean deleted = bankSystem.removeUser(delUsername);
//                    if (deleted) {
//                        System.out.println("✅ User deleted");
//                        FileManager.saveUsers(bankSystem.getUsers());
//                    } else {
//                        System.out.println("❌ User not found");
//                    }
//                    break;
//
//                case 4:
//                    System.out.print("Enter username to search: ");
//                    String searchUsername = scanner.nextLine();
//                    User foundUser = bankSystem.findUser(searchUsername);
//                    if (foundUser != null) {
//                        System.out.println("Account User Name || "+foundUser.getUsername());
//                    } else {
//                        System.out.println("❌ User not found");
//                    }
//                    break;
//
//                case 5:
//                    System.out.print("Enter your username: ");
//                    String targetUser = scanner.nextLine();
//                    User userToChange = bankSystem.findUser(targetUser);
//                    if (userToChange != null) {
//                        System.out.print("Enter new password: ");
//                        String newPass = scanner.nextLine();
//                        userToChange.setPassword(newPass);
//                        FileManager.saveUsers(bankSystem.getUsers());
//                        System.out.println("✅ Your password has been changed");
//                    } else {
//                        System.out.println("❌ User not found");
//                    }
//                    break;
//
//                case 6:
//                    for (Account acc : bankSystem.getAccounts()) {
//                        System.out.println("Account Type: "+acc.getAccountType()+" || "+"Account Number: "+acc.getAccountNumber()
//                                +" || "+"Account owner: "+ acc.getOwner().getUsername()
//                        );
//                    }
//                    break;
//
//                case 7:
//                    System.out.println("🚪 Logged out.");
//                    break;
//
//                default:
//                    System.out.println("❌ Invalid choice.");
//            }
//
//        } while (choice != 7);
        }
    public String getType(){
        return "Admin";
    }
    }
