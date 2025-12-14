package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 *
 * @author hp
 */
public class ReportsUI extends JFrame {

    // 🎨 Coffee Color Palette
    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream   = new Color(244, 236, 224);

    private JTable table;
    private JTextArea reportArea;
    private int teamleaderId;
    public ReportsUI(int teamleaderId) {
        this.teamleaderId=teamleaderId;

        setTitle("Project Management System - Reports");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBounds(0, 0, 900, 70);
        header.setBackground(coffee2);

        // Titles
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);

        JLabel lblTitle1 = new JLabel("Project Management System", SwingConstants.CENTER);
        lblTitle1.setForeground(Color.WHITE);
        lblTitle1.setFont(new Font("Serif", Font.BOLD, 22));

        JLabel lblTitle2 = new JLabel("Reports", SwingConstants.CENTER);
        lblTitle2.setForeground(Color.WHITE);
        lblTitle2.setFont(new Font("Serif", Font.ITALIC, 18));

        titlePanel.add(lblTitle1);
        titlePanel.add(lblTitle2);

        // Back Button
        JButton backBtn = new JButton("←");
        backBtn.setPreferredSize(new Dimension(60, 40));
        backBtn.setFont(new Font("Serif", Font.BOLD, 22));
        backBtn.setForeground(Color.WHITE);
        backBtn.setBackground(coffee2);
        backBtn.setBorder(BorderFactory.createEmptyBorder());
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backBtn.addActionListener(e -> {
            dispose();
        });

        header.add(backBtn, BorderLayout.WEST);
        header.add(titlePanel, BorderLayout.CENTER);
        add(header);

        // TL ID
        JLabel lblTL = new JLabel("TL ID →");
        lblTL.setBounds(30, 90, 100, 30);
        lblTL.setFont(new Font("Serif", Font.BOLD, 16));
        lblTL.setForeground(coffee1);
        add(lblTL);

        JTextField txtTL = new JTextField();
        txtTL.setBounds(110, 90, 150, 28);
        txtTL.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(txtTL);

        // =========================
        // Generate Report
        // =========================
        JLabel lblGenerate = new JLabel("Generate Report");
        lblGenerate.setBounds(60, 140, 250, 30);
        lblGenerate.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 18));
        lblGenerate.setForeground(coffee2);
        add(lblGenerate);

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Serif", Font.PLAIN, 14));
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);

        JScrollPane reportScroll = new JScrollPane(reportArea);
        reportScroll.setBounds(40, 180, 320, 120);
        reportScroll.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(reportScroll);

        // View Button
        JButton btnView = new JButton("View");
        btnView.setBounds(140, 320, 120, 35);
        styleButton(btnView);
        add(btnView);

        // =========================
        // Table (Right Side)
        // =========================
        String[] columns = {"Employee ID", "Employee Name"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Serif", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(400, 90, 460, 320);
        add(tableScroll);
    }

    // =========================
    // Button Styling
    // =========================
    private void styleButton(JButton btn) {
        btn.setBackground(coffee2);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Serif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(coffee3);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(coffee2);
            }
        });
    }
}
