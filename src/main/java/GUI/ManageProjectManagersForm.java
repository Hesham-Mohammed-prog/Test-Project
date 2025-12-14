package GUI;

import Models.Admin;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ManageProjectManagersForm extends JFrame {

    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream   = new Color(244, 236, 224);

    private JTextField txtId, txtName;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbPosition;
    private JTable table;
    private DefaultTableModel tableModel;

    private final String FILE_PATH = "Data/admin.txt";

    public ManageProjectManagersForm() {
        setTitle("Manage Project Managers");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // ===== Header =====
        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 1000, 70);
        header.setBackground(coffee1);

        JLabel title = new JLabel("Manage Project Managers", SwingConstants.CENTER);
        title.setBounds(0, 20, 1000, 30);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(cream);

        header.add(title);
        add(header);

        // ===== Left Panel =====
        JPanel leftPanel = new JPanel(null);
        leftPanel.setBounds(20, 90, 360, 450);
        leftPanel.setBackground(cream);
        leftPanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));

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
        leftPanel.add(txtPassword);

        addLabel(leftPanel, "Position", 190);
        cmbPosition = new JComboBox<>(new String[]{"Project Manager"});
        cmbPosition.setBounds(140, 190, 180, 28);
        leftPanel.add(cmbPosition);

        JButton btnInsert = createButton("Insert", 30, 260);
        JButton btnUpdate = createButton("Update", 130, 260);
        JButton btnDelete = createButton("Delete", 80, 320);

        btnInsert.addActionListener(e -> insertAdmin());
        btnUpdate.addActionListener(e -> updateAdmin());
        btnDelete.addActionListener(e -> deleteAdmin());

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
scrollPane.setBorder(null);

rightPanel.add(scrollPane, BorderLayout.CENTER);
add(rightPanel);

    }

    // ================= INSERT =================
    private void insertAdmin() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String pass = txtPassword.getText();
            String role = cmbPosition.getSelectedItem().toString();

            if (name.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
                return;
            }

            if (adminExists(id)) {
                JOptionPane.showMessageDialog(this, "ID already exists");
                return;
            }

            Admin admin = new Admin(id, name, pass, name+"@mail.com", role, true);

            try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH, true))) {
                pw.println(admin.toString());
            }

            loadAdminsToTable();
            clearForm();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid data");
        }
    }

    // ================= UPDATE =================
    private void updateAdmin() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select admin first");
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        File temp = new File("Data/temp.txt");

        try (
            BufferedReader br = new BufferedReader(new FileReader(FILE_PATH));
            PrintWriter pw = new PrintWriter(new FileWriter(temp))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                Admin a = Admin.fromFileString(line);
                if (a.getUserId() == id) {
                    a.setUsername(txtName.getText());
                    a.setPassword(txtPassword.getText());
                }
                pw.println(a.toString());
            }
        } catch (Exception e) {}

        new File(FILE_PATH).delete();
        temp.renameTo(new File(FILE_PATH));

        loadAdminsToTable();
        clearForm();
    }

    // ================= DELETE =================
    private void deleteAdmin() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        int id = Integer.parseInt(table.getValueAt(row,0).toString());
        File temp = new File("Data/temp.txt");

        try (
            BufferedReader br = new BufferedReader(new FileReader(FILE_PATH));
            PrintWriter pw = new PrintWriter(new FileWriter(temp))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                Admin a = Admin.fromFileString(line);
                if (a.getUserId() != id)
                    pw.println(a.toString());
            }
        } catch (Exception e) {}

        new File(FILE_PATH).delete();
        temp.renameTo(new File(FILE_PATH));

        loadAdminsToTable();
        clearForm();
    }

    // ================= LOAD =================
    private void loadAdminsToTable() {
        tableModel.setRowCount(0);
        File f = new File(FILE_PATH);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                Admin a = Admin.fromFileString(line);
                tableModel.addRow(new Object[]{
                    a.getUserId(), a.getUsername(), a.getPassword(), a.getRole()
                });
            }
        } catch (Exception e) {}
    }

    private boolean adminExists(int id) throws Exception {
        File f = new File(FILE_PATH);
        if (!f.exists()) return false;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (Admin.fromFileString(line).getUserId() == id)
                    return true;
            }
        }
        return false;
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtPassword.setText("");
    }

    private void addLabel(JPanel p,String t,int y){
        JLabel l=new JLabel(t);
        l.setBounds(30,y,100,25);
        l.setFont(new Font("Serif",Font.BOLD,16));
        l.setForeground(coffee1);
        p.add(l);
    }

    private JTextField createTextField() {
        JTextField f = new JTextField();
        f.setBorder(BorderFactory.createLineBorder(coffee1,2));
        return f;
    }

    private JButton createButton(String t,int x,int y){
        JButton b=new JButton(t);
        b.setBounds(x,y,120,35);
        b.setBackground(coffee2);
        b.setForeground(cream);
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageProjectManagersForm().setVisible(true));
    }
}
