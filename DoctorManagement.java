package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DoctorManagement extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    String username = "admin";
    String role = "Admin";

    public DoctorManagement() {
        this("admin", "Admin");
    }

    public DoctorManagement(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblDoctors.getModel();
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
        if (!role.equals("Admin")) {
            btnAdd.setEnabled(false);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);
        }
        readData();
    }

    void readData() {
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From DOCTORS ORDER BY DOCTOR_ID");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("DOCTOR_ID"), rs.getString("FULL_NAME"), rs.getString("SPECIALIZATION"),
                    rs.getString("PHONE"), rs.getString("EMAIL")});
                rows++;
            }
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        lblDoctorId = new javax.swing.JLabel();
        txtDoctorId = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblSpecialization = new javax.swing.JLabel();
        cmbSpecialization = new javax.swing.JComboBox<>();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        crudButtonsPanel = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        tableSectionPanel = new javax.swing.JPanel();
        searchPanel = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        tblDoctors = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Doctor Management");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 570));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setBackground(new java.awt.Color(245, 245, 245));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Doctor Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblDoctorId.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDoctorId.setText("Doctor ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblDoctorId, gridBagConstraints);

        txtDoctorId.setEditable(false);
        txtDoctorId.setBackground(new java.awt.Color(221, 225, 228));
        txtDoctorId.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtDoctorId, gridBagConstraints);

        lblFullName.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblFullName.setText("Full Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblFullName, gridBagConstraints);

        txtFullName.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtFullName, gridBagConstraints);

        lblSpecialization.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSpecialization.setText("Specialization:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblSpecialization, gridBagConstraints);

        cmbSpecialization.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "General Dentist", "Orthodontist", "Oral Surgeon", "Pediatric Dentist", "Endodontist", "Periodontist" }));
        cmbSpecialization.setPreferredSize(new java.awt.Dimension(250, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(cmbSpecialization, gridBagConstraints);

        lblPhone.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPhone.setText("Phone Number:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblPhone, gridBagConstraints);

        txtPhone.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtPhone, gridBagConstraints);

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblEmail.setText("Email:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblEmail, gridBagConstraints);

        txtEmail.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtEmail, gridBagConstraints);

        crudButtonsPanel.setOpaque(false);
        crudButtonsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 5));

        btnAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/add_green.png"))); // NOI18N
        btnAdd.setText("Add");
        btnAdd.setIconTextGap(8);
        btnAdd.setPreferredSize(new java.awt.Dimension(110, 32));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnAdd);

        btnUpdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/edit_orange.png"))); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.setIconTextGap(8);
        btnUpdate.setPreferredSize(new java.awt.Dimension(110, 32));
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnUpdate);

        btnDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/delete_red.png"))); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.setIconTextGap(8);
        btnDelete.setPreferredSize(new java.awt.Dimension(110, 32));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnDelete);

        btnClear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/erase_red.png"))); // NOI18N
        btnClear.setText("Clear");
        btnClear.setIconTextGap(8);
        btnClear.setPreferredSize(new java.awt.Dimension(110, 32));
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnClear);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 8, 0);
        formPanel.add(crudButtonsPanel, gridBagConstraints);

        mainPanel.add(formPanel, java.awt.BorderLayout.NORTH);

        tableSectionPanel.setOpaque(false);
        tableSectionPanel.setLayout(new java.awt.BorderLayout(0, 8));

        searchPanel.setOpaque(false);
        searchPanel.setLayout(new java.awt.BorderLayout(8, 0));

        lblSearch.setText("Search:");
        searchPanel.add(lblSearch, java.awt.BorderLayout.WEST);

        txtSearch.setPreferredSize(new java.awt.Dimension(400, 30));
        searchPanel.add(txtSearch, java.awt.BorderLayout.CENTER);

        btnSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/search_blue.png"))); // NOI18N
        btnSearch.setText("Search");
        btnSearch.setIconTextGap(8);
        btnSearch.setPreferredSize(new java.awt.Dimension(105, 30));
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        searchPanel.add(btnSearch, java.awt.BorderLayout.EAST);

        tableSectionPanel.add(searchPanel, java.awt.BorderLayout.NORTH);

        tblDoctors.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Dr. Demo 01", "General Dentist", "0000001111", "doctor01@example.com"},
                {"2", "Dr. Demo 02", "Orthodontist", "0000002222", "doctor02@example.com"},
                {"3", "Dr. Demo 03", "Oral Surgeon", "0000003333", "doctor03@example.com"},
                {"4", "Dr. Demo 04", "Pediatric Dentist", "0000004444", "doctor04@example.com"}
            },
            new String [] {
                "ID", "Name", "Specialization", "Phone", "Email"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDoctors.setRowHeight(24);
        tblDoctors.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDoctorsMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblDoctors);

        tableSectionPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(tableSectionPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name1 = txtFullName.getText();
        String spec1 = cmbSpecialization.getSelectedItem().toString();
        String phone1 = txtPhone.getText();
        String email1 = txtEmail.getText();

        if (name1.isEmpty() || phone1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Doctor Name and Phone ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "INSERT INTO DOCTORS (FULL_NAME, SPECIALIZATION, PHONE, EMAIL) VALUES ('" + name1 + "', '" + spec1 + "', '" + phone1 + "', '" + email1 + "')";
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "New Doctor Added to DB .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Doctor Not Added .... " + ex);
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtDoctorId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Doctor from the Table First ....");
        }
        else {
            String id1 = txtDoctorId.getText();
            String name1 = txtFullName.getText();
            String spec1 = cmbSpecialization.getSelectedItem().toString();
            String phone1 = txtPhone.getText();
            String email1 = txtEmail.getText();

            if (name1.isEmpty() || phone1.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Doctor Name and Phone ....");
            }
            else {
                String sql = "Update DOCTORS set FULL_NAME = '" + name1 + "', SPECIALIZATION = '" + spec1 + "', PHONE = '" + phone1 + "', EMAIL = '" + email1 + "' Where DOCTOR_ID = " + id1;
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblDoctors.setValueAt(name1, tblDoctors.getSelectedRow(), 1);
                    tblDoctors.setValueAt(spec1, tblDoctors.getSelectedRow(), 2);
                    tblDoctors.setValueAt(phone1, tblDoctors.getSelectedRow(), 3);
                    tblDoctors.setValueAt(email1, tblDoctors.getSelectedRow(), 4);
                    JOptionPane.showMessageDialog(this, "Doctor Updated .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Doctor Not Updated .... " + ex);
                }
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtDoctorId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Doctor from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this Doctor ...");
            if (x == 0) {
                String sql = "DELETE FROM DOCTORS WHERE DOCTOR_ID = " + txtDoctorId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblmodel.removeRow(tblDoctors.getSelectedRow());
                    JOptionPane.showMessageDialog(this, "Doctor Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete, this Doctor has Appointments .... ");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtDoctorId.setText("");
        txtFullName.setText("");
        cmbSpecialization.setSelectedIndex(0);
        txtPhone.setText("");
        txtEmail.setText("");
        txtSearch.setText("");
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From DOCTORS WHERE FULL_NAME LIKE '%" + txtSearch.getText() + "%'");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("DOCTOR_ID"), rs.getString("FULL_NAME"), rs.getString("SPECIALIZATION"),
                    rs.getString("PHONE"), rs.getString("EMAIL")});
                rows++;
            }
            if (rows == 0)
                JOptionPane.showMessageDialog(this, "Doctor Not Found ....");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblDoctorsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDoctorsMouseClicked
        txtDoctorId.setText(tblDoctors.getValueAt(tblDoctors.getSelectedRow(), 0).toString());
        txtFullName.setText(tblDoctors.getValueAt(tblDoctors.getSelectedRow(), 1).toString());
        cmbSpecialization.setSelectedItem(tblDoctors.getValueAt(tblDoctors.getSelectedRow(), 2).toString());
        txtPhone.setText(tblDoctors.getValueAt(tblDoctors.getSelectedRow(), 3).toString());
        txtEmail.setText(tblDoctors.getValueAt(tblDoctors.getSelectedRow(), 4).toString());
    }//GEN-LAST:event_tblDoctorsMouseClicked


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DoctorManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DoctorManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DoctorManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DoctorManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DoctorManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbSpecialization;
    private javax.swing.JPanel crudButtonsPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblDoctorId;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSpecialization;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JPanel tableSectionPanel;
    private javax.swing.JTable tblDoctors;
    private javax.swing.JTextField txtDoctorId;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
