package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.mycompany.mavenproject2.UserAuth;
public class LoginUi extends JFrame {

    private Color coffee1 = new Color(101, 67, 33); // Dark coffee
    private Color coffee2 = new Color(141, 94, 49); // Medium coffee
    private Color coffee3 = new Color(181, 136, 99); // Light coffee
    private Color cream = new Color(244, 236, 224); // Light cream

    private Rectangle normalBounds;
    private int mouseX, mouseY;

    public LoginUi() {
        setTitle("Project Management System");
        setSize(520, 620);
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Simple coffee gradient
                GradientPaint gp = new GradientPaint(0, 0, coffee2, 0, getHeight(), coffee3);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(null);

        // ========== TITLE BAR ==========
        JPanel titleBar = new JPanel(null);
        titleBar.setBounds(0, 0, 500, 40);
        titleBar.setOpaque(false);

        JLabel titleLabel = new JLabel("PROJECT MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(15, 12, 350, 20);
        titleBar.add(titleLabel);

        // Close button
        JLabel closeBtn = new JLabel("X", SwingConstants.CENTER);
        closeBtn.setFont(new Font("Arial", Font.BOLD, 18));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBounds(460, 10, 25, 20);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }
            public void mouseEntered(MouseEvent e) {
                closeBtn.setForeground(cream);
            }
            public void mouseExited(MouseEvent e) {
                closeBtn.setForeground(Color.WHITE);
            }
        });
        
       titleBar.add(closeBtn);
       

        // Draggable title bar
        titleBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { mouseX = e.getX(); mouseY = e.getY(); }
        });
        titleBar.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                setLocation(e.getXOnScreen() - mouseX, e.getYOnScreen() - mouseY);
            }
        });

        backgroundPanel.add(titleBar);

        // ========== MAIN CARD ==========
        JPanel card = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.setColor(coffee3);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
        };
        card.setPreferredSize(new Dimension(400, 500));
        card.setOpaque(false);
        


        // ========== HEADER ==========
        JLabel welcomeLabel = new JLabel("Welcome Back", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        welcomeLabel.setForeground(coffee1);
        welcomeLabel.setBounds(0, 30, 400, 35);
        card.add(welcomeLabel);

        JLabel subtitleLabel = new JLabel("Sign in to your account", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(coffee2);
        subtitleLabel.setBounds(0, 70, 400, 20);
        card.add(subtitleLabel);

        // Divider
        JSeparator sep = new JSeparator();
        sep.setBounds(50, 110, 300, 1);
        sep.setForeground(coffee3);
        card.add(sep);

        // ========== ROLE SELECTION ==========
        JLabel roleLabel = new JLabel("Select Role:");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        roleLabel.setForeground(coffee1);
        roleLabel.setBounds(50, 135, 150, 25);
        card.add(roleLabel);

        JRadioButton adminRb = createSimpleRadio("Admin", 50, 165);
        JRadioButton pmRb = createSimpleRadio("Project Manager", 50, 195);
        JRadioButton tlRb = createSimpleRadio("Team Leader", 50, 225);
        JRadioButton empRb = createSimpleRadio("Employee", 50, 255);

        ButtonGroup roleGroup = new ButtonGroup();
        roleGroup.add(adminRb); 
        roleGroup.add(pmRb);
        roleGroup.add(tlRb); 
        roleGroup.add(empRb);
        
        card.add(adminRb); 
        card.add(pmRb); 
        card.add(tlRb); 
        card.add(empRb);

        // ========== INPUT FIELDS ==========
        JLabel userLabel = new JLabel("User ID:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(coffee1);
        userLabel.setBounds(50, 295, 100, 25);
        card.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(50, 320, 300, 35);
        userField.setFont(new Font("Arial", Font.PLAIN, 14));
        userField.setForeground(coffee1);
        userField.setBackground(cream);
        userField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(coffee3, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setForeground(coffee1);
        passLabel.setBounds(50, 365, 100, 25);
        card.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(50, 390, 300, 35);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        passField.setForeground(coffee1);
        passField.setBackground(cream);
        passField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(coffee3, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(passField);

        // ========== BUTTONS ==========
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(50, 445, 140, 38);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBackground(coffee1);
        loginBtn.setBorderPainted(false);
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> handleLogin(userField, passField, roleGroup, adminRb, pmRb, tlRb, empRb));
        
        loginBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginBtn.setBackground(coffee2);
            }
            public void mouseExited(MouseEvent e) {
                loginBtn.setBackground(coffee1);
            }
        });
        card.add(loginBtn);

        JButton clearBtn = new JButton("CLEAR");
        clearBtn.setBounds(210, 445, 140, 38);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.setForeground(coffee2);
        clearBtn.setBackground(Color.WHITE);
        clearBtn.setBorder(BorderFactory.createLineBorder(coffee2, 2));
        clearBtn.setFocusPainted(false);
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.addActionListener(e -> {
            userField.setText("");
            passField.setText("");
            roleGroup.clearSelection();
        });
        
        clearBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                clearBtn.setBackground(cream);
            }
            public void mouseExited(MouseEvent e) {
                clearBtn.setBackground(Color.WHITE);
            }
        });
        card.add(clearBtn);

        backgroundPanel.add(card);
        
        // Add a listener to recenter card when window is resized
        backgroundPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int x = (backgroundPanel.getWidth() - 400) / 2;
                int y = (backgroundPanel.getHeight() - 500) / 2;
                if (y < 50) y = 50;
                card.setBounds(x, y, 400, 500);
            }
        });
        
        // Initial positioning
        card.setBounds(50, 70, 400, 500);
        add(backgroundPanel);
        setVisible(true);
    }



    private JRadioButton createSimpleRadio(String text, int x, int y) {
        JRadioButton rb = new JRadioButton(text);
        rb.setBounds(x, y, 300, 25);
        rb.setFont(new Font("Arial", Font.PLAIN, 14));
        rb.setForeground(coffee1);
        rb.setBackground(Color.WHITE);
        rb.setFocusPainted(false);
        rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return rb;
    }

    private void handleLogin(JTextField userField, JPasswordField passField, ButtonGroup roleGroup,
       JRadioButton admin, JRadioButton pm, JRadioButton tl, JRadioButton emp) {
        String userId = userField.getText();
        String pass = String.valueOf(passField.getPassword());
        
        if (userId.isEmpty() || pass.isEmpty() || roleGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, 
                "Please fill all fields!", 
                "Incomplete Form", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String role = "";
        if (admin.isSelected()) role = "Admin";
        else if (pm.isSelected()) role = "Project Manager";
        else if (tl.isSelected()) role = "Team Leader";
        else if (emp.isSelected()) role = "Employee";
        UserAuth auth = new UserAuth();
        String vaildaterole=auth.validateUser(userId, pass);
        if(vaildaterole==null){
            JOptionPane.showMessageDialog(null,
            "Invalid user ID or password!",
            "Login Failed",
            JOptionPane.ERROR_MESSAGE );
            return;
        }
        if(!vaildaterole.equals(role)){
            JOptionPane.showMessageDialog(null,
            "Selected role does not match user role!",
            "Role Mismatch",
            JOptionPane.WARNING_MESSAGE);
        return;
        }
        if(role.equals("Team Leader")){
            TeamLeaderUI tlui=new TeamLeaderUI(Integer.parseInt(userId));
            tlui.setVisible(true);
        } else if(role.equals("Project Manager")) {
            ProjectManagerUI pmUI = new ProjectManagerUI();
            pmUI.setVisible(true);
        } else if(role.equals("Employee")) {
            EmployeeDashboardUI empUI = new EmployeeDashboardUI(Integer.parseInt(userId));
            empUI.setVisible(true);
        }
        else if (role.equalsIgnoreCase("Admin")) {
        AdminDashboard adminUI = new AdminDashboard();
        adminUI.setVisible(true);
        this.dispose();   
        }  

        
     this.dispose();  
    }

  
}