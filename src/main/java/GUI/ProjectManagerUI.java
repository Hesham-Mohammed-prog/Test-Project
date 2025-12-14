package GUI;

import Models.Project;
import Models.Tasks;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectManagerUI extends JFrame {

    private Color coffee1 = new Color(101, 67, 33);
    private Color coffee2 = new Color(141, 94, 49);
    private Color coffee3 = new Color(181, 136, 99);
    private Color cream = new Color(255, 249, 242);

    private JLabel percentageLabel;

    public ProjectManagerUI() {
        setTitle("Project Manager");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel left = new JPanel();
        left.setBackground(coffee1);
        left.setBounds(0,0,180,520);
        left.setLayout(null);
        JLabel title = new JLabel("PROJECT MANAGER", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setBounds(0,30,180,30);
        left.add(title);
        add(left);

        JPanel main = new JPanel(null);
        main.setBackground(cream);
        main.setBounds(180,0,420,520);
        add(main);

        JLabel hdr = new JLabel("Project Completion", SwingConstants.CENTER);
        hdr.setFont(new Font("Arial", Font.BOLD, 16));
        hdr.setBounds(20,15,380,30);
        main.add(hdr);

        JLabel pname = new JLabel("Project Name:");
        pname.setBounds(20,60,120,25);
        main.add(pname);
        JTextField pnameField = new JTextField();
        pnameField.setBounds(150,60,120,25);
        main.add(pnameField);

        JLabel pidLabel = new JLabel("Project ID:");
        pidLabel.setBounds(20,95,120,25);
        main.add(pidLabel);
        JTextField pidField = new JTextField();
        pidField.setBounds(150,95,80,25);
        main.add(pidField);

        JLabel totalLabel = new JLabel("Total Tasks:");
        totalLabel.setBounds(20,130,120,25);
        main.add(totalLabel);
        JTextField totalField = new JTextField();
        totalField.setBounds(150,130,80,25);
        main.add(totalField);

        JLabel completedLabel = new JLabel("Completed Tasks:");
        completedLabel.setBounds(20,170,120,25);
        main.add(completedLabel);
        JTextField completedField = new JTextField();
        completedField.setBounds(150,170,80,25);
        main.add(completedField);

        JButton calcBtn = new JButton("Calculate %");
        calcBtn.setBounds(250,130,120,60);
        calcBtn.setBackground(coffee2);
        calcBtn.setForeground(Color.WHITE);
        addHoverEffect(calcBtn, coffee2, coffee3);
        main.add(calcBtn);

        JButton computeFromTasks = new JButton("Compute From Tasks");
        computeFromTasks.setBounds(280,60,120,30);
        computeFromTasks.setBackground(coffee2);
        computeFromTasks.setForeground(Color.WHITE);
        addHoverEffect(computeFromTasks, coffee2, coffee3);
        main.add(computeFromTasks);

        percentageLabel = new JLabel("Completion: N/A", SwingConstants.CENTER);
        percentageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        percentageLabel.setBounds(20,190,380,30);
        main.add(percentageLabel);

        JSeparator sep = new JSeparator();
        sep.setBounds(20,230,380,5);
        main.add(sep);

        JLabel repHdr = new JLabel("Report Employee to Team Leader", SwingConstants.CENTER);
        repHdr.setBounds(20,245,380,25);
        main.add(repHdr);

        JLabel empIdLabel = new JLabel("Employee ID:");
        empIdLabel.setBounds(20,280,100,25);
        main.add(empIdLabel);
        JTextField empField = new JTextField();
        empField.setBounds(130,280,120,25);
        main.add(empField);

        JLabel msgLabel = new JLabel("Message:");
        msgLabel.setBounds(20,315,100,25);
        main.add(msgLabel);
        JTextArea msgArea = new JTextArea();
        msgArea.setBounds(130,315,270,60);
        main.add(msgArea);

        JButton sendBtn = new JButton("Send Report");
        sendBtn.setBounds(20,395,130,30);
        sendBtn.setBackground(coffee2);
        sendBtn.setForeground(Color.WHITE);
        addHoverEffect(sendBtn, coffee2, coffee3);
        main.add(sendBtn);

        JButton logout = new JButton("Logout");
        logout.setBounds(270,395,130,30);
        logout.setBackground(coffee2);
        logout.setForeground(Color.WHITE);
        addHoverEffect(logout, coffee2, coffee3);
        main.add(logout);

        calcBtn.addActionListener(e -> {
            String tn = pnameField.getText().trim();
            int total = parseIntSafe(totalField.getText());
            int completed = parseIntSafe(completedField.getText());
            double pct = 0.0;
            if (total > 0) pct = (completed * 100.0) / total;
            percentageLabel.setText(String.format("Completion: %.2f%%", pct));
            Project p = new Project();
            p.setProjectName(tn);
            p.setCompletionPercentage(pct);
            try (FileWriter fw = new FileWriter("Data/projects_summary.txt", true)) {
                fw.write(String.format("%s,%s,%.2f%%\n", nowTimestamp(), tn.isEmpty()?"<unnamed>":tn, pct));
            } catch (IOException ex) {
                // ignore persistence failure
            }
        });

        computeFromTasks.addActionListener(e -> {
            String pidText = pidField.getText().trim();
            if (pidText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Project ID to compute.", "Missing Data", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int pid = parseIntSafe(pidText);
            if (pid <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid Project ID.", "Invalid Data", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                java.util.List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Paths.get("Data/tasks.txt"));
                int total = 0;
                int completed = 0;
                for (String line : lines) {
                    if (line.trim().isEmpty()) continue;
                    try {
                        Tasks t = Tasks.fromFileString(line);
                        if (t.getProjectId() == pid) {
                            total++;
                            if (t.isCompleted()) completed++;
                        }
                    } catch (Exception ex) {
                        // skip malformed line
                    }
                }
                totalField.setText(String.valueOf(total));
                completedField.setText(String.valueOf(completed));
                double pct = 0.0;
                if (total > 0) pct = (completed * 100.0) / total;
                percentageLabel.setText(String.format("Completion: %.2f%%", pct));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to read tasks: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        sendBtn.addActionListener(e -> {
            String emp = empField.getText().trim();
            String msg = msgArea.getText().trim();
            if (emp.isEmpty() || msg.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please provide employee ID and message.", "Missing Data", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try (FileWriter fw = new FileWriter("Data/reports.txt", true)) {
                fw.write(String.format("%s,%s,%s\n", nowTimestamp(), emp, msg.replaceAll("\n"," ")));
                JOptionPane.showMessageDialog(this, "Report sent to Team Leader.", "Sent", JOptionPane.INFORMATION_MESSAGE);
                empField.setText(""); msgArea.setText("");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to save report: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        logout.addActionListener(e -> {
            dispose();
            new LoginUi().setVisible(true);
        });

    }

    private int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception ex) {
            return 0;
        }
    }

    private String nowTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    private void addHoverEffect(JButton btn, Color defaultColor, Color hoverColor) {
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(defaultColor);
            }
        });
    }

}
