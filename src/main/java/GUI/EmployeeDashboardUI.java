package GUI;

public class EmployeeDashboardUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmployeeDashboardUI.class.getName());

    public EmployeeDashboardUI() {
        initComponents();
    }
    
    private int empID;
    
    public EmployeeDashboardUI(int empID) {
    this.empID = empID; 

    initComponents();     

    displayEmployeeID(); 
    }
    
    private void displayEmployeeID() {
    employeeIDLabel.setText("Your ID: " + empID);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        ViewTasksButton = new javax.swing.JButton();
        FinishTaskButton = new javax.swing.JButton();
        ViewPenaltiesButton = new javax.swing.JButton();
        LogoutButton = new javax.swing.JButton();
        EntryTimeButton = new javax.swing.JButton();
        RequestVacationButton = new javax.swing.JButton();
        employeeIDLabel = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Employee Dashboard");

        jPanel1.setBackground(new java.awt.Color(255, 249, 242));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 600));

        jPanel2.setBackground(new java.awt.Color(101, 67, 33));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(14, 109, 194), 1, true));
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 450));

        ViewTasksButton.setBackground(new java.awt.Color(141, 94, 49));
        ViewTasksButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ViewTasksButton.setForeground(new java.awt.Color(255, 249, 242));
        ViewTasksButton.setText("View Assigned Tasks");
        ViewTasksButton.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
        ViewTasksButton.setBorderPainted(false);
        ViewTasksButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ViewTasksButton.setFocusPainted(false);
        ViewTasksButton.setName(""); // NOI18N
        ViewTasksButton.setOpaque(true);
        ViewTasksButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewTasksButtonActionPerformed(evt);
            }
        });

        FinishTaskButton.setBackground(new java.awt.Color(141, 94, 49));
        FinishTaskButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        FinishTaskButton.setForeground(new java.awt.Color(255, 249, 242));
        FinishTaskButton.setText("Finish Task");
        FinishTaskButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        FinishTaskButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        FinishTaskButton.setName(""); // NOI18N
        FinishTaskButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinishTaskButtonActionPerformed(evt);
            }
        });

        ViewPenaltiesButton.setBackground(new java.awt.Color(141, 94, 49));
        ViewPenaltiesButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ViewPenaltiesButton.setForeground(new java.awt.Color(255, 249, 242));
        ViewPenaltiesButton.setText("View Penalties");
        ViewPenaltiesButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        ViewPenaltiesButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ViewPenaltiesButton.setName(""); // NOI18N
        ViewPenaltiesButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewPenaltiesButtonActionPerformed(evt);
            }
        });

        LogoutButton.setBackground(new java.awt.Color(141, 94, 49));
        LogoutButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LogoutButton.setForeground(new java.awt.Color(255, 249, 242));
        LogoutButton.setText("Logout");
        LogoutButton.setActionCommand("Lougout");
        LogoutButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        LogoutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LogoutButton.setName(""); // NOI18N
        LogoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutButtonActionPerformed(evt);
            }
        });

        EntryTimeButton.setBackground(new java.awt.Color(141, 94, 49));
        EntryTimeButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EntryTimeButton.setForeground(new java.awt.Color(255, 249, 242));
        EntryTimeButton.setText("Attendance");
        EntryTimeButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        EntryTimeButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        EntryTimeButton.setName(""); // NOI18N
        EntryTimeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EntryTimeButtonActionPerformed(evt);
            }
        });

        RequestVacationButton.setBackground(new java.awt.Color(141, 94, 49));
        RequestVacationButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RequestVacationButton.setForeground(new java.awt.Color(255, 249, 242));
        RequestVacationButton.setText("Request Vacation");
        RequestVacationButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        RequestVacationButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RequestVacationButton.setName(""); // NOI18N
        RequestVacationButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RequestVacationButtonActionPerformed(evt);
            }
        });

        employeeIDLabel.setBackground(new java.awt.Color(141, 94, 49));
        employeeIDLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        employeeIDLabel.setForeground(new java.awt.Color(255, 249, 242));
        employeeIDLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel7.setBackground(new java.awt.Color(141, 94, 49));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 249, 242));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Employee Dashboard");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(employeeIDLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(FinishTaskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EntryTimeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(RequestVacationButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ViewPenaltiesButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ViewTasksButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                        .addComponent(LogoutButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(36, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(employeeIDLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ViewTasksButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(FinishTaskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(EntryTimeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ViewPenaltiesButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(RequestVacationButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 154, Short.MAX_VALUE)
                .addComponent(LogoutButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(504, Short.MAX_VALUE)))
        );

        jPanel3.setBackground(new java.awt.Color(244, 236, 224));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(92, 58, 30));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText(" to navigate through the project");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(101, 67, 33));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Use the dashboard on the left ");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(92, 58, 30));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Welcome To Employee Home Page");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(101, 67, 33));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("------------------------------------------------");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 367, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(81, 81, 81)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 568, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 693, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 570, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void RequestVacationButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RequestVacationButtonActionPerformed
        String name = "";
        EmployeeVacationUI vacUI = new EmployeeVacationUI(name,empID);
        vacUI.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_RequestVacationButtonActionPerformed

    private void EntryTimeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EntryTimeButtonActionPerformed
        EmployeeTimeUI vacUI = new EmployeeTimeUI(empID);
        vacUI.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_EntryTimeButtonActionPerformed

    private void LogoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutButtonActionPerformed
        LoginUi login = new LoginUi();
        login.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_LogoutButtonActionPerformed

    private void ViewPenaltiesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewPenaltiesButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ViewPenaltiesButtonActionPerformed

    private void FinishTaskButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinishTaskButtonActionPerformed
        this.dispose();

    FinishTaskUI finishUI = new FinishTaskUI(empID);  
    finishUI.setVisible(true);
    }//GEN-LAST:event_FinishTaskButtonActionPerformed

    private void ViewTasksButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewTasksButtonActionPerformed
        
        EmployeeTasksUI tasksUI = new EmployeeTasksUI(empID);
        tasksUI.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ViewTasksButtonActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new EmployeeDashboardUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EntryTimeButton;
    private javax.swing.JButton FinishTaskButton;
    private javax.swing.JButton LogoutButton;
    private javax.swing.JButton RequestVacationButton;
    private javax.swing.JButton ViewPenaltiesButton;
    private javax.swing.JButton ViewTasksButton;
    private javax.swing.JLabel employeeIDLabel;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
