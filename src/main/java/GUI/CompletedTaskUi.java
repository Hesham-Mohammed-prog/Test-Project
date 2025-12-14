package GUI;

import Models.CompletedTask;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class CompletedTaskUi extends JFrame {

    private final Color coffee1 = new Color(101, 67, 33); // Dark coffee
    private final Color coffee2 = new Color(141, 94, 49); // Medium coffee
    private final Color coffee3 = new Color(181, 136, 99); // Light coffee
    private final Color cream = new Color(244, 236, 224); // Light cream

    private JTable table;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    private  int  userId;
    public CompletedTaskUi(int userId) {
        this.userId=userId;
        setTitle(" Task Status");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());
        setBackground(cream);

        // Filter panel with JComboBox and button
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBackground(cream);

        JLabel filterLabel = new JLabel("Filter by Status: ");
        String[] statusOptions = {"All", "completed", "inprogress"};
        JComboBox<String> statusFilter = new JComboBox<>(statusOptions);
        JButton filterButton = new JButton("Filter");
        JButton backButton = new JButton("Back");
        backButton.setBackground(coffee2);
         filterPanel.add(backButton);
        filterPanel.add(filterLabel);
        filterPanel.add(statusFilter);
        filterPanel.add(filterButton);
        add(filterPanel, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"task_id", "employee_id", "task_name", "project_id", "task_state"};
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(columnNames);
        table = new JTable(tableModel);

        // Table sorter for filtering
        sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        // Customize table header
        JTableHeader header = table.getTableHeader();
        header.setBackground(coffee2);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 14));

        // Customize table cells
        table.setBackground(cream);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setGridColor(coffee3);
        table.setSelectionBackground(coffee2);
        table.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load tasks
        loadCompletedTasks();

        // Button action to filter
        filterButton.addActionListener(e -> {
            String selectedStatus = (String) statusFilter.getSelectedItem();
            if ("All".equals(selectedStatus)) {
                sorter.setRowFilter(null); // Show all rows
            } else {
                // Filter only the task_state column (index 4)
                sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + selectedStatus + "$", 4));
            }
        });
        backButton.addActionListener(e -> {
            dispose();
              

        });
    }
    

    private void loadCompletedTasks() {
        CompletedTask completedTask = new CompletedTask();
        try {
            ArrayList<String> cTasks = completedTask.findCompletedTask();
            for (String task : cTasks) {
                String[] taskData = task.split(",");
                tableModel.addRow(taskData);
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error reading the task file.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
