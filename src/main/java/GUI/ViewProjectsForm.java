package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ViewProjectsForm extends JFrame {

    // Coffee theme colors (same style)
    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream   = new Color(244, 236, 224);

    private JTable table;
    private DefaultTableModel tableModel;

    private final String FILE_PATH = "Data/Projects.txt";

    public ViewProjectsForm() {

        setTitle("Project Management System - View Projects");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(cream);

        // ================= Header =================
        JPanel header = new JPanel();
        header.setBounds(0, 0, 900, 70);
        header.setBackground(coffee1);
        header.setLayout(null);

        JLabel title = new JLabel("Project Management System", SwingConstants.CENTER);
        title.setBounds(0, 5, 900, 30);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(cream);

        JLabel subTitle = new JLabel("View All Projects", SwingConstants.CENTER);
        subTitle.setBounds(0, 35, 900, 25);
        subTitle.setFont(new Font("Serif", Font.ITALIC, 18));
        subTitle.setForeground(coffee3);

        header.add(title);
        header.add(subTitle);
        add(header);

        // ================= Table Panel =================
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBounds(30, 100, 840, 400);
        tablePanel.setBorder(BorderFactory.createLineBorder(coffee1, 3));
        tablePanel.setBackground(cream);

        tableModel = new DefaultTableModel(
                new String[]{"Project ID", "Project Name", "Manager", "Status"}, 0
        ) {
           
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Serif", Font.PLAIN, 15));
        table.setSelectionBackground(coffee3);
        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader().setBackground(coffee1);
        table.getTableHeader().setForeground(cream);
        table.getTableHeader().setFont(new Font("Serif", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel);

        loadProjectsToTable();
    }

    // ================= Load Projects =================
    private void loadProjectsToTable() {

        tableModel.setRowCount(0);

        File file = new File(FILE_PATH);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this,
                    "Projects file not found",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    tableModel.addRow(data);
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading projects",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewProjectsForm().setVisible(true));
    }
}
