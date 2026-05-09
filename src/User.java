import java.util.Scanner;

//1. User (Abstract Class)
//• Responsibility: Base class for all users in the system
//• Key Attributes: userId, username, password, name, email
//• Key Methods: login(), logout(), updateProfile()

public abstract class User {
    protected String userId;
    protected String username;
    protected String password;
    protected String name;
    protected String email;

    public User(String userId, String username, String password, String name, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }


    public void logout() {
        System.out.println(name + " has logged out.");
    }


    public void updateProfile() {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Update Profile: ");
        System.out.println("1. Update User Name");
        System.out.println("2. Update Password");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");
        int choice1 = scanner.nextInt();
        scanner.nextLine();
        switch (choice1) {
            case 1:
                System.out.println("Update User Name");
                System.out.println("Enter User Name");
                String userNsme = scanner.nextLine();
                System.out.println("Enter New User Name");
                String newuserNsme = scanner.nextLine();
                System.out.println("Enter Password");
                String psaaword = scanner.nextLine();
                if (this.getUsername().equalsIgnoreCase(userNsme) && this.getPassword().equalsIgnoreCase(psaaword)) {
                    this.setUsername(newuserNsme);

                    System.out.println("The User Name has been changed");
                } else {
                    System.out.println("Incorrect password or username. Try again");
                }
                break;
            case 2:
                System.out.println("Update Password");
                System.out.println("Enter User Name");
                String userNsme1 = scanner.nextLine();
                System.out.println("Enter Password");
                String psaaword1 = scanner.nextLine();
                System.out.println("Enter New Password");
                String newPsaaword = scanner.nextLine();
                if (this.getUsername().equalsIgnoreCase(userNsme1) && this.getPassword().equalsIgnoreCase(psaaword1)) {
                    this.setPassword(newPsaaword);
                    System.out.println("The Password has been changed");

                } else {
                    System.out.println("Incorrect password or username. Try again");
                }
                break;
            case 3:
                this.logout();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    public String getType(){
        return "User";
    }
}
