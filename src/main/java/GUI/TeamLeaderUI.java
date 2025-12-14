package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TeamLeaderUI extends JFrame {
    private int userId;
    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream = new Color(244, 236, 224);

    public TeamLeaderUI(int userId) {
        this.userId=userId;
        System.out.println("id:"+userId);
        setTitle("Team Leader Home");
        setSize(520, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // ------------------ Sidebar ------------------
        JPanel sidebar = new JPanel();
        sidebar.setLayout(null);
        sidebar.setBackground(coffee1);
        sidebar.setBounds(0, 0, 200, 600);

        JLabel title = new JLabel("TEAM LEADER", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(0, 40, 200, 50);
        sidebar.add(title);

        //JButton btnManage   = createMenuButton("Manage Employees", 130);
        JButton btnVacation = createMenuButton("Vacation", 330);
        JButton btnReports = createMenuButton("Reports", 380);
        JButton btnPenalties = createMenuButton("Penalties", 280);
        JButton btnAssign = createMenuButton("Assign Tasks", 180);
        JButton btnComplete = createMenuButton("Completed Tasks", 230);
        JButton btnLogout = createMenuButton("Logout", 500);
        btnLogout.setBackground(new Color(170, 70, 50));

        //sidebar.add(btnManage);
        sidebar.add(btnAssign);
        sidebar.add(btnComplete);
        sidebar.add(btnLogout);
        sidebar.add(btnPenalties);
        sidebar.add(btnReports);
        sidebar.add(btnVacation);

        add(sidebar);

        // ------------------ Right Panel ------------------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(cream);
        rightPanel.setBounds(200, 0, 320, 600);
        add(rightPanel);
        btnLogout.addActionListener(e -> {
            dispose();                
            new LoginUi().setVisible(true);  
        });
        btnComplete.addActionListener(e -> {
                           
            new CompletedTaskUi(this.userId).setVisible(true);
        });
        btnPenalties.addActionListener(e -> {
                           
            new penaltiesUI(this.userId).setVisible(true);
        });
       btnAssign.addActionListener(e -> {
                          
            new AssignTasksUI(this.userId).setVisible(true);
        });
         btnVacation.addActionListener(e -> {
                         
            new ManageVacationsUI(this.userId).setVisible(true);
        });
          btnReports.addActionListener(e -> {
                         
            new ReportsUI(this.userId).setVisible(true);
        });
       
        // ---- Center Card ----
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(40, 120, 240, 300);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(coffee3, 2));

        JLabel welcome = new JLabel("Welcome Team Leader!", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        welcome.setForeground(coffee1);
        welcome.setBounds(0, 40, 240, 50);
        card.add(welcome);

        JLabel description = new JLabel("Use the menu on the left", SwingConstants.CENTER);
        description.setFont(new Font("Arial", Font.PLAIN, 12));
        description.setForeground(coffee2);
        description.setBounds(0, 100, 240, 30);
        card.add(description);

        rightPanel.add(card);
    }

    // ------------------ Sidebar Button Styling ------------------
    private JButton createMenuButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(20, y, 160, 40);  // adjusted width to fit smaller sidebar
        btn.setFont(new Font("Arial", Font.BOLD, 14));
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
}
