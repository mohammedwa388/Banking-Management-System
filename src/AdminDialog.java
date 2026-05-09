import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDialog extends JDialog {
    public AdminDialog(BankSystem bankSystem){
        this.setSize(500,500);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setModal(true);

        Container container =this.getContentPane();
        container.setLayout(new BorderLayout(10,10));

        String[] btns ={"1. View all users",
                        "2. Add a new employee",
                        "3. Edit/Delete User",
                        "4. Search for a user",
                        "5. View bank accounts",
                        "6. Logout"
        };

        JLabel titleLabel = new JLabel("Welcome, Admin", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        container.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(7, 1, 10, 10));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);
        Color btnColor = new Color(60, 63, 65);
        Color hoverColor = new Color(90, 120, 180);

        for (int i =0 ;i<btns.length;i++){
            JButton btn=new JButton(btns[i]);
            btn.setFont(btnFont);
            btn.setForeground(Color.WHITE);
            btn.setBackground(btnColor);
            btn.setOpaque(true);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(hoverColor);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(btnColor);
                }
            });

            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String btun =btn.getText();
                    switch (btun){
                        case "1. View all users":
                            String users=" ";
                            for (User user :bankSystem.getUsers()){
                                if (user instanceof Customer){
                                users+="---USER CUSTOMER---"+"\n"+"Account Number: "+user.getUsername()+"\n"+"Password: "+user.getPassword()+"\n"+"-----------------------"+"\n";
                            }else if (user instanceof Employee){
                                    users+="---USER EMPLOYEE---"+"\n"+"Account Number: "+user.getUsername()+"\n"+"Password: "+user.getPassword()+"\n"+"-----------------------"+"\n";
                                }else {
                                    users+="---USER ADMIN---"+"\n"+"Account Number: "+user.getUsername()+"\n"+"Password: "+user.getPassword()+"\n"+"-----------------------"+"\n";
                                }
                            }
                            JOptionPane.showMessageDialog(null,users);
                            break;
                        case "2. Add a new employee":

                            JPanel panel = new JPanel(new GridLayout(0, 1));

                            JTextField empIdField = new JTextField();
                            JTextField usernameField = new JTextField();
                            JPasswordField passwordField = new JPasswordField();
                            JTextField nameField = new JTextField();
                            JTextField emailField = new JTextField();

                            panel.add(new JLabel("Employee ID:"));
                            panel.add(empIdField);
                            panel.add(new JLabel("Username:"));
                            panel.add(usernameField);
                            panel.add(new JLabel("Password:"));
                            panel.add(passwordField);
                            panel.add(new JLabel("Name:"));
                            panel.add(nameField);
                            panel.add(new JLabel("Email:"));
                            panel.add(emailField);

                            int result = JOptionPane.showConfirmDialog(null, panel, "Enter Employee Details",
                                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                            if (result == JOptionPane.OK_OPTION) {
                                String empId = empIdField.getText();
                                String empUsername = usernameField.getText();
                                String empPass = new String(passwordField.getPassword());
                                String empName = nameField.getText();
                                String empEmail = emailField.getText();
                                if(empId.isEmpty() || empUsername.isEmpty() || empPass.isEmpty() || empName.isEmpty() || empEmail.isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                                    return;
                                }
                                if (!empEmail.contains("@") || !empEmail.contains(".")) {
                                    JOptionPane.showMessageDialog(null, "Invalid email format!", "Error", JOptionPane.ERROR_MESSAGE);
                                    return;
                                }
                                if (empPass.length() < 6) {
                                    JOptionPane.showMessageDialog(null, "Password must be at least 6 characters!", "Error", JOptionPane.ERROR_MESSAGE);
                                    return;
                                }

                                String summary = "ID: " + empId + "\nUsername: " + empUsername + "\nName: " + empName + "\nEmail: " + empEmail;
                                int confirm = JOptionPane.showConfirmDialog(null, summary, "Confirm Details", JOptionPane.YES_NO_OPTION);
                                if (confirm != JOptionPane.YES_OPTION) return;
                                Employee newEmp = new Employee(empId, empUsername, empPass, empName, empEmail);
                                bankSystem.addUser(newEmp);
                                FileManager.saveUsers(bankSystem.getUsers());
                                JOptionPane.showMessageDialog(null,"The employee has been added successfully");
                            }
                            break;
                        case "3. Edit/Delete User":
                            JPanel paneldusers=new JPanel(new GridLayout(0,1));
                            String[] detalls = new String[2];
                            String[] selectedUser = {" "};
                            for (User user:bankSystem.getUsers()){
                                JButton userButton = new JButton();
                                if (user instanceof Employee){
                                userButton.setText("---User Employee---");
                            }else if (user instanceof Customer){
                                    userButton.setText("---User Customer---");
                                }else {
                                    userButton.setText("---User Admin---");
                                }
                                userButton.addActionListener(new ActionListener() {
                                    @Override
                                    public void actionPerformed(ActionEvent e) {
                                        selectedUser[0] = userButton.getText();
                                        detalls[0] =user.getUsername();
                                        detalls[1]=user.getPassword();
                                    }
                                });
                                paneldusers.add(userButton);
                                paneldusers.add(new JLabel("User Name: " + user.getUsername()));
                                paneldusers.add(new JLabel("Password: " + user.getPassword()));

                            }
                            int oppt = JOptionPane.showConfirmDialog(null, paneldusers, "Users", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

                            if (oppt == JOptionPane.OK_OPTION) {
                                switch (selectedUser[0]) {
                                    case "---User Customer---":
                                    case "---User Employee---":
                                        String[] options = {"Delete User", "Change Password", "Cancel"};
                                        int choice = JOptionPane.showOptionDialog(
                                                null,
                                                "User Name: " + detalls[0] + "\nPassword: " + detalls[1],
                                                "Choose an action",
                                                JOptionPane.DEFAULT_OPTION,
                                                JOptionPane.QUESTION_MESSAGE,
                                                null,
                                                options,
                                                options[0]
                                        );

                                        if (choice == 0) {
                                            bankSystem.removeUser(detalls[0]);
                                            FileManager.saveUsers(bankSystem.getUsers());
                                            JOptionPane.showMessageDialog(null, "✔ User deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                        } else if (choice == 1) {
                                            String newPassword = JOptionPane.showInputDialog(null, "Enter new password for " + detalls[0]);
                                            if (newPassword != null && !newPassword.trim().isEmpty()) {
                                                for (User u : bankSystem.getUsers()) {
                                                    if (u.getUsername().equals(detalls[0])) {
                                                        u.setPassword(newPassword);
                                                        break;
                                                    }
                                                }
                                                FileManager.saveUsers(bankSystem.getUsers());
                                                JOptionPane.showMessageDialog(null, "🔑 Password updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                            }
                                        }
                                        break;
                                }
                            }
                            break;
                        case "4. Search for a user":
                            for (User user:bankSystem.getUsers()){
                                String searchUsername = JOptionPane.showInputDialog(null,"Enter UserName","Search for a user"
                                ,JOptionPane.OK_CANCEL_OPTION);
                                if (searchUsername==null)return;
                                User foundUser =bankSystem.findUser(searchUsername);
                                JOptionPane.showMessageDialog(null,"Account Number: "+foundUser.getUsername()+"\n"
                                +"Password: "+foundUser.password);
                                return;
                            }
                            break;
                        case "5. View bank accounts":
                            String accounts=" ";
                            for (Account account :bankSystem.getAccounts()){
                                if (account instanceof SavingsAccount){
                                    accounts+="SavingsAccount\n"+"AccountNumber: "+account.getAccountNumber()+"\n"+
                                            "Owner: "+account.getOwner().getUsername()+"\n"+
                                            "Balance: "+account.getBalance()+"\n"+
                                            "Status: "+account.getStatus()+"\n"+"----------------------------------------------\n";
                                }
                                if (account instanceof  CheckingAccount){
                                    accounts+=account.getAccountType()+"\n"+"AccountNumber: "+account.getAccountNumber()+"\n"+
                                            "Owner: "+account.getOwner().getUsername()+"\n"+
                                            "Balance: "+account.getBalance()+"\n"+
                                            "Status: "+account.getStatus()+"\n"+"----------------------------------------------\n";
                                }
                            }
                            JTextArea textArea = new JTextArea(accounts);
                            textArea.setEditable(false);
                            textArea.setFont(new Font("monospaced", Font.PLAIN, 12)); // خط موحد وواضح
                            JScrollPane scrollPane = new JScrollPane(textArea);
                            scrollPane.setPreferredSize(new Dimension(500, 300)); // حجم مناسب للنافذة

                            JOptionPane.showMessageDialog(null, scrollPane, "Accounts List", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        case "6. Logout":
                            dispose();
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Unknown action!");
                    }
                }
            });

            buttonsPanel.add(btn);
            container.add(buttonsPanel , BorderLayout.CENTER);
        }
//        ------------------------------------------------------------------------
        this.setVisible(true);
    }
}
