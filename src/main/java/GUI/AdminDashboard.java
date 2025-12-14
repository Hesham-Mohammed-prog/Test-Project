package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame {

    // ===== Coffee Theme Colors =====
    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream   = new Color(244, 236, 224);

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // ================= Sidebar =================
        JPanel sidebar = new JPanel();
        sidebar.setLayout(null);
        sidebar.setBackground(coffee1);
        sidebar.setBounds(0, 0, 250, 600);

        JLabel title = new JLabel("ADMIN PANEL", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(0, 40, 250, 50);
        sidebar.add(title);

        JButton btnProjects   = createMenuButton("View All Projects", 140);
        JButton btnPM         = createMenuButton("Project Managers", 200);
        JButton btnTL         = createMenuButton("Team Leaders", 260);
        JButton btnEmp        = createMenuButton("Employees", 320);
        JButton btnLogout     = createMenuButton("Logout", 480);
        btnLogout.setBackground(new Color(170, 70, 50));

        sidebar.add(btnProjects);
        sidebar.add(btnPM);
        sidebar.add(btnTL);
        sidebar.add(btnEmp);
        sidebar.add(btnLogout);

        add(sidebar);

        // ================= Right Panel =================
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(cream);
        rightPanel.setBounds(250, 0, 750, 600);
        add(rightPanel);

        // ================= Center Card =================
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(200, 150, 350, 250);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(coffee3, 2));

        JLabel welcome = new JLabel("Welcome Admin", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setForeground(coffee1);
        welcome.setBounds(0, 40, 350, 40);

        JLabel desc = new JLabel(
                "<html><center>Use the menu on the left<br>to manage the system</center></html>",
                SwingConstants.CENTER
        );
        desc.setFont(new Font("Arial", Font.PLAIN, 14));
        desc.setForeground(coffee2);
        desc.setBounds(0, 100, 350, 60);

        card.add(welcome);
        card.add(desc);
        rightPanel.add(card);

        // ================= Button Actions =================
        btnProjects.addActionListener(e -> {
            new ViewProjectsForm().setVisible(true);
            
        });

        btnPM.addActionListener(e -> {
            new ManageProjectManagersForm().setVisible(true);
            
        });

        btnTL.addActionListener(e -> {
            new TeamLeadersDashboard().setVisible(true);
            
        });

        btnEmp.addActionListener(e -> {
            new ManageEmployeesForm().setVisible(true);
            
        });

        

        btnLogout.addActionListener(e -> {
            new LoginUi().setVisible(true);
            dispose();
        });
    }

    // ================= Sidebar Button Style =================
    private JButton createMenuButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(25, y, 200, 45);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(coffee2);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(coffee3);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(coffee2);
            }
        });

        return btn;
    }

    // ================= Main =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}
