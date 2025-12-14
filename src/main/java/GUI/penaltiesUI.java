package GUI;

import Models.penalties;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class penaltiesUI extends JFrame {

    private final Color coffee1 = new Color(101, 67, 33);
    private final Color coffee2 = new Color(141, 94, 49);
    private final Color coffee3 = new Color(181, 136, 99);
    private final Color cream = new Color(244, 236, 224);

    private JTextField txtEmployeeId;
    private JTextField txtTaskId;
    private JTextField txtReason;
    private JTextField txtAmount;

    private JTable table;
    private DefaultTableModel model;

    private penalties penaltyModel = new penalties();
    private int leaderId;

    public penaltiesUI(int leaderId) {
        this.leaderId = leaderId;
        setTitle("Penalty Management");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        JLabel title = new JLabel("Assign Penalty to Employee");
        title.setBounds(260, 10, 400, 30);
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setForeground(coffee1);
        add(title);

        addLabel("Employee ID", 60);
        addLabel("Task ID", 100);
        addLabel("Reason", 140);
        addLabel("Penalty Amount", 180);

        txtEmployeeId = addTextField(200, 60);

        txtTaskId = addTextField(200, 100);
        txtReason = addTextField(200, 140);
        txtAmount = addTextField(200, 180);

        JButton btnAssign = new JButton("Assign Penalty");
        btnAssign.setBounds(200, 230, 200, 38);
        btnAssign.setBackground(coffee2);
        btnAssign.setForeground(Color.WHITE);
        btnAssign.setFont(new Font("Serif", Font.BOLD, 16));
        btnAssign.setFocusPainted(false);
        btnAssign.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(btnAssign);
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(30, 15, 90, 30);
        btnBack.setBackground(coffee2);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Serif", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        btnBack.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(btnBack);
        JButton btnDelete = new JButton("Delete Penalty");
        btnDelete.setBounds(420, 230, 200, 38);
        btnDelete.setBackground(new Color(150, 50, 50));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Serif", Font.BOLD, 16));
        btnDelete.setFocusPainted(false);
        btnDelete.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(btnDelete);

        model = new DefaultTableModel(
                new String[]{"Penalty ID", "Employee ID", "Task ID", "Reason", "Amount"}, 0
        );
         loadPenaltiesFromFile();
        table = new JTable(model);
        table.setFont(new Font("Serif", Font.PLAIN, 14));
        table.setRowHeight(26);
        table.setGridColor(coffee1);
        table.setSelectionBackground(coffee2);
        table.setSelectionForeground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setBackground(coffee3);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Serif", Font.BOLD, 15));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30, 300, 780, 190);
        add(sp);

        btnAssign.addActionListener(e -> assignPenalty());
        btnBack.addActionListener(e -> {
            this.dispose();
            
        });
        btnDelete.addActionListener(e -> deleteSelectedPenalty());

    }

    private void assignPenalty() {

        if (txtEmployeeId.getText().isEmpty()
                || txtTaskId.getText().isEmpty()
                || txtReason.getText().isEmpty()
                || txtAmount.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields",
                    "Missing Data",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String employeeId = txtEmployeeId.getText().trim();
            String taskId = txtTaskId.getText().trim();

            String reason = txtReason.getText();
            double amount = Double.parseDouble(txtAmount.getText());

            if (!penaltyModel.validateTaskEmployeeMatch(taskId, employeeId)) {
                JOptionPane.showMessageDialog(this,
                        "This employee is NOT assigned to this task",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int penaltyId = model.getRowCount() + 1;

            boolean saved;
            saved = penaltyModel.savePenaltyToFile(
                    penaltyId, employeeId, taskId, reason, amount);

            if (!saved) {
                JOptionPane.showMessageDialog(this,
                        "Failed to save penalty",
                        "File Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.addRow(new Object[]{
                penaltyId,
                employeeId,
                taskId,
                reason,
                amount
            });

            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Penalty assigned successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    " Amount must be numbers",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedPenalty() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a penalty to delete",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this penalty?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String penaltyId = model.getValueAt(selectedRow, 0).toString();

        boolean deleted = penaltyModel.deletePenaltyFromFile(penaltyId);

        if (!deleted) {
            JOptionPane.showMessageDialog(this,
                    "Failed to delete penalty from file",
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        model.removeRow(selectedRow);

        JOptionPane.showMessageDialog(this,
                "Penalty deleted successfully",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }
    private void loadPenaltiesFromFile() {

    model.setRowCount(0); // clear table first

    File file = new File(System.getProperty("user.dir") + "/Data/penalties.txt");

    if (!file.exists()) return;

    try (Scanner sc = new Scanner(file)) {

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] data = line.split(",");
            if (data.length < 5) continue;

            model.addRow(new Object[]{
                    data[0].trim(), // penalty id
                    data[1].trim(), // employee id
                    data[2].trim(), // task id
                    data[3].trim(), // reason
                    data[4].trim()  // amount
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error loading penalties file",
                "File Error",
                JOptionPane.ERROR_MESSAGE);
    }
}


    private void clearFields() {
        txtEmployeeId.setText("");
        txtTaskId.setText("");
        txtReason.setText("");
        txtAmount.setText("");
    }

    private void addLabel(String text, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(40, y, 150, 25);
        lbl.setFont(new Font("Serif", Font.BOLD, 16));
        lbl.setForeground(coffee1);
        add(lbl);
    }

    private JTextField addTextField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 230, 28);
        txt.setFont(new Font("Serif", Font.PLAIN, 15));
        txt.setBackground(Color.WHITE);
        txt.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        add(txt);
        return txt;
    }
}
