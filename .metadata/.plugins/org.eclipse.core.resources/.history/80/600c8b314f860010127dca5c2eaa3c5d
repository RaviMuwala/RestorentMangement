package guai;



import com.dao.AdminDao;
import com.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class AdminLogin extends JFrame {
    private JTextField tfUser;
    private JPasswordField pf;
    private AdminService adminService;

    public AdminLogin() {
        super("Admin Login");
        adminService = new AdminService(new AdminDao());
        initUI();
        setSize(350,180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initUI() {
        JPanel p = new JPanel(new GridLayout(3,2,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        p.add(new JLabel("Username:"));
        tfUser = new JTextField();
        p.add(tfUser);
        p.add(new JLabel("Password:"));
        pf = new JPasswordField();
        p.add(pf);

        JButton btnLogin = new JButton("Login");
        JButton btnUserPanel = new JButton("Open User Panel");

        p.add(btnUserPanel);
        p.add(btnLogin);
        add(p);

        btnLogin.addActionListener(e -> {
            String user = tfUser.getText().trim();
            String pass = new String(pf.getPassword());
            try {
                boolean ok = adminService.login(user, pass);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Login success");
                    AdminPanel ap = new AdminPanel();
                    ap.setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUserPanel.addActionListener(e -> {
            UserPanel up = new UserPanel();
            up.setVisible(true);
            this.dispose();
        });
    }
}
