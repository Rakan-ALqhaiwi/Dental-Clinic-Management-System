package dentalclinicms;

import javax.swing.JOptionPane;

public class MainMenu extends javax.swing.JFrame {

    String username = "admin";
    String role = "Admin";

    public MainMenu() {
        this("admin", "Admin");
    }

    public MainMenu(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        lblLoggedInAs.setText("Logged in as: " + username + " (" + role + ")");
        setJMenuBar(new ClinicMenu(this, username, role));
        if (!role.equals("Admin"))
            btnUsers.setEnabled(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        lblHeaderLogo = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblLoggedInAs = new javax.swing.JLabel();
        menuGridPanel = new javax.swing.JPanel();
        btnPatients = new javax.swing.JButton();
        btnDoctors = new javax.swing.JButton();
        btnAppointments = new javax.swing.JButton();
        btnCalendar = new javax.swing.JButton();
        btnServices = new javax.swing.JButton();
        btnBilling = new javax.swing.JButton();
        btnUsers = new javax.swing.JButton();
        btnReports = new javax.swing.JButton();
        footerPanel = new javax.swing.JPanel();
        btnExit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System");
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 40, 24, 40));
        mainPanel.setPreferredSize(new java.awt.Dimension(750, 480));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 20));

        headerPanel.setOpaque(false);
        headerPanel.setLayout(new java.awt.GridBagLayout());

        lblHeaderLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/tooth_sm.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 16);
        headerPanel.add(lblHeaderLogo, gridBagConstraints);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(11, 83, 148));
        lblTitle.setText("<html>Dental Clinic<br>Management System</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        headerPanel.add(lblTitle, gridBagConstraints);

        lblLoggedInAs.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblLoggedInAs.setForeground(new java.awt.Color(85, 85, 85));
        lblLoggedInAs.setText("<html>Logged in as: <b>admin</b> (Admin)</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        headerPanel.add(lblLoggedInAs, gridBagConstraints);

        mainPanel.add(headerPanel, java.awt.BorderLayout.NORTH);

        menuGridPanel.setOpaque(false);
        menuGridPanel.setLayout(new java.awt.GridLayout(4, 2, 18, 14));

        btnPatients.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnPatients.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/patients.png"))); // NOI18N
        btnPatients.setText("Manage Patients");
        btnPatients.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPatients.setIconTextGap(14);
        btnPatients.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnPatients.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPatientsActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnPatients);

        btnDoctors.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnDoctors.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/doctors.png"))); // NOI18N
        btnDoctors.setText("Manage Doctors");
        btnDoctors.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDoctors.setIconTextGap(14);
        btnDoctors.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnDoctors.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoctorsActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnDoctors);

        btnAppointments.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnAppointments.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/appointments.png"))); // NOI18N
        btnAppointments.setText("Appointments");
        btnAppointments.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAppointments.setIconTextGap(14);
        btnAppointments.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnAppointments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAppointmentsActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnAppointments);

        btnCalendar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCalendar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/calendar.png"))); // NOI18N
        btnCalendar.setText("Appointment Calendar");
        btnCalendar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCalendar.setIconTextGap(14);
        btnCalendar.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnCalendar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalendarActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnCalendar);

        btnServices.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnServices.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/services.png"))); // NOI18N
        btnServices.setText("Services Management");
        btnServices.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnServices.setIconTextGap(14);
        btnServices.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnServices.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnServicesActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnServices);

        btnBilling.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnBilling.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/billing.png"))); // NOI18N
        btnBilling.setText("Billing / Invoice");
        btnBilling.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnBilling.setIconTextGap(14);
        btnBilling.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnBilling.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBillingActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnBilling);

        btnUsers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnUsers.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/user_shield.png"))); // NOI18N
        btnUsers.setText("User Management");
        btnUsers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsers.setIconTextGap(14);
        btnUsers.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsersActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnUsers);

        btnReports.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnReports.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/reports.png"))); // NOI18N
        btnReports.setText("Reports & Analytics");
        btnReports.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnReports.setIconTextGap(14);
        btnReports.setMargin(new java.awt.Insets(10, 20, 10, 16));
        btnReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportsActionPerformed(evt);
            }
        });
        menuGridPanel.add(btnReports);

        mainPanel.add(menuGridPanel, java.awt.BorderLayout.CENTER);

        footerPanel.setOpaque(false);

        btnExit.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnExit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/exit_red.png"))); // NOI18N
        btnExit.setText("Exit");
        btnExit.setIconTextGap(8);
        btnExit.setPreferredSize(new java.awt.Dimension(160, 40));
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });
        footerPanel.add(btnExit);

        mainPanel.add(footerPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPatientsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPatientsActionPerformed
        PatientManagement p = new PatientManagement(username, role);
        p.show();
        this.hide();
    }//GEN-LAST:event_btnPatientsActionPerformed

    private void btnDoctorsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoctorsActionPerformed
        DoctorManagement d = new DoctorManagement(username, role);
        d.show();
        this.hide();
    }//GEN-LAST:event_btnDoctorsActionPerformed

    private void btnAppointmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAppointmentsActionPerformed
        AppointmentManagement a = new AppointmentManagement(username, role);
        a.show();
        this.hide();
    }//GEN-LAST:event_btnAppointmentsActionPerformed

    private void btnCalendarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalendarActionPerformed
        AppointmentCalendar c = new AppointmentCalendar(username, role);
        c.show();
        this.hide();
    }//GEN-LAST:event_btnCalendarActionPerformed

    private void btnServicesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicesActionPerformed
        ServicesManagement s = new ServicesManagement(username, role);
        s.show();
        this.hide();
    }//GEN-LAST:event_btnServicesActionPerformed

    private void btnBillingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBillingActionPerformed
        BillingInvoice b = new BillingInvoice(username, role);
        b.show();
        this.hide();
    }//GEN-LAST:event_btnBillingActionPerformed

    private void btnUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsersActionPerformed
        UserManagement u = new UserManagement(username, role);
        u.show();
        this.hide();
    }//GEN-LAST:event_btnUsersActionPerformed

    private void btnReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportsActionPerformed
        ReportsAnalytics r = new ReportsAnalytics(username, role);
        r.show();
        this.hide();
    }//GEN-LAST:event_btnReportsActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        int x = JOptionPane.showConfirmDialog(null, "Are You Sure to Exit ...");
        if (x == 0)
            System.exit(0);
    }//GEN-LAST:event_btnExitActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainMenu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAppointments;
    private javax.swing.JButton btnBilling;
    private javax.swing.JButton btnCalendar;
    private javax.swing.JButton btnDoctors;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnPatients;
    private javax.swing.JButton btnReports;
    private javax.swing.JButton btnServices;
    private javax.swing.JButton btnUsers;
    private javax.swing.JPanel footerPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblHeaderLogo;
    private javax.swing.JLabel lblLoggedInAs;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel menuGridPanel;
    // End of variables declaration//GEN-END:variables
}
