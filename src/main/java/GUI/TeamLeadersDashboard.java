package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class TeamLeadersDashboard extends JFrame {

    // Coffee theme colors
    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream   = new Color(244, 236, 224);

    private JTextField txtId, txtName;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbPosition;
    private JTable table;
    private DefaultTableModel tableModel;

    private final String FILE_PATH = "Data/TeamLeader.txt";

    public TeamLeadersDashboard() {

        setTitle("Project Management System - Manage Team Leaders");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(null);
        getContentPane().setBackground(cream);

        // ================= Header =================
        JPanel header = new JPanel();
        header.setBounds(0, 0, 1000, 70);
        header.setBackground(coffee1);
        header.setLayout(null);

        JLabel title = new JLabel("Project Management System", SwingConstants.CENTER);
        title.setBounds(0, 5, 1000, 30);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(cream);

        JLabel subTitle = new JLabel("Manage Team Leaders", SwingConstants.CENTER);
        subTitle.setBounds(0, 35, 1000, 25);
        subTitle.setFont(new Font("Serif", Font.ITALIC, 18));
        subTitle.setForeground(coffee3);

        header.add(title);
        header.add(subTitle);
        add(header);

        // ================= Left Panel =================
        JPanel leftPanel = new JPanel();
        leftPanel.setBounds(20, 90, 360, 450);
        leftPanel.setBackground(cream);
        leftPanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));
        leftPanel.setLayout(null);

        addLabel(leftPanel, "ID", 40);
        txtId = createTextField();
        txtId.setBounds(140, 40, 180, 28);
        leftPanel.add(txtId);

        addLabel(leftPanel, "Name", 90);
        txtName = createTextField();
        txtName.setBounds(140, 90, 180, 28);
        leftPanel.add(txtName);

        addLabel(leftPanel, "Password", 140);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(140, 140, 180, 28);
        txtPassword.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        leftPanel.add(txtPassword);

        addLabel(leftPanel, "Position", 190);
        cmbPosition = new JComboBox<>(new String[]{"Team Leader"});
        cmbPosition.setBounds(140, 190, 180, 28);
        leftPanel.add(cmbPosition);

        JButton btnInsert = createButton("Insert", 30, 260);
        JButton btnUpdate = createButton("Update", 130, 260);
        JButton btnDelete = createButton("Delete", 80, 320);

        leftPanel.add(btnInsert);
        leftPanel.add(btnUpdate);
        leftPanel.add(btnDelete);

        add(leftPanel);

        // ================= Right Panel (Table) =================
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBounds(400, 90, 560, 450);
        rightPanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));
        rightPanel.setBackground(cream);

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Password", "Position"}, 0
        );

        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Serif", Font.PLAIN, 14));
        table.setSelectionBackground(coffee3);
        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader().setBackground(coffee1);
        table.getTableHeader().setForeground(cream);
        table.getTableHeader().setFont(new Font("Serif", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        add(rightPanel);

        // ================= Actions =================
        btnInsert.addActionListener(e -> insertTeamLeader());
        btnUpdate.addActionListener(e -> updateTeamLeader());
        btnDelete.addActionListener(e -> deleteTeamLeader());

        loadTeamLeadersToTable();
    }

    // ================= CRUD =================

    private void insertTeamLeader() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String password = new String(txtPassword.getPassword());
        String position = cmbPosition.getSelectedItem().toString();

        if (id.isEmpty() || name.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH, true))) {
            pw.println(id + "," + name + "," + password + "," + position);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "File error");
            return;
        }

        loadTeamLeadersToTable();
        clearForm();
    }

    private void updateTeamLeader() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        String id = txtId.getText();
        String name = txtName.getText();
        String password = new String(txtPassword.getPassword());
        String position = cmbPosition.getSelectedItem().toString();

        File input = new File(FILE_PATH);
        File temp = new File("Data/temp.txt");

        try (
                BufferedReader br = new BufferedReader(new FileReader(input));
                PrintWriter pw = new PrintWriter(new FileWriter(temp))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(id + ",")) {
                    pw.println(id + "," + name + "," + password + "," + position);
                } else {
                    pw.println(line);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Update error");
        }

        input.delete();
        temp.renameTo(input);

        loadTeamLeadersToTable();
        clearForm();
    }

    private void deleteTeamLeader() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        String id = table.getValueAt(row, 0).toString();

        File input = new File(FILE_PATH);
        File temp = new File("Data/temp.txt");

        try (
                BufferedReader br = new BufferedReader(new FileReader(input));
                PrintWriter pw = new PrintWriter(new FileWriter(temp))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.startsWith(id + ",")) {
                    pw.println(line);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Delete error");
        }

        input.delete();
        temp.renameTo(input);

        loadTeamLeadersToTable();
        clearForm();
    }

    private void loadTeamLeadersToTable() {

        tableModel.setRowCount(0);
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                tableModel.addRow(line.split(","));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Load error");
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtPassword.setText("");
    }

    // ================= Helpers =================
    private void addLabel(JPanel panel, String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(30, y, 100, 25);
        label.setFont(new Font("Serif", Font.BOLD, 16));
        label.setForeground(coffee1);
        panel.add(label);
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Serif", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        return field;
    }

    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 120, 35);
        btn.setBackground(coffee2);
        btn.setForeground(cream);
        btn.setFont(new Font("Serif", Font.BOLD, 16));
        btn.setFocusPainted(false);
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TeamLeadersDashboard().setVisible(true));
    }
}
