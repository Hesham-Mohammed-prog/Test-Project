package GUI;

import Models.ManageVacations;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageVacationsUI extends JFrame {

    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream = new Color(244, 236, 224);

    private JTable table;
    private DefaultTableModel model;
    private int teamleaderId;

    public ManageVacationsUI( int teamleaderId) {
        this.teamleaderId=teamleaderId;

        setTitle("Project Management System - Manage Vacations");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // Header Panel
        JPanel header = new JPanel(new BorderLayout());
        header.setBounds(0, 0, 900, 70);
        header.setBackground(coffee2);

        // Titles panel (center)
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);

        JLabel lblTitle1 = new JLabel("Project Management System", SwingConstants.CENTER);
        lblTitle1.setForeground(Color.WHITE);
        lblTitle1.setFont(new Font("Serif", Font.BOLD, 22));

        JLabel lblTitle2 = new JLabel("Manage Vacations", SwingConstants.CENTER);
        lblTitle2.setForeground(Color.WHITE);
        lblTitle2.setFont(new Font("Serif", Font.ITALIC, 18));

        titlePanel.add(lblTitle1);
        titlePanel.add(lblTitle2);

        // Back Button (left)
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

        // Add to header
        header.add(backBtn, BorderLayout.WEST);
        header.add(titlePanel, BorderLayout.CENTER);
        add(header);

        // Table
        String[] columns = {
            "Employee ID",
            "Employee Name",
            "Reason",
            "From",
            "To"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Serif", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 90, 830, 260);
        add(scrollPane);

        loadTasksFromFile();

        // Buttons
        JButton btnAccept = new JButton("Accept");
        btnAccept.setBounds(570, 370, 120, 35);
        styleButton(btnAccept);
        add(btnAccept);

        JButton btnRefuse = new JButton("Refuse");
        btnRefuse.setBounds(700, 370, 120, 35);
        styleButton(btnRefuse);
        add(btnRefuse);

        btnAccept.addActionListener(e -> handleDecision("accepted"));
        btnRefuse.addActionListener(e -> handleDecision("refused"));
    }

    private void loadTasksFromFile() {
        ManageVacations vacations = new ManageVacations();
        java.util.List<String[]> vacs = vacations.loadAllVacations();

        // Clear existing rows
        model.setRowCount(0);

        // Add all tasks to the table
        for (String[] vac : vacs) {
            model.addRow(vac);
        }
    }

    // Button Styling Method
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

    private void handleDecision(String decision) {

        int selectedRow = table.getSelectedRow();

        // 1️⃣ No row selected
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vacation request first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String employeeID = model.getValueAt(selectedRow, 0).toString();
        String fromDate = model.getValueAt(selectedRow, 3).toString();
        String toDate = model.getValueAt(selectedRow, 4).toString();

        ManageVacations vac = new ManageVacations();
        vac.updateVacationStatus(employeeID, fromDate, toDate, decision);

        model.removeRow(selectedRow);

        JOptionPane.showMessageDialog(
                this,
                "Vacation request has been " + decision + ".",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

}
