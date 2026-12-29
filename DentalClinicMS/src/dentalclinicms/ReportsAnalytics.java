package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ReportsAnalytics extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    DefaultTableModel  tblmodel2 = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    Statement    st2;
    ResultSet    rs2;
    String username = "admin";
    String role = "Admin";

    public ReportsAnalytics() {
        this("admin", "Admin");
    }

    public ReportsAnalytics(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblDoctorRevenue.getModel();
        tblmodel2 = (DefaultTableModel) tblInvoicesLog.getModel();
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
        loadCombo();
        readData();
    }

    void loadCombo() {
        cmbDoctorFilter.removeAllItems();
        cmbDoctorFilter.addItem("All Doctors");
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select DOCTOR_ID, FULL_NAME From DOCTORS Order By FULL_NAME");
            while (rs.next())
                cmbDoctorFilter.addItem(rs.getInt("DOCTOR_ID") + " - " + rs.getString("FULL_NAME"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Doctor Data Found ...." + ex);
        }
    }

    void readData() {
        String docId = "";
        if (cmbDoctorFilter.getSelectedIndex() > 0)
            docId = cmbDoctorFilter.getSelectedItem().toString().split(" - ")[0];
        String docWhere = "";
        String schedWhere = " Where STATUS = 'Scheduled'";
        if (!docId.isEmpty()) {
            docWhere = " Where DOCTOR_ID = " + docId;
            schedWhere = " Where DOCTOR_ID = " + docId + " And STATUS = 'Scheduled'";
        }
        int rows = 0;
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select Count(*) As C From APPOINTMENTS" + docWhere);
            if (rs.next())
                lblTotalAppointmentsVal.setText(String.valueOf(rs.getInt("C")));
            rs = st.executeQuery("Select Count(*) As C From APPOINTMENTS" + schedWhere);
            if (rs.next())
                lblActiveAppointmentsVal.setText(String.valueOf(rs.getInt("C")));
            if (!role.equals("Admin")) {
                lblTotalRevenueVal.setText("Restricted");
                lblUnpaidBalanceVal.setText("Restricted");
            }
            else if (docId.isEmpty()) {
                rs = st.executeQuery("Select Sum(PAID_AMOUNT) As S From INVOICES");
                if (rs.next())
                    lblTotalRevenueVal.setText(String.format("%.2f", rs.getDouble("S")));
                rs = st.executeQuery("Select Sum(TOTAL_AMOUNT - PAID_AMOUNT) As S From INVOICES");
                if (rs.next())
                    lblUnpaidBalanceVal.setText(String.format("%.2f", rs.getDouble("S")));
            }
            else {
                rs = st.executeQuery("Select Sum(I.PAID_AMOUNT) As S From INVOICES I, APPOINTMENTS A"
                    + " Where I.APPOINTMENT_ID = A.APPOINTMENT_ID And A.DOCTOR_ID = " + docId);
                if (rs.next())
                    lblTotalRevenueVal.setText(String.format("%.2f", rs.getDouble("S")));
                rs = st.executeQuery("Select Sum(I.TOTAL_AMOUNT - I.PAID_AMOUNT) As S From INVOICES I, APPOINTMENTS A"
                    + " Where I.APPOINTMENT_ID = A.APPOINTMENT_ID And A.DOCTOR_ID = " + docId);
                if (rs.next())
                    lblUnpaidBalanceVal.setText(String.format("%.2f", rs.getDouble("S")));
            }
            tblmodel.setRowCount(0);
            rs = st.executeQuery("Select DOCTOR_ID, FULL_NAME, SPECIALIZATION From DOCTORS" + docWhere + " Order By DOCTOR_ID");
            while (rs.next()) {
                st2 = conn.createStatement();
                rs2 = st2.executeQuery("Select Count(*) As C From APPOINTMENTS Where DOCTOR_ID = " + rs.getInt("DOCTOR_ID"));
                rs2.next();
                int visits = rs2.getInt("C");
                st2 = conn.createStatement();
                rs2 = st2.executeQuery("Select Sum(I.PAID_AMOUNT) As S From INVOICES I, APPOINTMENTS A"
                    + " Where I.APPOINTMENT_ID = A.APPOINTMENT_ID And A.DOCTOR_ID = " + rs.getInt("DOCTOR_ID"));
                rs2.next();
                double money = rs2.getDouble("S");
                tblmodel.insertRow(rows, new Object[]{rs.getString("FULL_NAME"), rs.getString("SPECIALIZATION"), visits, String.format("%.2f", money)});
                rows++;
            }
            tblmodel2.setRowCount(0);
            if (role.equals("Admin")) {
                String sql = "Select I.INVOICE_ID, P.FULL_NAME, I.INVOICE_DATE, I.TOTAL_AMOUNT, I.PAID_AMOUNT, I.STATUS"
                    + " From INVOICES I, APPOINTMENTS A, PATIENTS P"
                    + " Where I.APPOINTMENT_ID = A.APPOINTMENT_ID And A.PATIENT_ID = P.PATIENT_ID";
                if (!cmbInvoiceStatus.getSelectedItem().toString().equals("All"))
                    sql = sql + " And I.STATUS = '" + cmbInvoiceStatus.getSelectedItem().toString() + "'";
                if (!docId.isEmpty())
                    sql = sql + " And A.DOCTOR_ID = " + docId;
                sql = sql + " Order By I.INVOICE_ID";
                rows = 0;
                rs = st.executeQuery(sql);
                while (rs.next()) {
                    tblmodel2.insertRow(rows, new Object[]{rs.getInt("INVOICE_ID"), rs.getString("FULL_NAME"),
                        rs.getString("INVOICE_DATE"), rs.getString("TOTAL_AMOUNT"), rs.getString("PAID_AMOUNT"), rs.getString("STATUS")});
                    rows++;
                }
            }
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        summaryOuterPanel = new javax.swing.JPanel();
        filtersPanel = new javax.swing.JPanel();
        lblDoctorFilter = new javax.swing.JLabel();
        cmbDoctorFilter = new javax.swing.JComboBox<>();
        lblInvoiceStatus = new javax.swing.JLabel();
        cmbInvoiceStatus = new javax.swing.JComboBox<>();
        btnRefreshReport = new javax.swing.JButton();
        kpiCardsPanel = new javax.swing.JPanel();
        cardTotalAppts = new javax.swing.JPanel();
        lblCard1Title = new javax.swing.JLabel();
        lblTotalAppointmentsVal = new javax.swing.JLabel();
        cardActiveAppts = new javax.swing.JPanel();
        lblCard2Title = new javax.swing.JLabel();
        lblActiveAppointmentsVal = new javax.swing.JLabel();
        cardTotalRevenue = new javax.swing.JPanel();
        lblCard3Title = new javax.swing.JLabel();
        lblTotalRevenueVal = new javax.swing.JLabel();
        cardUnpaidBalance = new javax.swing.JPanel();
        lblCard4Title = new javax.swing.JLabel();
        lblUnpaidBalanceVal = new javax.swing.JLabel();
        bottomTablesPanel = new javax.swing.JPanel();
        doctorRevenuePanel = new javax.swing.JPanel();
        doctorScrollPane = new javax.swing.JScrollPane();
        tblDoctorRevenue = new javax.swing.JTable();
        invoicesLogPanel = new javax.swing.JPanel();
        invoicesScrollPane = new javax.swing.JScrollPane();
        tblInvoicesLog = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Reports & Financial Analytics");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 14, 14));
        mainPanel.setPreferredSize(new java.awt.Dimension(1080, 540));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 12));

        summaryOuterPanel.setBackground(new java.awt.Color(245, 245, 245));
        summaryOuterPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Clinic Summary & Filters", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        summaryOuterPanel.setLayout(new java.awt.BorderLayout(0, 10));

        filtersPanel.setOpaque(false);
        filtersPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 4));

        lblDoctorFilter.setText("Doctor Filter:");
        filtersPanel.add(lblDoctorFilter);

        cmbDoctorFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Doctors", "1 - Dr. Demo 01", "2 - Dr. Demo 02", "3 - Dr. Demo 03", "4 - Dr. Demo 04" }));
        cmbDoctorFilter.setPreferredSize(new java.awt.Dimension(210, 28));
        filtersPanel.add(cmbDoctorFilter);

        lblInvoiceStatus.setText("Invoice Status:");
        filtersPanel.add(lblInvoiceStatus);

        cmbInvoiceStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Paid", "Unpaid" }));
        cmbInvoiceStatus.setPreferredSize(new java.awt.Dimension(140, 28));
        filtersPanel.add(cmbInvoiceStatus);

        btnRefreshReport.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/search_blue.png"))); // NOI18N
        btnRefreshReport.setText("Refresh Report");
        btnRefreshReport.setIconTextGap(8);
        btnRefreshReport.setPreferredSize(new java.awt.Dimension(150, 30));
        btnRefreshReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshReportActionPerformed(evt);
            }
        });
        filtersPanel.add(btnRefreshReport);

        summaryOuterPanel.add(filtersPanel, java.awt.BorderLayout.NORTH);

        kpiCardsPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 8, 6, 8));
        kpiCardsPanel.setOpaque(false);
        kpiCardsPanel.setLayout(new java.awt.GridLayout(1, 4, 12, 0));

        cardTotalAppts.setBackground(new java.awt.Color(255, 255, 255));
        cardTotalAppts.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 216, 220)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        cardTotalAppts.setLayout(new java.awt.GridLayout(2, 1));

        lblCard1Title.setForeground(new java.awt.Color(102, 102, 102));
        lblCard1Title.setText("Total Appointments");
        cardTotalAppts.add(lblCard1Title);

        lblTotalAppointmentsVal.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTotalAppointmentsVal.setForeground(new java.awt.Color(11, 83, 148));
        lblTotalAppointmentsVal.setText("7");
        cardTotalAppts.add(lblTotalAppointmentsVal);

        kpiCardsPanel.add(cardTotalAppts);

        cardActiveAppts.setBackground(new java.awt.Color(255, 255, 255));
        cardActiveAppts.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 216, 220)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        cardActiveAppts.setLayout(new java.awt.GridLayout(2, 1));

        lblCard2Title.setForeground(new java.awt.Color(102, 102, 102));
        lblCard2Title.setText("Scheduled / Active");
        cardActiveAppts.add(lblCard2Title);

        lblActiveAppointmentsVal.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblActiveAppointmentsVal.setForeground(new java.awt.Color(11, 83, 148));
        lblActiveAppointmentsVal.setText("5");
        cardActiveAppts.add(lblActiveAppointmentsVal);

        kpiCardsPanel.add(cardActiveAppts);

        cardTotalRevenue.setBackground(new java.awt.Color(255, 255, 255));
        cardTotalRevenue.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 216, 220)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        cardTotalRevenue.setLayout(new java.awt.GridLayout(2, 1));

        lblCard3Title.setForeground(new java.awt.Color(102, 102, 102));
        lblCard3Title.setText("Total Revenue (JD)");
        cardTotalRevenue.add(lblCard3Title);

        lblTotalRevenueVal.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTotalRevenueVal.setForeground(new java.awt.Color(34, 139, 34));
        lblTotalRevenueVal.setText("130.0");
        cardTotalRevenue.add(lblTotalRevenueVal);

        kpiCardsPanel.add(cardTotalRevenue);

        cardUnpaidBalance.setBackground(new java.awt.Color(255, 255, 255));
        cardUnpaidBalance.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 216, 220)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        cardUnpaidBalance.setLayout(new java.awt.GridLayout(2, 1));

        lblCard4Title.setForeground(new java.awt.Color(102, 102, 102));
        lblCard4Title.setText("Unpaid Balance (JD)");
        cardUnpaidBalance.add(lblCard4Title);

        lblUnpaidBalanceVal.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblUnpaidBalanceVal.setForeground(new java.awt.Color(204, 41, 41));
        lblUnpaidBalanceVal.setText("30.0");
        cardUnpaidBalance.add(lblUnpaidBalanceVal);

        kpiCardsPanel.add(cardUnpaidBalance);

        summaryOuterPanel.add(kpiCardsPanel, java.awt.BorderLayout.CENTER);

        mainPanel.add(summaryOuterPanel, java.awt.BorderLayout.NORTH);

        bottomTablesPanel.setOpaque(false);
        bottomTablesPanel.setLayout(new java.awt.GridLayout(1, 2, 14, 0));

        doctorRevenuePanel.setBackground(new java.awt.Color(245, 245, 245));
        doctorRevenuePanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Revenue by Doctor", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        doctorRevenuePanel.setLayout(new java.awt.BorderLayout());

        tblDoctorRevenue.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Dr. Demo 01", "General Dentist", "2", "30.0"},
                {"Dr. Demo 02", "Orthodontist", "2", "130.0"},
                {"Dr. Demo 03", "Oral Surgeon", "1", "0.0"},
                {"Dr. Demo 04", "Pediatric Dentist", "1", "0.0"}
            },
            new String [] {
                "Doctor Name", "Specialization", "Visits", "Est. Revenue (JD)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDoctorRevenue.setRowHeight(24);
        doctorScrollPane.setViewportView(tblDoctorRevenue);

        doctorRevenuePanel.add(doctorScrollPane, java.awt.BorderLayout.CENTER);

        bottomTablesPanel.add(doctorRevenuePanel);

        invoicesLogPanel.setBackground(new java.awt.Color(245, 245, 245));
        invoicesLogPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Saved Invoices Log", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        invoicesLogPanel.setLayout(new java.awt.BorderLayout());

        tblInvoicesLog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Demo Patient 02", "2026-11-10", "130.0", "130.0", "Paid"},
                {"2", "Demo Patient 01", "2026-11-10", "30.0", "0.0", "Unpaid"}
            },
            new String [] {
                "Invoice ID", "Patient", "Date", "Total (JD)", "Paid (JD)", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblInvoicesLog.setRowHeight(24);
        invoicesScrollPane.setViewportView(tblInvoicesLog);

        invoicesLogPanel.add(invoicesScrollPane, java.awt.BorderLayout.CENTER);

        bottomTablesPanel.add(invoicesLogPanel);

        mainPanel.add(bottomTablesPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshReportActionPerformed
        readData();
    }//GEN-LAST:event_btnRefreshReportActionPerformed


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ReportsAnalytics.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReportsAnalytics.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReportsAnalytics.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReportsAnalytics.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReportsAnalytics().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomTablesPanel;
    private javax.swing.JButton btnRefreshReport;
    private javax.swing.JPanel cardActiveAppts;
    private javax.swing.JPanel cardTotalAppts;
    private javax.swing.JPanel cardTotalRevenue;
    private javax.swing.JPanel cardUnpaidBalance;
    private javax.swing.JComboBox<String> cmbDoctorFilter;
    private javax.swing.JComboBox<String> cmbInvoiceStatus;
    private javax.swing.JPanel doctorRevenuePanel;
    private javax.swing.JScrollPane doctorScrollPane;
    private javax.swing.JPanel filtersPanel;
    private javax.swing.JPanel invoicesLogPanel;
    private javax.swing.JScrollPane invoicesScrollPane;
    private javax.swing.JPanel kpiCardsPanel;
    private javax.swing.JLabel lblActiveAppointmentsVal;
    private javax.swing.JLabel lblCard1Title;
    private javax.swing.JLabel lblCard2Title;
    private javax.swing.JLabel lblCard3Title;
    private javax.swing.JLabel lblCard4Title;
    private javax.swing.JLabel lblDoctorFilter;
    private javax.swing.JLabel lblInvoiceStatus;
    private javax.swing.JLabel lblTotalAppointmentsVal;
    private javax.swing.JLabel lblTotalRevenueVal;
    private javax.swing.JLabel lblUnpaidBalanceVal;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel summaryOuterPanel;
    private javax.swing.JTable tblDoctorRevenue;
    private javax.swing.JTable tblInvoicesLog;
    // End of variables declaration//GEN-END:variables
}
