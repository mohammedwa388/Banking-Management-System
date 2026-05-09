import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


//JOptionPane.ERROR_MESSAGE	رسالة خطأ	❌ أيقونة خطأ حمراء
//JOptionPane.INFORMATION_MESSAGE	رسالة معلومات	ℹ️ أيقونة معلومات
//JOptionPane.WARNING_MESSAGE	رسالة تحذير	⚠️ أيقونة تحذير
//JOptionPane.QUESTION_MESSAGE	رسالة سؤال (نعم/لا مثلًا)	❓ أيقونة سؤال
//JOptionPane.PLAIN_MESSAGE	رسالة "عادية" بدون أيقونة	❕ مفيش أيقونة بتظهر


public class MyFrame extends JFrame {
    public MyFrame(BankSystem bankSystem) {
        Font font = new Font("Jokerman", Font.PLAIN, 35);
        Font font1 = new Font("Arial", Font.BOLD, 24);
        Font font2 = new Font("Times New Roman", Font.ITALIC, 20);
        Font font3 = new Font("Verdana", Font.PLAIN, 18);
        Font font4 = new Font("Courier New", Font.BOLD | Font.ITALIC, 22);
        Font font5 = new Font("Comic Sans MS", Font.PLAIN, 30);
        Font font6 = new Font("Jokerman", Font.PLAIN, 35);  // زي اللي إنت كاتبها
        Font font7 = new Font("Segoe Script", Font.BOLD, 28);
        Font font8 = new Font("Tahoma", Font.PLAIN, 16);
        Font font9 = new Font("Impact", Font.BOLD, 26);
        Font font10 = new Font("Lucida Handwriting", Font.ITALIC, 32);


        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
//        this.setSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize()));
        this.setSize(600, 600);
        this.setResizable(false);
//        this.setSize(600, 500); // حجم مناسب
        this.setLocationRelativeTo(null); // يخليه في وسط الشاشة

        Container c = this.getContentPane();
        c.setLayout(new BorderLayout());

        JLabel lusername = new JLabel("User Name");
        lusername.setFont(font5);
        lusername.setForeground(Color.BLACK);
        lusername.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField tusername = new JTextField();
        tusername.setMaximumSize(new Dimension(300, 40));
        tusername.setBorder(BorderFactory.createLineBorder(Color.black, 5));
//        tusername.setFont(font2);
        tusername.setFont(new Font(Font.DIALOG, Font.BOLD, 20));
        tusername.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lpassword = new JLabel("Password");
        lpassword.setFont(font5);
        lpassword.setForeground(Color.BLACK);
        lpassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPasswordField tpassword = new JPasswordField();
        tpassword.setMaximumSize(new Dimension(300, 40));
        tpassword.setBorder(BorderFactory.createLineBorder(Color.black, 5));
//        tpassword.setFont(font2);
        tpassword.setFont(new Font(Font.DIALOG, Font.BOLD, 20));
        tpassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(70, 130, 180)); // Steel Blue
        loginButton.setFocusPainted(false);
        // يشيل الفوكس البشع ده
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        // Padding داخلي
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        Color defaultColor = loginButton.getBackground();
        Color hoverColor = new Color(100, 149, 237); // LightSteelBlue

        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(defaultColor);
            }
        });

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tusername.getText();
                String newpassword = "";
                for (char p : tpassword.getPassword()) {
                    newpassword += p + "";
                }

                User userLogin = bankSystem.login(username, newpassword);
                if (username.isEmpty() || newpassword.isEmpty()){
                    JOptionPane.showMessageDialog(null,"username or password Empty" , "Enter data",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (userLogin != null) {
                    if (userLogin instanceof Admin) {
                        Admin admin = (Admin) userLogin;
                        admin.showAdminMenu(bankSystem);

                    } else if (userLogin instanceof Employee) {
                        Employee employee = (Employee) userLogin;
                        employee.showEmployeeMenu(bankSystem);

                    } else if (userLogin instanceof Customer) {
                        Customer customer = (Customer) userLogin;
                        customer.showCustomerMenu(bankSystem);
                    }
                }else {
                    JOptionPane.showMessageDialog(null, "⚠️ Login failed. Please try again.");
                }
            }
        });


        JPanel userloginpanal = new JPanel();
        userloginpanal.setLayout(new BoxLayout(userloginpanal, BoxLayout.Y_AXIS));
//        userloginpanal.setLayout(new BoxLayout(userloginpanal,BoxLayout.Y_AXIS));
        userloginpanal.add(Box.createVerticalStrut(20));
        userloginpanal.add(lusername);
        userloginpanal.add(Box.createVerticalStrut(10));
        userloginpanal.add(tusername);
        userloginpanal.add(Box.createVerticalStrut(10));
        userloginpanal.add(lpassword);
        userloginpanal.add(Box.createVerticalStrut(10));
        userloginpanal.add(tpassword);
        userloginpanal.add(Box.createVerticalStrut(20));
        userloginpanal.add(loginButton);

        c.add(userloginpanal);

        this.setVisible(true);
    }
}