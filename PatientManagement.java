package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PatientManagement extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    String username = "admin";
    String role = "Admin";

    public PatientManagement() {
        this("admin", "Admin");
    }

    public PatientManagement(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblPatients.getModel();
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
        readData();
    }

    void readData() {
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From PATIENTS ORDER BY PATIENT_ID");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("PATIENT_ID"), rs.getString("FULL_NAME"), rs.getString("GENDER"),
                    rs.getString("DATE_OF_BIRTH"), rs.getString("PHONE"), rs.getString("ADDRESS")});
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

        genderGroup = new javax.swing.ButtonGroup();
        mainPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        lblPatientId = new javax.swing.JLabel();
        txtPatientId = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblGender = new javax.swing.JLabel();
        genderPanel = new javax.swing.JPanel();
        rdoMale = new javax.swing.JRadioButton();
        rdoFemale = new javax.swing.JRadioButton();
        lblDob = new javax.swing.JLabel();
        dobPanel = new javax.swing.JPanel();
        txtDob = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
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
        tblPatients = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Patient Management");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 590));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setBackground(new java.awt.Color(245, 245, 245));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Patient Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblPatientId.setText("Patient ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblPatientId, gridBagConstraints);

        txtPatientId.setEditable(false);
        txtPatientId.setBackground(new java.awt.Color(221, 225, 228));
        txtPatientId.setPreferredSize(new java.awt.Dimension(190, 28));
        txtPatientId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPatientIdActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 80);
        formPanel.add(txtPatientId, gridBagConstraints);

        lblFullName.setText("Full Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblFullName, gridBagConstraints);

        txtFullName.setPreferredSize(new java.awt.Dimension(460, 28));
        txtFullName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFullNameActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 80);
        formPanel.add(txtFullName, gridBagConstraints);

        lblGender.setText("Gender:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblGender, gridBagConstraints);

        genderPanel.setOpaque(false);
        genderPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 2));

        genderGroup.add(rdoMale);
        rdoMale.setSelected(true);
        rdoMale.setText("Male");
        genderPanel.add(rdoMale);

        genderGroup.add(rdoFemale);
        rdoFemale.setText("Female");
        genderPanel.add(rdoFemale);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 80);
        formPanel.add(genderPanel, gridBagConstraints);

        lblDob.setText("Date of Birth:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblDob, gridBagConstraints);

        dobPanel.setOpaque(false);
        dobPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        txtDob.setText("2000-01-01");
        txtDob.setPreferredSize(new java.awt.Dimension(190, 28));
        dobPanel.add(txtDob);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 80);
        formPanel.add(dobPanel, gridBagConstraints);

        lblPhone.setText("Phone Number:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblPhone, gridBagConstraints);

        txtPhone.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 80);
        formPanel.add(txtPhone, gridBagConstraints);

        lblAddress.setText("Address:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 80, 6, 16);
        formPanel.add(lblAddress, gridBagConstraints);

        txtAddress.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 80);
        formPanel.add(txtAddress, gridBagConstraints);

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
        gridBagConstraints.gridy = 6;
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

        tblPatients.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Demo Patient 01", "Male", "1990-01-01", "0000004567", "Demo City"},
                {"2", "Demo Patient 02", "Female", "1990-01-02", "0000006543", "Demo City"},
                {"3", "Demo Patient 03", "Male", "1990-01-03", "0000005555", "Demo City"},
                {"4", "Demo Patient 04", "Female", "1990-01-04", "0000006666", "Demo City"}
            },
            new String [] {
                "ID", "Name", "Gender", "DOB", "Phone", "Address"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPatients.setRowHeight(24);
        tblPatients.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPatientsMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblPatients);

        tableSectionPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(tableSectionPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name1 = txtFullName.getText();
        String dob1 = txtDob.getText();
        String phone1 = txtPhone.getText();
        String address1 = txtAddress.getText();
        String gender1 = "";
        if (rdoMale.isSelected())
            gender1 = rdoMale.getText();
        if (rdoFemale.isSelected())
            gender1 = rdoFemale.getText();

        if (name1.isEmpty() || phone1.isEmpty() || dob1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Name, Date of Birth and Phone ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "INSERT INTO PATIENTS (FULL_NAME, GENDER, DATE_OF_BIRTH, PHONE, ADDRESS) VALUES ('" + name1 + "', '" + gender1 + "', '" + dob1 + "', '" + phone1 + "', '" + address1 + "')";
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "New Patient Added to DB .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Patient Not Added, Date must be YYYY-MM-DD .... ");
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtPatientId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Patient from the Table First ....");
        }
        else {
            String id1 = txtPatientId.getText();
            String name1 = txtFullName.getText();
            String dob1 = txtDob.getText();
            String phone1 = txtPhone.getText();
            String address1 = txtAddress.getText();
            String gender1 = "";
            if (rdoMale.isSelected())
                gender1 = rdoMale.getText();
            if (rdoFemale.isSelected())
                gender1 = rdoFemale.getText();

            String sql = "Update PATIENTS set FULL_NAME = '" + name1 + "', GENDER = '" + gender1 + "', DATE_OF_BIRTH = '" + dob1 + "', PHONE = '" + phone1 + "', ADDRESS = '" + address1 + "' Where PATIENT_ID = " + id1;
            try {
                st = conn.createStatement();
                st.executeUpdate(sql);
                tblPatients.setValueAt(name1, tblPatients.getSelectedRow(), 1);
                tblPatients.setValueAt(gender1, tblPatients.getSelectedRow(), 2);
                tblPatients.setValueAt(dob1, tblPatients.getSelectedRow(), 3);
                tblPatients.setValueAt(phone1, tblPatients.getSelectedRow(), 4);
                tblPatients.setValueAt(address1, tblPatients.getSelectedRow(), 5);
                JOptionPane.showMessageDialog(this, "Patient Updated .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Patient Not Updated .... " + ex);
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtPatientId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Patient from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this Patient ...");
            if (x == 0) {
                String sql = "DELETE FROM PATIENTS WHERE PATIENT_ID = " + txtPatientId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblmodel.removeRow(tblPatients.getSelectedRow());
                    JOptionPane.showMessageDialog(this, "Patient Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete, this Patient has Appointments .... ");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtPatientId.setText("");
        txtFullName.setText("");
        txtDob.setText("2000-01-01");
        txtPhone.setText("");
        txtAddress.setText("");
        txtSearch.setText("");
        rdoMale.setSelected(true);
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From PATIENTS WHERE FULL_NAME LIKE '%" + txtSearch.getText() + "%'");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("PATIENT_ID"), rs.getString("FULL_NAME"), rs.getString("GENDER"),
                    rs.getString("DATE_OF_BIRTH"), rs.getString("PHONE"), rs.getString("ADDRESS")});
                rows++;
            }
            if (rows == 0)
                JOptionPane.showMessageDialog(this, "Patient Not Found ....");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblPatientsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPatientsMouseClicked
        txtPatientId.setText(tblPatients.getValueAt(tblPatients.getSelectedRow(), 0).toString());
        txtFullName.setText(tblPatients.getValueAt(tblPatients.getSelectedRow(), 1).toString());
        if (tblPatients.getValueAt(tblPatients.getSelectedRow(), 2).toString().equals("Female"))
            rdoFemale.setSelected(true);
        else
            rdoMale.setSelected(true);
        txtDob.setText(tblPatients.getValueAt(tblPatients.getSelectedRow(), 3).toString());
        txtPhone.setText(tblPatients.getValueAt(tblPatients.getSelectedRow(), 4).toString());
        txtAddress.setText(tblPatients.getValueAt(tblPatients.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_tblPatientsMouseClicked

    private void txtFullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFullNameActionPerformed
    }//GEN-LAST:event_txtFullNameActionPerformed

    private void txtPatientIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPatientIdActionPerformed
    }//GEN-LAST:event_txtPatientIdActionPerformed


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PatientManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PatientManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PatientManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PatientManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PatientManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JPanel crudButtonsPanel;
    private javax.swing.JPanel dobPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.ButtonGroup genderGroup;
    private javax.swing.JPanel genderPanel;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblDob;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblGender;
    private javax.swing.JLabel lblPatientId;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JRadioButton rdoFemale;
    private javax.swing.JRadioButton rdoMale;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JPanel tableSectionPanel;
    private javax.swing.JTable tblPatients;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtDob;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPatientId;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
