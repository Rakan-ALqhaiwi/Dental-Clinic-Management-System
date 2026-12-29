package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AppointmentCalendar extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    Statement    st2;
    ResultSet    rs2;
    String username = "admin";
    String role = "Admin";
    int calYear = 2026;
    int calMonth = 10;
    String[] monthNames = {"January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"};

    public AppointmentCalendar() {
        this("admin", "Admin");
    }

    public AppointmentCalendar(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblDayAppointments.getModel();
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
        loadCombos();
        calYear = Integer.parseInt(txtDate.getText().substring(0, 4));
        calMonth = Integer.parseInt(txtDate.getText().substring(5, 7)) - 1;
        readData();
    }

    void loadCombos() {
        cmbPatient.removeAllItems();
        cmbDoctor.removeAllItems();
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select PATIENT_ID, FULL_NAME From PATIENTS Order By FULL_NAME");
            while (rs.next())
                cmbPatient.addItem(rs.getInt("PATIENT_ID") + " - " + rs.getString("FULL_NAME"));
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select DOCTOR_ID, FULL_NAME From DOCTORS Order By FULL_NAME");
            while (rs2.next())
                cmbDoctor.addItem(rs2.getInt("DOCTOR_ID") + " - " + rs2.getString("FULL_NAME"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Patient or Doctor Data Found ...." + ex);
        }
    }

    void readData() {
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select A.APPOINTMENT_ID, P.FULL_NAME, D.FULL_NAME, A.APPOINTMENT_TIME, A.STATUS, A.NOTES "
                + "From APPOINTMENTS A, PATIENTS P, DOCTORS D "
                + "Where A.PATIENT_ID = P.PATIENT_ID And A.DOCTOR_ID = D.DOCTOR_ID And A.APPOINTMENT_DATE = '" + txtDate.getText() + "' "
                + "Order By A.APPOINTMENT_TIME");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("APPOINTMENT_ID"), rs.getString("APPOINTMENT_TIME"),
                    rs.getString(2), rs.getString(3), rs.getString("STATUS"), rs.getString("NOTES")});
                rows++;
            }
            lblSelectedDate.setText("Appointments on " + txtDate.getText());
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
        drawCalendar();
    }

    void drawCalendar() {
        lblMonthYear.setText(monthNames[calMonth] + " " + calYear);
        calendarGridPanel.removeAll();
        String[] week = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
        for (String w : week) {
            javax.swing.JLabel head = new javax.swing.JLabel(w, javax.swing.SwingConstants.CENTER);
            head.setFont(new java.awt.Font("Segoe UI", 1, 11));
            calendarGridPanel.add(head);
        }
        java.util.List<String> busy = busyDays();
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.set(calYear, calMonth, 1);
        int blanks = c.get(java.util.Calendar.DAY_OF_WEEK) - 1;
        int lastDay = c.getActualMaximum(java.util.Calendar.DAY_OF_MONTH);
        for (int cell = 0; cell < 42; cell++) {
            int day = cell - blanks + 1;
            if (day < 1 || day > lastDay) {
                calendarGridPanel.add(new javax.swing.JLabel(" "));
                continue;
            }
            String date1 = String.format("%04d-%02d-%02d", calYear, calMonth + 1, day);
            javax.swing.JButton btn = new javax.swing.JButton(String.valueOf(day));
            btn.setFont(new java.awt.Font("Segoe UI", 0, 12));
            btn.setMargin(new java.awt.Insets(0, 0, 0, 0));
            btn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(222, 227, 232)));
            btn.setFocusPainted(false);
            if (date1.equals(txtDate.getText()))
                btn.setBackground(new java.awt.Color(11, 83, 148));
            else if (busy.contains(date1))
                btn.setBackground(new java.awt.Color(198, 224, 245));
            btn.setForeground(date1.equals(txtDate.getText()) ? java.awt.Color.WHITE : java.awt.Color.BLACK);
            btn.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    txtDate.setText(date1);
                    readData();
                }
            });
            calendarGridPanel.add(btn);
        }
        calendarGridPanel.revalidate();
        calendarGridPanel.repaint();
    }

    java.util.List<String> busyDays() {
        java.util.List<String> list = new java.util.ArrayList<>();
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.set(calYear, calMonth, 1);
        int lastDay = c.getActualMaximum(java.util.Calendar.DAY_OF_MONTH);
        try {
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select Distinct APPOINTMENT_DATE From APPOINTMENTS Where APPOINTMENT_DATE Between '"
                + String.format("%04d-%02d-01", calYear, calMonth + 1) + "' And '"
                + String.format("%04d-%02d-%02d", calYear, calMonth + 1, lastDay) + "'");
            while (rs2.next())
                list.add(rs2.getString(1));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
        return list;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        calendarOuterPanel = new javax.swing.JPanel();
        calendarCardPanel = new javax.swing.JPanel();
        datePickPanel = new javax.swing.JPanel();
        btnPrevMonth = new javax.swing.JButton();
        lblMonthYear = new javax.swing.JLabel();
        btnNextMonth = new javax.swing.JButton();
        lblDate = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        btnShow = new javax.swing.JButton();
        calendarGridPanel = new javax.swing.JPanel();
        calendarLegendPanel = new javax.swing.JPanel();
        lblSelectedDate = new javax.swing.JLabel();
        dayAppointmentsPanel = new javax.swing.JPanel();
        dayFormPanel = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblTime = new javax.swing.JLabel();
        cmbTime = new javax.swing.JComboBox<>();
        lblPatient = new javax.swing.JLabel();
        cmbPatient = new javax.swing.JComboBox<>();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblDoctor = new javax.swing.JLabel();
        cmbDoctor = new javax.swing.JComboBox<>();
        lblNotes = new javax.swing.JLabel();
        txtNotes = new javax.swing.JTextField();
        crudButtonsPanel = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        tblDayAppointments = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Appointment Calendar");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 14, 14));
        mainPanel.setPreferredSize(new java.awt.Dimension(1080, 540));
        mainPanel.setLayout(new java.awt.BorderLayout(14, 0));

        calendarOuterPanel.setBackground(new java.awt.Color(245, 245, 245));
        calendarOuterPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Appointment Calendar", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        calendarOuterPanel.setPreferredSize(new java.awt.Dimension(410, 510));
        calendarOuterPanel.setLayout(new java.awt.BorderLayout(0, 8));

        calendarCardPanel.setBackground(new java.awt.Color(255, 255, 255));
        calendarCardPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 216, 220)), javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        calendarCardPanel.setLayout(new java.awt.BorderLayout(0, 8));

        datePickPanel.setOpaque(false);
        datePickPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 8, 6));

        btnPrevMonth.setText("Prev");
        btnPrevMonth.setPreferredSize(new java.awt.Dimension(64, 28));
        btnPrevMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevMonthActionPerformed(evt);
            }
        });
        datePickPanel.add(btnPrevMonth);

        lblMonthYear.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblMonthYear.setForeground(new java.awt.Color(11, 83, 148));
        lblMonthYear.setText("November 2026");
        datePickPanel.add(lblMonthYear);

        btnNextMonth.setText("Next");
        btnNextMonth.setPreferredSize(new java.awt.Dimension(64, 28));
        btnNextMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextMonthActionPerformed(evt);
            }
        });
        datePickPanel.add(btnNextMonth);

        lblDate.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDate.setText("Date:");
        calendarLegendPanel.add(lblDate);

        txtDate.setText("2026-11-10");
        txtDate.setPreferredSize(new java.awt.Dimension(95, 28));
        calendarLegendPanel.add(txtDate);

        btnShow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/search_blue.png"))); // NOI18N
        btnShow.setText("Show");
        btnShow.setIconTextGap(8);
        btnShow.setPreferredSize(new java.awt.Dimension(90, 28));
        btnShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowActionPerformed(evt);
            }
        });
        calendarLegendPanel.add(btnShow);

        calendarCardPanel.add(datePickPanel, java.awt.BorderLayout.NORTH);

        calendarGridPanel.setOpaque(false);
        calendarGridPanel.setLayout(new java.awt.GridLayout(7, 7));

        calendarCardPanel.add(calendarGridPanel, java.awt.BorderLayout.CENTER);

        calendarLegendPanel.setOpaque(false);
        calendarLegendPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 4));

        lblSelectedDate.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblSelectedDate.setForeground(new java.awt.Color(11, 83, 148));
        lblSelectedDate.setText("Appointments on 2026-11-10");
        calendarLegendPanel.add(lblSelectedDate);

        calendarCardPanel.add(calendarLegendPanel, java.awt.BorderLayout.SOUTH);

        calendarOuterPanel.add(calendarCardPanel, java.awt.BorderLayout.CENTER);

        mainPanel.add(calendarOuterPanel, java.awt.BorderLayout.WEST);

        dayAppointmentsPanel.setBackground(new java.awt.Color(245, 245, 245));
        dayAppointmentsPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Day Appointments", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        dayAppointmentsPanel.setLayout(new java.awt.BorderLayout(0, 10));

        dayFormPanel.setOpaque(false);
        dayFormPanel.setLayout(new java.awt.GridBagLayout());

        lblId.setText("ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 10);
        dayFormPanel.add(lblId, gridBagConstraints);

        txtId.setEditable(false);
        txtId.setBackground(new java.awt.Color(221, 225, 228));
        txtId.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 16);
        dayFormPanel.add(txtId, gridBagConstraints);

        lblTime.setText("Time:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 10);
        dayFormPanel.add(lblTime, gridBagConstraints);

        cmbTime.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "09:00:00", "10:00:00", "11:00:00", "11:30:00", "12:00:00", "13:00:00", "14:00:00", "14:30:00", "15:00:00", "16:00:00", "17:00:00" }));
        cmbTime.setSelectedIndex(1);
        cmbTime.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 10);
        dayFormPanel.add(cmbTime, gridBagConstraints);

        lblPatient.setText("Patient:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 10);
        dayFormPanel.add(lblPatient, gridBagConstraints);

        cmbPatient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Demo Patient 01", "2 - Demo Patient 02", "3 - Demo Patient 03", "4 - Demo Patient 04" }));
        cmbPatient.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 16);
        dayFormPanel.add(cmbPatient, gridBagConstraints);

        lblStatus.setText("Status:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 8, 5, 10);
        dayFormPanel.add(lblStatus, gridBagConstraints);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Scheduled", "Completed", "Cancelled" }));
        cmbStatus.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 10);
        dayFormPanel.add(cmbStatus, gridBagConstraints);

        lblDoctor.setText("Doctor:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 10);
        dayFormPanel.add(lblDoctor, gridBagConstraints);

        cmbDoctor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Dr. Demo 01", "2 - Dr. Demo 02", "3 - Dr. Demo 03", "4 - Dr. Demo 04" }));
        cmbDoctor.setPreferredSize(new java.awt.Dimension(320, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 10);
        dayFormPanel.add(cmbDoctor, gridBagConstraints);

        lblNotes.setText("Notes:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 10);
        dayFormPanel.add(lblNotes, gridBagConstraints);

        txtNotes.setPreferredSize(new java.awt.Dimension(320, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 10);
        dayFormPanel.add(txtNotes, gridBagConstraints);

        crudButtonsPanel.setOpaque(false);
        crudButtonsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        btnAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/add_green.png"))); // NOI18N
        btnAdd.setText("Add");
        btnAdd.setIconTextGap(8);
        btnAdd.setPreferredSize(new java.awt.Dimension(100, 30));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnAdd);

        btnUpdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/edit_orange.png"))); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.setIconTextGap(8);
        btnUpdate.setPreferredSize(new java.awt.Dimension(100, 30));
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnUpdate);

        btnDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/delete_red.png"))); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.setIconTextGap(8);
        btnDelete.setPreferredSize(new java.awt.Dimension(100, 30));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnDelete);

        btnClear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/erase_red.png"))); // NOI18N
        btnClear.setText("Clear");
        btnClear.setIconTextGap(8);
        btnClear.setPreferredSize(new java.awt.Dimension(100, 30));
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        crudButtonsPanel.add(btnClear);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 4, 0);
        dayFormPanel.add(crudButtonsPanel, gridBagConstraints);

        dayAppointmentsPanel.add(dayFormPanel, java.awt.BorderLayout.NORTH);

        tblDayAppointments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "10:00:00", "Demo Patient 01", "Dr. Demo 01", "Scheduled", "Routine dental checkup"},
                {"2", "11:30:00", "Demo Patient 02", "Dr. Demo 02", "Completed", "Braces adjustment"}
            },
            new String [] {
                "ID", "Time", "Patient Name", "Doctor Name", "Status", "Notes"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDayAppointments.setRowHeight(24);
        tblDayAppointments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDayAppointmentsMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblDayAppointments);

        dayAppointmentsPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(dayAppointmentsPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowActionPerformed
        if (txtDate.getText().length() == 10) {
            calYear = Integer.parseInt(txtDate.getText().substring(0, 4));
            calMonth = Integer.parseInt(txtDate.getText().substring(5, 7)) - 1;
        }
        readData();
    }//GEN-LAST:event_btnShowActionPerformed

    private void btnPrevMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevMonthActionPerformed
        calMonth--;
        if (calMonth < 0) {
            calMonth = 11;
            calYear--;
        }
        drawCalendar();
    }//GEN-LAST:event_btnPrevMonthActionPerformed

    private void btnNextMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextMonthActionPerformed
        calMonth++;
        if (calMonth > 11) {
            calMonth = 0;
            calYear++;
        }
        drawCalendar();
    }//GEN-LAST:event_btnNextMonthActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        int pid = Integer.parseInt(cmbPatient.getSelectedItem().toString().split(" - ")[0]);
        int did = Integer.parseInt(cmbDoctor.getSelectedItem().toString().split(" - ")[0]);
        String date1 = txtDate.getText();
        String time1 = cmbTime.getSelectedItem().toString();
        String status1 = cmbStatus.getSelectedItem().toString();
        String notes1 = txtNotes.getText();
        int busy = 0;
        try {
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select Count(*) As C From APPOINTMENTS Where DOCTOR_ID = " + did
                + " And APPOINTMENT_DATE = '" + date1 + "' And APPOINTMENT_TIME = '" + time1 + "'");
            if (rs2.next())
                busy = rs2.getInt("C");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
        if (busy > 0) {
            JOptionPane.showMessageDialog(this, "This Doctor Have Another Appointment at this Date and Time ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "INSERT INTO APPOINTMENTS (PATIENT_ID, DOCTOR_ID, APPOINTMENT_DATE, APPOINTMENT_TIME, STATUS, NOTES) "
                    + "VALUES (" + pid + ", " + did + ", '" + date1 + "', '" + time1 + "', '" + status1 + "', '" + notes1 + "')";
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "New Appointment Added to DB .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Appointment Not Added, Date must be YYYY-MM-DD .... ");
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an Appointment from the Table First ....");
        }
        else {
            int pid = Integer.parseInt(cmbPatient.getSelectedItem().toString().split(" - ")[0]);
            int did = Integer.parseInt(cmbDoctor.getSelectedItem().toString().split(" - ")[0]);
            String time1 = cmbTime.getSelectedItem().toString();
            String status1 = cmbStatus.getSelectedItem().toString();
            String notes1 = txtNotes.getText();
            String sql = "Update APPOINTMENTS set PATIENT_ID = " + pid + ", DOCTOR_ID = " + did
                + ", APPOINTMENT_DATE = '" + txtDate.getText() + "', APPOINTMENT_TIME = '" + time1
                + "', STATUS = '" + status1 + "', NOTES = '" + notes1 + "' Where APPOINTMENT_ID = " + txtId.getText();
            try {
                st = conn.createStatement();
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "Appointment Updated .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Appointment Not Updated .... " + ex);
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an Appointment from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this Appointment ...");
            if (x == 0) {
                String sql = "DELETE FROM APPOINTMENTS WHERE APPOINTMENT_ID = " + txtId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    readData();
                    JOptionPane.showMessageDialog(this, "Appointment Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete, this Appointment has an Invoice .... ");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtId.setText("");
        txtNotes.setText("");
        cmbPatient.setSelectedIndex(0);
        cmbDoctor.setSelectedIndex(0);
        cmbTime.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblDayAppointmentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDayAppointmentsMouseClicked
        txtId.setText(tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 0).toString());
        String pname = tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 2).toString();
        String dname = tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 3).toString();
        for (int i = 0; i < cmbPatient.getItemCount(); i++)
            if (cmbPatient.getItemAt(i).toString().endsWith(" - " + pname))
                cmbPatient.setSelectedIndex(i);
        for (int i = 0; i < cmbDoctor.getItemCount(); i++)
            if (cmbDoctor.getItemAt(i).toString().endsWith(" - " + dname))
                cmbDoctor.setSelectedIndex(i);
        cmbTime.setSelectedItem(tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 1).toString());
        cmbStatus.setSelectedItem(tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 4).toString());
        txtNotes.setText(tblDayAppointments.getValueAt(tblDayAppointments.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_tblDayAppointmentsMouseClicked


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AppointmentCalendar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AppointmentCalendar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AppointmentCalendar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AppointmentCalendar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AppointmentCalendar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnNextMonth;
    private javax.swing.JButton btnPrevMonth;
    private javax.swing.JButton btnShow;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JPanel calendarCardPanel;
    private javax.swing.JPanel calendarGridPanel;
    private javax.swing.JPanel calendarLegendPanel;
    private javax.swing.JPanel calendarOuterPanel;
    private javax.swing.JComboBox<String> cmbDoctor;
    private javax.swing.JComboBox<String> cmbPatient;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JComboBox<String> cmbTime;
    private javax.swing.JPanel crudButtonsPanel;
    private javax.swing.JPanel datePickPanel;
    private javax.swing.JPanel dayAppointmentsPanel;
    private javax.swing.JPanel dayFormPanel;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblDoctor;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblMonthYear;
    private javax.swing.JLabel lblNotes;
    private javax.swing.JLabel lblPatient;
    private javax.swing.JLabel lblSelectedDate;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTime;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JTable tblDayAppointments;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNotes;
    // End of variables declaration//GEN-END:variables
}
