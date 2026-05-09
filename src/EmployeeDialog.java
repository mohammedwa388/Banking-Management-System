import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EmployeeDialog extends JDialog {
    public EmployeeDialog(BankSystem bankSystem ) {
        setSize(400, 400);
//        setLocationRelativeTo(parent);
        Container c = this.getContentPane();
        c.setLayout(new BorderLayout(10,10));

        JLabel titleLabel = new JLabel("Welcome, Employee", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        c.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(7, 1, 10, 10));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);
        Color btnColor = new Color(60, 63, 65);
        Color hoverColor = new Color(90, 120, 180);

        String [] buttons ={
        "1. View Customer Accounts",
        "2. Search Customer",
        "3. Generate Report",
        "4. Change Account Status",
        "5. Change User Password",
        "6. Modify Account Balance",
                "7. Logout"
    };
//        add(buttonsPanel, BorderLayout.CENTER);
        for (int i =0 ; i<buttons.length ; i++){
            JButton btn =new JButton(buttons[i]);
            btn.setFont(btnFont);
            btn.setForeground(Color.WHITE);
            btn.setBackground(btnColor);
            btn.setOpaque(true);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            Color originalColor = btn.getBackground();
            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(hoverColor);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(originalColor);
                }
            });

            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String buttonText = btn.getText();
                    switch (buttonText){
                        case "1. View Customer Accounts":
                            String username = JOptionPane.showInputDialog(null,"Enter Customer Username");
                            if (username == null) return;
                            User user=bankSystem.findUser(username);
                            if (user instanceof Customer){
                                user =(Customer)user;
                                if (((Customer) user).getAccounts().isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "ℹ️ You have no accounts yet.", "Info", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    String accountsInfo = "";
                                    for (Account accs : ((Customer) user).getAccounts()) {
                                        accountsInfo+=" Account Number: "+accs.getAccountNumber()+"\n"+
                                                "  Balance: $"+accs.getBalance()+"\n"+
                                                "  Status: "+accs.getStatus()+"\n"
                                                +"--------------------\n";
                                    }
                                    JOptionPane.showMessageDialog(null, accountsInfo.toString(), "📄 Your Accounts", JOptionPane.INFORMATION_MESSAGE);
                                }

                            } else {
                                JOptionPane.showMessageDialog(null, "❌ Only customers can view accounts.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                        case "2. Search Customer":
                            String searusername=JOptionPane.showInputDialog(null,"Enter User name");
                            if (searusername == null) return;
                            User searuser =bankSystem.findUser(searusername);
                            if (searuser instanceof Customer){
                                Customer serCustomer =(Customer) searuser;
                                String detals ="";
                                detals+="User Name "+serCustomer.getUsername()+"\n"+
                                        "Password "+serCustomer.getPassword()+"\n"+
                                        "Address "+serCustomer.getAddress()+"\n"+
                                        "Email"+serCustomer.getEmail()+"\n"+
                                        "----------------------------------------";
                                JOptionPane.showMessageDialog(null,detals);
                            }else {
                                JOptionPane.showMessageDialog(null,"❌ Only customers can view accounts.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                        case "3. Generate Report":
                           String repusername = JOptionPane.showInputDialog(null,"Enter customer username ");
                           if (repusername==null)return;
                           User user2 = bankSystem.findUser(repusername);
                            if (user2 instanceof Customer) {
                            Customer customer=(Customer) user2;
//                            JOptionPane.showMessageDialog(null,"User Name"+customer.getUsername()+"\n"+customer.getUserId()+
//                                    "--------------------------");
                                if (customer.getAccounts().isEmpty()){
                                    JOptionPane.showMessageDialog(null,"Not Found Account");
                                }else {
                                    for (Account acc : customer.getAccounts()) {
                                        for (Transaction tx : acc.getTransactions()) {
                                            JOptionPane.showMessageDialog(null, "Account: " + acc.getAccountNumber() + ", Balance: $" + acc.getBalance() + "\n" + tx.getTransactionDetails());
                                        }
                                    }
                                }
                } else {
                    System.out.println("❌ Customer not found.");
                }
                            break;
                        case "4. Change Account Status":
                            String accountNumber = JOptionPane.showInputDialog(null,"Enter AccountNumber ");
                            if (accountNumber==null)return;
                            Account account =bankSystem.findAccount(accountNumber);
                             if (account!=null){
                                 String newStits=JOptionPane.showInputDialog(null,"Enter New Status : 'Active' or 'Inactive' or 'Frozen' ");
                                 if (newStits.equalsIgnoreCase("Active") ||newStits.equalsIgnoreCase("Inactive")||newStits.equalsIgnoreCase("Frozen")) {
                                     account.setStatus(newStits);
                                     JOptionPane.showMessageDialog(null,"Status changed successfully");
                                     FileManager.saveAccounts(bankSystem.getAccounts());

                                 }else {
                                     JOptionPane.showMessageDialog(null,"Enter one of the three Status");
                                 }
                             }else {
                                 JOptionPane.showMessageDialog(null,"Triy agane");
                             }
                            break;
                        case "5. Change User Password":
                            String chaUserName = JOptionPane.showInputDialog(null,"Enter User Name ");
                            if (chaUserName==null)return;
                            User user1=bankSystem.findUser(chaUserName);
                            if (user1!=null){
                                String chaPassword=JOptionPane.showInputDialog(null,"Enter Your Password ");
                                if (chaPassword==null)return;
                                if (chaPassword.equalsIgnoreCase(user1.getPassword())) {
                                    JOptionPane.showMessageDialog(null, "User Name: " + user1.getUsername() + "\n" + "Name: " + user1.getName() + "\n" +
                                            "Password: " + user1.getPassword());
                                    String newPassword =JOptionPane.showInputDialog(null,"Enter new Password");
                                    if (newPassword==null)return;
                                    user1.setPassword(newPassword);
                                    FileManager.saveUsers(bankSystem.getUsers());
                                    JOptionPane.showMessageDialog(null,"Password changed successfully");
                                }else {
                                    JOptionPane.showMessageDialog(null,"Triy agane Password");
                                }
                            }else {
                                JOptionPane.showMessageDialog(null,"Not Found User");
                            }
                            break;
                        case "6. Modify Account Balance":
                            String moAccountnumber =JOptionPane.showInputDialog(null,"Enter Account Number ");
                            if (moAccountnumber==null)return;
                            Account account1 =bankSystem.findAccount(moAccountnumber);
                            if (account1!=null){
                                String newBalance=JOptionPane.showInputDialog(null,"Enter new Balance");
                                if (newBalance==null)return;
                                account1.setBalance(Double.parseDouble(newBalance));
                                FileManager.saveAccounts(bankSystem.getAccounts());
                                JOptionPane.showMessageDialog(null,"Balance changed successfully");
                            }else {
                                JOptionPane.showMessageDialog(null,"The account does not exist");
                            }
                            break;
                        case "7. Logout":
                            dispose();
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Unknown action!");
                    }
                }
            });
            buttonsPanel.add(btn);
            c.add(buttonsPanel , BorderLayout.CENTER);
        }
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
//        setVisible(true);
    }
}
