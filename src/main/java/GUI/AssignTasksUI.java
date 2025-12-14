package GUI;

import Models.AssignTask;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.UUID;

public class AssignTasksUI extends JFrame {

    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream = new Color(244, 236, 224);

    private JTextField txtTaskID;
    private JTextField txtTaskName;
    private JTextField txtEmployeeID;
    private JTextField txtProjectID;
    private JTable table;
    private DefaultTableModel tableModel;
    private int leaderId;

    public AssignTasksUI(int leaderId) {
        this.leaderId = leaderId;

        setTitle("Assign Tasks - " + leaderId);
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // Header Panel
        JPanel header = new JPanel();
        header.setBackground(coffee1);
        header.setBounds(0, 0, 950, 60);
        header.setLayout(null);

        JLabel title = new JLabel("Project Management System  -  Assign Tasks");
        title.setForeground(cream);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setBounds(200, 15, 600, 30);
        header.add(title);

        // Back Button Icon
        JButton backBtn = new JButton("⬅");
        backBtn.setBounds(10, 10, 50, 40);
        backBtn.setFont(new Font("Serif", Font.BOLD, 40));
        backBtn.setFocusable(false);
        styleButton(backBtn);
        backBtn.addActionListener(e -> {
          dispose();
        });
        header.add(backBtn);

        add(header);

        // Left Input Panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(cream);
        leftPanel.setBounds(20, 80, 350, 420);
        leftPanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));
        leftPanel.setLayout(null);

        // Task ID (Auto-generated)
        addLabel(leftPanel, "Task_ID", 40);
        txtTaskID = new JTextField();
        txtTaskID.setBounds(140, 40, 180, 28);
        txtTaskID.setBackground(new Color(220, 220, 220));
        txtTaskID.setFont(new Font("Serif", Font.PLAIN, 16));
        txtTaskID.setBorder(BorderFactory.createLineBorder(coffee1, 2));
        txtTaskID.setEditable(false);
        txtTaskID.setText("Auto-Generated");
        leftPanel.add(txtTaskID);

        // Employee ID (TextField instead of ComboBox)
        addLabel(leftPanel, "Employee_ID", 100);
        txtEmployeeID = createTextField();
        txtEmployeeID.setBounds(140, 100, 180, 28);
        leftPanel.add(txtEmployeeID);
        
        // Task Name
        txtTaskName = addField(leftPanel, "Task_Name", 160);

        // Project ID (TextField instead of ComboBox)
        addLabel(leftPanel, "Project_ID", 220);
        txtProjectID = createTextField();
        txtProjectID.setBounds(140, 220, 180, 28);
        leftPanel.add(txtProjectID);

        // Buttons
        JButton btnInsert = new JButton("Insert");
        btnInsert.setBounds(20, 300, 90, 35);
        styleButton(btnInsert);
        btnInsert.addActionListener(e -> handleAssignTask());

        
        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(230, 300, 90, 35);
        styleButton(btnDelete);
        btnDelete.addActionListener(e -> handleDeleteTask());
       
        leftPanel.add(btnInsert);
        leftPanel.add(btnDelete);

        add(leftPanel);

        // Right Table Panel
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBounds(390, 80, 540, 420);
        rightPanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));

        String[] cols = {"Task ID", "Employee ID" , "Task Name", "Project ID"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Prevent editing the table
            }
        };

        table = new JTable(tableModel);
        table.setBackground(cream);
        table.setFont(new Font("Serif", Font.PLAIN, 14));
        table.setRowHeight(25);

        // Table Header Styling
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setOpaque(true);
        tableHeader.setBackground(coffee1);
        tableHeader.setForeground(cream);
        tableHeader.setFont(new Font("Serif", Font.BOLD, 16));
        tableHeader.setBorder(BorderFactory.createLineBorder(coffee1, 2));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(cream);
        table.setFillsViewportHeight(true);
        table.setOpaque(true);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        add(rightPanel);
        
        setupTableRowSelection();
        loadTasksFromFile(); 

    }
    private void loadTasksFromFile() {
    AssignTask auth = new AssignTask();
    java.util.List<String[]> tasks = auth.loadAllTasks();
    
    // Clear existing rows
    tableModel.setRowCount(0);
    
    // Add all tasks to the table
    for (String[] task : tasks) {
        tableModel.addRow(task);
    }
}
    
    private void setupTableRowSelection() {
    table.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String taskId = tableModel.getValueAt(selectedRow, 0).toString();
                String taskName = tableModel.getValueAt(selectedRow, 2).toString();
                String employeeId = tableModel.getValueAt(selectedRow, 1).toString();
                String projectId = tableModel.getValueAt(selectedRow, 3).toString();
                
                txtTaskID.setText(taskId);
                txtTaskName.setText(taskName);
                txtEmployeeID.setText(employeeId);
                txtProjectID.setText(projectId);
            }
        }
    });
}

    // Helper: Create TextField with Focus Effect
    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setBackground(cream);
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createLineBorder(coffee1, 2));

        // Focus Effect
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                field.setBackground(new Color(255, 255, 255, 200));
                field.setBorder(BorderFactory.createLineBorder(coffee2, 3));
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                field.setBackground(cream);
                field.setBorder(BorderFactory.createLineBorder(coffee1, 2));
            }
        });

        return field;
    }

    // Helper: Add Label only
    private void addLabel(JPanel panel, String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(20, y, 120, 30);
        label.setFont(new Font("Serif", Font.BOLD, 16));
        label.setForeground(coffee1);
        panel.add(label);
    }

    // Helper: Add Label + TextField
    private JTextField addField(JPanel panel, String text, int y) {
        addLabel(panel, text, y);

        JTextField field = new JTextField();
        field.setBounds(140, y, 180, 28);
        field.setBackground(cream);
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createLineBorder(coffee1, 2));

        // Focus Effect
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                field.setBackground(new Color(255, 255, 255, 200));
                field.setBorder(BorderFactory.createLineBorder(coffee2, 3));
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                field.setBackground(cream);
                field.setBorder(BorderFactory.createLineBorder(coffee1, 2));
            }
        });

        panel.add(field);
        return field;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(coffee1);
        btn.setForeground(cream);
        btn.setFont(new Font("Serif", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(cream, 2));
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(coffee2);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(coffee1);
            }
        });
    }

    private void handleAssignTask() {
        
        String employeeID = txtEmployeeID.getText();
        String projectID = txtProjectID.getText();
        String taskName = txtTaskName.getText();

        if (isFormEmpty(employeeID, projectID, taskName)) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!",
                    "Incomplete Form",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        AssignTask auth = new AssignTask();

        if (!validateEmployeeID(auth, employeeID)) {
            JOptionPane.showMessageDialog(null,
                    "Invalid Employee ID",
                    "Insertion Failed",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateProjectID(auth, projectID)) {
            JOptionPane.showMessageDialog(null,
                    "Invalid Project ID",
                    "Insertion Failed",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Generate task ID
        String taskId = "T" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        // Write to file
        if (auth.writeTaskToFile(taskId,employeeID, taskName , projectID)) {
            // Add to table if file write is successful
            Object[] row = {taskId,employeeID, taskName, projectID};
            tableModel.addRow(row);

            JOptionPane.showMessageDialog(this,
                    "Task assigned successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            // Clear form fields (optional)
            txtEmployeeID.setText("");
            txtProjectID.setText("");
            txtTaskName.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to save task to file!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isFormEmpty(String employeeID, String projectID, String taskName) {
        return employeeID.isEmpty() || projectID.isEmpty() || taskName.isEmpty();
    }

    private boolean validateEmployeeID(AssignTask auth, String employeeID) {
        return auth.validateEmployeeId(employeeID);
    }

    private boolean validateProjectID(AssignTask auth, String projectID) {
        return auth.validateProjectId(projectID);
    }
    
    private void handleDeleteTask() {

    int selectedRow = table.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a row to delete.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    String taskId = tableModel.getValueAt(selectedRow, 0).toString();

    AssignTask auth = new AssignTask();

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete Task ID: " + taskId + "?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    if (auth.deleteTaskFromFile(taskId)) {

        tableModel.removeRow(selectedRow);

        JOptionPane.showMessageDialog(this,
                "Task deleted successfully!",
                "Deleted",
                JOptionPane.INFORMATION_MESSAGE);

        // Clear fields
        txtTaskID.setText("");
        txtTaskName.setText("");
        txtEmployeeID.setText("");
        txtProjectID.setText("");

    } else {
        JOptionPane.showMessageDialog(this,
                "Failed to delete task. Task may not exist.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}


}
