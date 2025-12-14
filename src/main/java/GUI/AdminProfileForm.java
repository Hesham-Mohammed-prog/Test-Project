package GUI;

import Models.Admin;
import Models.Admin;
import Models.AdminService;
import Models.AdminService;
import javax.swing.*;
import java.awt.*;

public class AdminProfileForm extends JFrame {

    public AdminProfileForm(AdminService service, String username) {

        setTitle("Admin Profile");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        Admin admin = service.getAdminByUsername(username);

        if (admin == null) {
            JOptionPane.showMessageDialog(this, "Admin not found", "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        JLabel title = new JLabel("Admin Information", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(0, 20, 500, 30);
        add(title);

        addLabel("User ID:", admin.getUserId(), 80);
        addLabel("Username:", admin.getUsername(), 120);
        addLabel("Email:", admin.getEmail(), 160);
        addLabel("Role:", admin.getRole(), 200);
        addLabel("Active:", admin.isActive() ? "Yes" : "No", 240);

        JButton close = new JButton("Close");
        close.setBounds(180, 280, 120, 30);
        close.addActionListener(e -> dispose());
        add(close);
    }

    private void addLabel(String title, Object value, int y) {
        JLabel l1 = new JLabel(title);
        l1.setBounds(80, y, 120, 25);
        add(l1);

        JLabel l2 = new JLabel(String.valueOf(value));
        l2.setBounds(210, y, 200, 25);
        add(l2);
    }
}
