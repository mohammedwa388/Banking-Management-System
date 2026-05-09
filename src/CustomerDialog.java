import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CustomerDialog extends JDialog {

    private User userLogin;
    private UserDAO userDAO = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();

    public CustomerDialog(BankSystem bankSystem , User userLogin) {

        this.userLogin = userLogin;
//        super(parent, "Bank Menu", true);
        this.setSize(400, 500);
        this.setLocationRelativeTo(null);
        Container c = this.getContentPane();
//        setModal(true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

//        ----------------------------------------------------------------------
        JPanel animatedPanel = new JPanel() {
            float hue = 0;

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                hue += 0.001;
                if (hue > 1) hue = 0;
                Color color1 = Color.getHSBColor(hue, 0.5f, 1.0f);
                Color color2 = Color.getHSBColor((hue + 0.1f) % 1.0f, 0.5f, 1.0f);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

//        ----------------------------------------------------------------------------------------------
        animatedPanel.setLayout(new GridBagLayout());
        animatedPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Timer to repaint for animation
        new Timer(20, e -> animatedPanel.repaint()).start();
//        ------------------------------------------------------------------------------------------------
        // Button names
        String[] buttonNames = {
                "Open New Account",
                "View My Accounts",
                "Make Transaction",
                "View Transaction History",
                "Withdraw",
                "Deposit",
                "Logout"
        };

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);
        Color btnColor = new Color(60, 63, 65);
        Color hoverColor = new Color(90, 120, 180);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        for (int i = 0; i < buttonNames.length; i++) {
            JButton btn = new JButton(buttonNames[i]);
            btn.setFont(btnFont);
            btn.setForeground(Color.WHITE);
            btn.setBackground(btnColor);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            // Hover effect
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
//            ----------------------------------------------------------------------------------------------
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String buttonText = btn.getText();
                    switch (buttonText) {
                        case "Open New Account":
                            String type = JOptionPane.showInputDialog(null, "➕ Enter account type (Checking: C / Savings: S)");

                            if (type == null) return; // لو قفل الرسالة

                            Account account = null;
                            if (type.equalsIgnoreCase("C")) {

                                String accountNumber = JOptionPane.showInputDialog(null, "Enter Account Number:");
                                if (accountNumber == null) return;

                                account = new CheckingAccount(accountNumber, (Customer) userLogin); // لازم تمرر العميل هنا
                                bankSystem.addAccount(account);
                                FileManager.saveAccounts(bankSystem.getAccounts());
// ---------------------------------
                                boolean success = accountDAO.insertAccount(account);
                                if (success) {
                                    JOptionPane.showMessageDialog(null, "✅ Checking Account created successfully and saved to DB!");
                                } else {
                                    JOptionPane.showMessageDialog(null, "❌ Failed to save the Checking Account to DB.");
                                }
//                                ---------------------------------------
                                JOptionPane.showMessageDialog(null, "✅ Checking Account created successfully!");

                            } else if (type.equalsIgnoreCase("S")) {
                                // ✨ نطلب الإيداع المبدئي
                                String initialDepositStr = JOptionPane.showInputDialog(null, "💵 Enter initial deposit (>100$):");
                                if (initialDepositStr == null) return;

                                try {
                                    double initialDeposit = Double.parseDouble(initialDepositStr);
                                    if (initialDeposit >= 100) {
                                        String accountNumber = JOptionPane.showInputDialog(null, "Enter Account Number:");
                                        if (accountNumber == null) return;

                                        account = new SavingsAccount(accountNumber, (Customer) userLogin, 0.3, 100, 5);
                                        account.deposit(initialDeposit);
                                        bankSystem.addAccount(account);
                                        // === بداية التعديل: حفظ حساب الادخار في الداتا بيز ===
                                        boolean success = accountDAO.insertAccount(account);
                                        if (success) {
                                            JOptionPane.showMessageDialog(null, "✅ Savings Account created successfully and saved to DB!");
                                        } else {
                                            JOptionPane.showMessageDialog(null, "❌ Failed to save the Savings Account to DB.");
                                        }
                                        // === نهاية التعديل ===
                                        FileManager.saveAccounts(bankSystem.getAccounts());

                                        JOptionPane.showMessageDialog(null, "✅ Savings Account created successfully!");
                                    } else {
                                        JOptionPane.showMessageDialog(null, "❌ Savings Account requires at least $100 initial deposit.");
                                    }
                                } catch (NumberFormatException ex) {
                                    JOptionPane.showMessageDialog(null, "❌ Invalid deposit amount.");
                                }
                            } else {
                                JOptionPane.showMessageDialog(null, "❌ Invalid account type.");
                            }

                            // ✅ لو الحساب اتفتح بنجاح نفتح شاشة الحساب (ممكن تضيف هنا كود فتح شاشة openAccount لو عايز)
                            if (account != null) {
                                ((Customer) userLogin).openAccount(account);
                            }
                            break;
                        case "View My Accounts":
                            if (userLogin instanceof Customer) {
                                Customer customer = (Customer) userLogin;

                                if (customer.getAccounts().isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "ℹ️ You have no accounts yet.", "Info", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    StringBuilder accountsInfo = new StringBuilder();
                                    for (Account accs : customer.getAccounts()) {
                                        accountsInfo.append("• Account Number: ").append(accs.getAccountNumber()).append("\n")
                                                .append("  Balance: $").append(accs.getBalance()).append("\n")
                                                .append("  Status: ").append(accs.getStatus()).append("\n")
                                                .append("--------------------\n");
                                    }
                                    JOptionPane.showMessageDialog(null, accountsInfo.toString(), "📄 Your Accounts", JOptionPane.INFORMATION_MESSAGE);
                                }

                            } else {
                                JOptionPane.showMessageDialog(null, "❌ Only customers can view accounts.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            break;
                        case "Make Transaction":
                            String fromAccNum = JOptionPane.showInputDialog(null,"Enter Enter your account number");
                            if (fromAccNum==null)return;
                            String toAccNum = JOptionPane.showInputDialog(null,"Enter recipient account number");
//                            if (toAccNum==null)return;
                            String amount =JOptionPane.showInputDialog(null,"Enter amount to transfer");
//                            if (amount==null)return;
                            double damount =Double.parseDouble(amount);

                            Account from = bankSystem.findAccount(fromAccNum);
                            Account to = bankSystem.findAccount(toAccNum);

                            if (from != null && to != null) {
//                                -----------------------------------
                                boolean updatedFrom = accountDAO.updateAccount(from);
                                boolean updatedTo = accountDAO.updateAccount(to);

                                if (updatedFrom && updatedTo) {
                                    JOptionPane.showMessageDialog(null,"✅ Transaction completed and accounts updated in DB.");
                                } else {
                                    JOptionPane.showMessageDialog(null,"⚠️ Transaction done but failed to update DB.");
                                }
//                                ------------------------------
                                ((Customer)userLogin).makeTransaction(from, to, damount);
                            FileManager.saveAccounts(bankSystem.getAccounts());
                            } else {
                            JOptionPane.showMessageDialog(null,"❌ Invalid account number");
                            }
                            break;
                        case "View Transaction History":
                            String accNum = JOptionPane.showInputDialog(null, "Enter account number to view transactions ");
                            if (accNum==null)return;
                            Account acc = bankSystem.findAccount(accNum);
                if (acc != null && bankSystem.getAccounts().contains(acc)) {
                    for (Transaction tx : acc.getTransactions()) {
                        JOptionPane.showMessageDialog(null,tx.getTransactionDetails());
                    }
                } else {
                    JOptionPane.showMessageDialog(null,"❌ Account not found or not yours");
                }
                            break;
                        case "Withdraw":
                            String witAccountNumber =JOptionPane.showInputDialog(null,"Enter Your Account Number");
                            if (witAccountNumber==null)return;
                            Account accou =bankSystem.findAccount(witAccountNumber);
                            if (accou !=null ){
                                String witamount =JOptionPane.showInputDialog(null,"Enter amount");
                                accou.withdraw(Double.parseDouble(witamount) );
                                JOptionPane.showMessageDialog(null,"The draw has been made");
                                FileManager.saveAccounts(bankSystem.getAccounts());
                            }else {
                                JOptionPane.showMessageDialog(null,"try again");
                            }
                            break;
                        case "Deposit":
                            String accountnumber =JOptionPane.showInputDialog(null,"Enter Account Number ");
                            if (accountnumber==null)return;
                            Account deAccount = bankSystem.findAccount(accountnumber);
                            if (deAccount !=null){
                                String deamount =JOptionPane.showInputDialog(null,"Enter Deposit Amount ");
                                deAccount.deposit(Double.parseDouble(deamount));
                                JOptionPane.showMessageDialog(null,"The operation was successful");
                                FileManager.saveAccounts(bankSystem.getAccounts());
                            }else {
                                JOptionPane.showMessageDialog(null,"You do not have any accounts or the account name is wrong. Try again.");
                            }
                            break;
                        case "Logout":
                            dispose(); // يقفل الديالوج ويخرج
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Unknown action!");
                    }
                }
            });
        gbc.gridy = i;
        animatedPanel.add(btn, gbc);
    }

        c.add(animatedPanel);
//        this.setVisible(true);
    }
}