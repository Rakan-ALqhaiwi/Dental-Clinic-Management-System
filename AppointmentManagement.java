package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AppointmentManagement extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    Statement    st2;
    ResultSet    rs;
    ResultSet    rs2;
    String username = "admin";
    String role = "Admin";

    public AppointmentManagement() {
        this("admin", "Admin");
    }

    public AppointmentManagement(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblAppointments.getModel();
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
        loadCombos();
        readData();
    }

    void loadCombos() {
        cmbPatient.removeAllItems();
        cmbDoctor.removeAllItems();
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From PATIENTS");
            while (rs.next()) {
                cmbPatient.addItem(rs.getInt("PATIENT_ID") + " - " + rs.getString("FULL_NAME"));
            }
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select * From DOCTORS");
            while (rs2.next()) {
                cmbDoctor.addItem(rs2.getInt("DOCTOR_ID") + " - " + rs2.getString("FULL_NAME"));
            }
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }

    void readData() {
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select A.APPOINTMENT_ID, P.FULL_NAME, D.FULL_NAME, A.APPOINTMENT_DATE, A.APPOINTMENT_TIME, A.STATUS, A.NOTES "
                + "From APPOINTMENTS A, PATIENTS P, DOCTORS D "
                + "Where A.PATIENT_ID = P.PATIENT_ID And A.DOCTOR_ID = D.DOCTOR_ID Order By A.APPOINTMENT_DATE, A.APPOINTMENT_TIME");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getString(5), rs.getString(6), rs.getString(7)});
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
        lblAppointmentId = new javax.swing.JLabel();
        txtAppointmentId = new javax.swing.JTextField();
        lblPatient = new javax.swing.JLabel();
        cmbPatient = new javax.swing.JComboBox<>();
        lblDoctor = new javax.swing.JLabel();
        cmbDoctor = new javax.swing.JComboBox<>();
        lblDate = new javax.swing.JLabel();
        datePanel = new javax.swing.JPanel();
        txtDate = new javax.swing.JTextField();
        lblTime = new javax.swing.JLabel();
        cmbTime = new javax.swing.JComboBox<>();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblNotes = new javax.swing.JLabel();
        notesScrollPane = new javax.swing.JScrollPane();
        txtNotes = new javax.swing.JTextArea();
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
        tblAppointments = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Appointment Management");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 620));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setBackground(new java.awt.Color(245, 245, 245));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Appointment Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblAppointmentId.setText("Appointment ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 16, 6, 12);
        formPanel.add(lblAppointmentId, gridBagConstraints);

        txtAppointmentId.setEditable(false);
        txtAppointmentId.setBackground(new java.awt.Color(221, 225, 228));
        txtAppointmentId.setPreferredSize(new java.awt.Dimension(170, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 16);
        formPanel.add(txtAppointmentId, gridBagConstraints);

        lblPatient.setText("Patient:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 16, 6, 12);
        formPanel.add(lblPatient, gridBagConstraints);

        cmbPatient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Demo Patient 01", "2 - Demo Patient 02", "3 - Demo Patient 03", "4 - Demo Patient 04" }));
        cmbPatient.setPreferredSize(new java.awt.Dimension(320, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 16);
        formPanel.add(cmbPatient, gridBagConstraints);

        lblDoctor.setText("Doctor:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 16, 6, 12);
        formPanel.add(lblDoctor, gridBagConstraints);

        cmbDoctor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Dr. Demo 01", "2 - Dr. Demo 02", "3 - Dr. Demo 03", "4 - Dr. Demo 04" }));
        cmbDoctor.setPreferredSize(new java.awt.Dimension(320, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 16);
        formPanel.add(cmbDoctor, gridBagConstraints);

        lblDate.setText("Date:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 16, 6, 12);
        formPanel.add(lblDate, gridBagConstraints);

        datePanel.setOpaque(false);
        datePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        txtDate.setText("2026-11-10");
        txtDate.setPreferredSize(new java.awt.Dimension(220, 28));
        datePanel.add(txtDate);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.4;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 24);
        formPanel.add(datePanel, gridBagConstraints);

        lblTime.setText("Time:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 12);
        formPanel.add(lblTime, gridBagConstraints);

        cmbTime.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "09:00:00", "10:00:00", "11:00:00", "11:30:00", "12:00:00", "13:00:00", "14:00:00", "14:30:00", "15:00:00", "16:00:00", "17:00:00" }));
        cmbTime.setSelectedIndex(1);
        cmbTime.setPreferredSize(new java.awt.Dimension(250, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.6;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 16);
        formPanel.add(cmbTime, gridBagConstraints);

        lblStatus.setText("Status:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 16, 6, 12);
        formPanel.add(lblStatus, gridBagConstraints);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Scheduled", "Completed", "Cancelled" }));
        cmbStatus.setPreferredSize(new java.awt.Dimension(260, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 0.4;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 24);
        formPanel.add(cmbStatus, gridBagConstraints);

        lblNotes.setText("Notes:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 12);
        formPanel.add(lblNotes, gridBagConstraints);

        notesScrollPane.setPreferredSize(new java.awt.Dimension(250, 56));

        txtNotes.setColumns(20);
        txtNotes.setLineWrap(true);
        txtNotes.setRows(2);
        txtNotes.setWrapStyleWord(true);
        notesScrollPane.setViewportView(txtNotes);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 0.6;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 16);
        formPanel.add(notesScrollPane, gridBagConstraints);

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
        gridBagConstraints.gridwidth = 4;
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

        tblAppointments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Demo Patient 01", "Dr. Demo 01", "2026-11-10", "10:00:00", "Scheduled", "Routine dental checkup"},
                {"2", "Demo Patient 02", "Dr. Demo 02", "2026-11-10", "11:30:00", "Completed", "Braces adjustment"},
                {"3", "Demo Patient 03", "Dr. Demo 03", "2026-11-11", "09:00:00", "Scheduled", "Wisdom tooth consultation"},
                {"4", "Demo Patient 04", "Dr. Demo 04", "2026-11-11", "13:00:00", "Cancelled", "Reschedule requested"},
                {"5", "Demo Patient 01", "Dr. Demo 02", "2026-11-15", "14:30:00", "Scheduled", "Follow-up check"},
                {"6", "Demo Patient 02", "Dr. Demo 01", "2026-11-18", "10:00:00", "Scheduled", "Teeth cleaning"},
                {"7", "Demo Patient 03", "Dr. Demo 04", "2026-11-22", "11:30:00", "Scheduled", "Pediatric check"}
            },
            new String [] {
                "ID", "Patient Name", "Doctor Name", "Date", "Time", "Status", "Notes"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAppointments.setRowHeight(24);
        tblAppointments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAppointmentsMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblAppointments);

        tableSectionPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(tableSectionPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        if (cmbPatient.getItemCount() == 0 || cmbDoctor.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "No Patients or Doctors in the DB ....");
        }
        else {
            int patId = Integer.parseInt(cmbPatient.getSelectedItem().toString().split(" - ")[0]);
            int docId = Integer.parseInt(cmbDoctor.getSelectedItem().toString().split(" - ")[0]);
            String sql = "";
            try {
                st2 = conn.createStatement();
                rs2 = st2.executeQuery("Select * From APPOINTMENTS Where DOCTOR_ID = " + docId + " And APPOINTMENT_DATE = '" + txtDate.getText()
                        + "' And APPOINTMENT_TIME = '" + cmbTime.getSelectedItem() + "' And STATUS <> 'Cancelled'");
                if (rs2.next()) {
                    JOptionPane.showMessageDialog(this, "This Doctor is Busy at this Time ....");
                }
                else {
                    st = conn.createStatement();
                    sql = "Insert Into APPOINTMENTS (PATIENT_ID, DOCTOR_ID, APPOINTMENT_DATE, APPOINTMENT_TIME, STATUS, NOTES) Values ("
                        + patId + ", " + docId + ", '" + txtDate.getText() + "', '" + cmbTime.getSelectedItem() + "', '"
                        + cmbStatus.getSelectedItem() + "', '" + txtNotes.getText() + "')";
                    st.executeUpdate(sql);
                    readData();
                    JOptionPane.showMessageDialog(this, "New Appointment Added to DB .... ");
                }
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Appointment Not Added, Date must be YYYY-MM-DD .... ");
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtAppointmentId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an Appointment from the Table First ....");
        }
        else {
            int patId = Integer.parseInt(cmbPatient.getSelectedItem().toString().split(" - ")[0]);
            int docId = Integer.parseInt(cmbDoctor.getSelectedItem().toString().split(" - ")[0]);
            String sql = "Update APPOINTMENTS set PATIENT_ID = " + patId + ", DOCTOR_ID = " + docId
                    + ", APPOINTMENT_DATE = '" + txtDate.getText() + "', APPOINTMENT_TIME = '" + cmbTime.getSelectedItem()
                    + "', STATUS = '" + cmbStatus.getSelectedItem() + "', NOTES = '" + txtNotes.getText()
                    + "' Where APPOINTMENT_ID = " + txtAppointmentId.getText();
            try {
                st2 = conn.createStatement();
                rs2 = st2.executeQuery("Select * From APPOINTMENTS Where DOCTOR_ID = " + docId + " And APPOINTMENT_DATE = '" + txtDate.getText()
                        + "' And APPOINTMENT_TIME = '" + cmbTime.getSelectedItem() + "' And STATUS <> 'Cancelled'"
                        + " And APPOINTMENT_ID <> " + txtAppointmentId.getText());
                if (rs2.next()) {
                    JOptionPane.showMessageDialog(this, "This Doctor is Busy at this Time ....");
                }
                else {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    readData();
                    JOptionPane.showMessageDialog(this, "Appointment Updated .... ");
                }
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Appointment Not Updated, Date must be YYYY-MM-DD .... ");
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtAppointmentId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an Appointment from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this Appointment ...");
            if (x == 0) {
                String sql = "DELETE FROM APPOINTMENTS WHERE APPOINTMENT_ID = " + txtAppointmentId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    readData();
                    JOptionPane.showMessageDialog(this, "Appointment Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete, this Appointment has an Invoice ....");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtAppointmentId.setText("");
        cmbPatient.setSelectedIndex(0);
        cmbDoctor.setSelectedIndex(0);
        txtDate.setText("2026-11-10");
        cmbTime.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        txtNotes.setText("");
        txtSearch.setText("");
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select A.APPOINTMENT_ID, P.FULL_NAME, D.FULL_NAME, A.APPOINTMENT_DATE, A.APPOINTMENT_TIME, A.STATUS, A.NOTES "
                + "From APPOINTMENTS A, PATIENTS P, DOCTORS D "
                + "Where A.PATIENT_ID = P.PATIENT_ID And A.DOCTOR_ID = D.DOCTOR_ID And P.FULL_NAME LIKE '%" + txtSearch.getText() + "%' "
                + "Order By A.APPOINTMENT_DATE, A.APPOINTMENT_TIME");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getString(5), rs.getString(6), rs.getString(7)});
                rows++;
            }
            if (rows == 0)
                JOptionPane.showMessageDialog(this, "Appointment Not Found ....");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblAppointmentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAppointmentsMouseClicked
        txtAppointmentId.setText(tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 0).toString());
        String pname = tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 1).toString();
        String dname = tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 2).toString();
        for (int i = 0; i < cmbPatient.getItemCount(); i++)
            if (cmbPatient.getItemAt(i).toString().endsWith(" - " + pname))
                cmbPatient.setSelectedIndex(i);
        for (int i = 0; i < cmbDoctor.getItemCount(); i++)
            if (cmbDoctor.getItemAt(i).toString().endsWith(" - " + dname))
                cmbDoctor.setSelectedIndex(i);
        txtDate.setText(tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 3).toString());
        cmbTime.setSelectedItem(tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 4).toString());
        cmbStatus.setSelectedItem(tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 5).toString());
        if (tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 6) == null)
            txtNotes.setText("");
        else
            txtNotes.setText(tblAppointments.getValueAt(tblAppointments.getSelectedRow(), 6).toString());
    }//GEN-LAST:event_tblAppointmentsMouseClicked


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AppointmentManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AppointmentManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AppointmentManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AppointmentManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AppointmentManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbDoctor;
    private javax.swing.JComboBox<String> cmbPatient;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JComboBox<String> cmbTime;
    private javax.swing.JPanel crudButtonsPanel;
    private javax.swing.JPanel datePanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblAppointmentId;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblDoctor;
    private javax.swing.JLabel lblNotes;
    private javax.swing.JLabel lblPatient;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTime;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane notesScrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JPanel tableSectionPanel;
    private javax.swing.JTable tblAppointments;
    private javax.swing.JTextField txtAppointmentId;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextArea txtNotes;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
