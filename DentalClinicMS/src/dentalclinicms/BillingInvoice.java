package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class BillingInvoice extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    Statement    st2;
    ResultSet    rs2;
    String username = "admin";
    String role = "Admin";
    boolean loading = false;

    public BillingInvoice() {
        this("admin", "Admin");
    }

    public BillingInvoice(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblInvoiceItems.getModel();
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
        loading = true;
        cmbPatient.removeAllItems();
        cmbService.removeAllItems();
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From PATIENTS ORDER BY PATIENT_ID");
            while (rs.next())
                cmbPatient.addItem(rs.getInt("PATIENT_ID") + " - " + rs.getString("FULL_NAME"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Patients Found ...." + ex);
        }
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From SERVICES ORDER BY SERVICE_ID");
            while (rs.next())
                cmbService.addItem(rs.getInt("SERVICE_ID") + " - " + rs.getString("SERVICE_NAME") + " - " + rs.getString("PRICE"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Services Found ...." + ex);
        }
        loading = false;
    }

    void loadAppointments() {
        cmbAppointment.removeAllItems();
        if (cmbPatient.getSelectedItem() == null)
            return;
        int patientId = Integer.parseInt(cmbPatient.getSelectedItem().toString().split(" - ")[0]);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From APPOINTMENTS Where PATIENT_ID = " + patientId + " ORDER BY APPOINTMENT_ID");
            while (rs.next())
                cmbAppointment.addItem(rs.getInt("APPOINTMENT_ID") + " - " + rs.getString("APPOINTMENT_DATE") + " " + rs.getString("APPOINTMENT_TIME"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Appointments Found ...." + ex);
        }
    }

    void readData() {
        String old = cmbSavedInvoices.getSelectedItem().toString();
        loading = true;
        cmbSavedInvoices.removeAllItems();
        cmbSavedInvoices.addItem("New Invoice");
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From INVOICES ORDER BY INVOICE_ID");
            while (rs.next())
                cmbSavedInvoices.addItem(rs.getInt("INVOICE_ID") + " - Appointment " + rs.getInt("APPOINTMENT_ID") + " - " + rs.getString("TOTAL_AMOUNT"));
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Invoices Found ...." + ex);
        }
        for (int i = 0; i < cmbSavedInvoices.getItemCount(); i++)
            if (cmbSavedInvoices.getItemAt(i).toString().equals(old))
                cmbSavedInvoices.setSelectedIndex(i);
        loading = false;
        loadInvoice();
    }

    void loadInvoice() {
        String sel = cmbSavedInvoices.getSelectedItem().toString();
        if (sel.equals("New Invoice")) {
            txtInvoiceId.setText("");
            java.util.GregorianCalendar today = new java.util.GregorianCalendar();
            txtDate.setText(String.format("%04d-%02d-%02d", today.get(java.util.Calendar.YEAR),
                today.get(java.util.Calendar.MONTH) + 1, today.get(java.util.Calendar.DAY_OF_MONTH)));
            cmbStatus.setSelectedItem("Unpaid");
            spnPaidAmount.setValue(0.0);
            txtTotalAmount.setText("0.00");
            txtRemaining.setText("0.00");
            tblmodel.setRowCount(0);
            return;
        }
        int invoiceId = Integer.parseInt(sel.split(" - ")[0]);
        int appId = 0;
        loading = true;
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From INVOICES Where INVOICE_ID = " + invoiceId);
            if (rs.next()) {
                appId = rs.getInt("APPOINTMENT_ID");
                txtInvoiceId.setText(rs.getString("INVOICE_ID"));
                txtDate.setText(rs.getString("INVOICE_DATE"));
                cmbStatus.setSelectedItem(rs.getString("STATUS"));
                double total1 = rs.getDouble("TOTAL_AMOUNT");
                double paid1 = rs.getDouble("PAID_AMOUNT");
                spnPaidAmount.setValue(paid1);
                txtTotalAmount.setText(String.valueOf(total1));
                double rest1 = total1 - paid1;
                if (rest1 < 0)
                    rest1 = 0;
                txtRemaining.setText(String.valueOf(rest1));
            }
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select * From APPOINTMENTS Where APPOINTMENT_ID = " + appId);
            if (rs2.next()) {
                int patientId = rs2.getInt("PATIENT_ID");
                for (int i = 0; i < cmbPatient.getItemCount(); i++)
                    if (cmbPatient.getItemAt(i).toString().startsWith(patientId + " - "))
                        cmbPatient.setSelectedIndex(i);
            }
            loadAppointments();
            for (int i = 0; i < cmbAppointment.getItemCount(); i++)
                if (cmbAppointment.getItemAt(i).toString().startsWith(appId + " - "))
                    cmbAppointment.setSelectedIndex(i);
            tblmodel.setRowCount(0);
            st2 = conn.createStatement();
            rs2 = st2.executeQuery("Select APS.SERVICE_ID, S.SERVICE_NAME, APS.UNIT_PRICE, APS.QUANTITY From APPOINTMENT_SERVICES APS, SERVICES S Where APS.SERVICE_ID = S.SERVICE_ID And APS.APPOINTMENT_ID = " + appId);
            while (rs2.next()) {
                double price1 = rs2.getDouble("UNIT_PRICE");
                int qty1 = rs2.getInt("QUANTITY");
                tblmodel.addRow(new Object[]{rs2.getInt("SERVICE_ID") + " - " + rs2.getString("SERVICE_NAME") + " - " + price1,
                    price1, qty1, price1 * qty1});
            }
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Invoice Not Loaded .... " + ex);
        }
        loading = false;
    }

    void calculate() {
        double total = 0.0;
        for (int i = 0; i < tblmodel.getRowCount(); i++)
            total += Double.parseDouble(tblInvoiceItems.getValueAt(i, 3).toString());
        txtTotalAmount.setText(String.valueOf(total));
        double paid = Double.parseDouble(spnPaidAmount.getValue().toString());
        double rest = total - paid;
        if (rest < 0)
            rest = 0;
        txtRemaining.setText(String.valueOf(rest));
        if (rest <= 0)
            cmbStatus.setSelectedItem("Paid");
        else
            cmbStatus.setSelectedItem("Unpaid");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        topSplitPanel = new javax.swing.JPanel();
        invoiceInfoPanel = new javax.swing.JPanel();
        lblInvoiceId = new javax.swing.JLabel();
        txtInvoiceId = new javax.swing.JTextField();
        lblPatient = new javax.swing.JLabel();
        cmbPatient = new javax.swing.JComboBox<>();
        lblAppointment = new javax.swing.JLabel();
        cmbAppointment = new javax.swing.JComboBox<>();
        lblDate = new javax.swing.JLabel();
        datePanel = new javax.swing.JPanel();
        txtDate = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        addServicePanel = new javax.swing.JPanel();
        lblService = new javax.swing.JLabel();
        cmbService = new javax.swing.JComboBox<>();
        lblQuantity = new javax.swing.JLabel();
        spnQuantity = new javax.swing.JSpinner();
        itemButtonsPanel = new javax.swing.JPanel();
        btnAddToList = new javax.swing.JButton();
        btnRemoveItem = new javax.swing.JButton();
        lblSavedHint = new javax.swing.JLabel();
        cmbSavedInvoices = new javax.swing.JComboBox<>();
        bottomSplitPanel = new javax.swing.JPanel();
        itemsPanel = new javax.swing.JPanel();
        itemsScrollPane = new javax.swing.JScrollPane();
        tblInvoiceItems = new javax.swing.JTable();
        totalsPanel = new javax.swing.JPanel();
        lblTotalAmount = new javax.swing.JLabel();
        txtTotalAmount = new javax.swing.JTextField();
        lblPaidAmount = new javax.swing.JLabel();
        paidPanel = new javax.swing.JPanel();
        spnPaidAmount = new javax.swing.JSpinner();
        btnCalculate = new javax.swing.JButton();
        lblRemaining = new javax.swing.JLabel();
        txtRemaining = new javax.swing.JTextField();
        btnSaveInvoice = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Billing / Invoice");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 540));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 12));

        topSplitPanel.setOpaque(false);
        topSplitPanel.setLayout(new java.awt.GridLayout(1, 2, 14, 0));

        invoiceInfoPanel.setBackground(new java.awt.Color(245, 245, 245));
        invoiceInfoPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Invoice Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        invoiceInfoPanel.setLayout(new java.awt.GridBagLayout());

        lblInvoiceId.setText("Invoice ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 12, 5, 12);
        invoiceInfoPanel.add(lblInvoiceId, gridBagConstraints);

        txtInvoiceId.setEditable(false);
        txtInvoiceId.setBackground(new java.awt.Color(221, 225, 228));
        txtInvoiceId.setText("3");
        txtInvoiceId.setPreferredSize(new java.awt.Dimension(140, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 12);
        invoiceInfoPanel.add(txtInvoiceId, gridBagConstraints);

        lblPatient.setText("Patient:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 12, 5, 12);
        invoiceInfoPanel.add(lblPatient, gridBagConstraints);

        cmbPatient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Demo Patient 01", "2 - Demo Patient 02", "3 - Demo Patient 03", "4 - Demo Patient 04" }));
        cmbPatient.setPreferredSize(new java.awt.Dimension(250, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 12);
        cmbPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPatientActionPerformed(evt);
            }
        });
        invoiceInfoPanel.add(cmbPatient, gridBagConstraints);

        lblAppointment.setText("Appointment:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 12, 5, 12);
        invoiceInfoPanel.add(lblAppointment, gridBagConstraints);

        cmbAppointment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - 2026-11-10 10:00:00", "2 - 2026-11-15 14:30:00" }));
        cmbAppointment.setPreferredSize(new java.awt.Dimension(250, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 12);
        invoiceInfoPanel.add(cmbAppointment, gridBagConstraints);

        lblDate.setText("Date:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 12, 5, 12);
        invoiceInfoPanel.add(lblDate, gridBagConstraints);

        datePanel.setOpaque(false);
        datePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        txtDate.setText("2026-11-10");
        txtDate.setPreferredSize(new java.awt.Dimension(210, 28));
        datePanel.add(txtDate);


        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(3, 0, 3, 12);
        invoiceInfoPanel.add(datePanel, gridBagConstraints);

        lblStatus.setText("Status:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 12, 8, 12);
        invoiceInfoPanel.add(lblStatus, gridBagConstraints);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Paid", "Unpaid" }));
        cmbStatus.setPreferredSize(new java.awt.Dimension(250, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 8, 12);
        invoiceInfoPanel.add(cmbStatus, gridBagConstraints);

        topSplitPanel.add(invoiceInfoPanel);

        addServicePanel.setBackground(new java.awt.Color(245, 245, 245));
        addServicePanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add Service to Invoice", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        addServicePanel.setLayout(new java.awt.GridBagLayout());

        lblService.setText("Service:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 16, 8, 16);
        addServicePanel.add(lblService, gridBagConstraints);

        cmbService.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Cleaning - 30.0", "2 - Filling - 50.0", "3 - Extraction - 70.0", "4 - Root Canal - 150.0", "5 - Whitening - 120.0" }));
        cmbService.setPreferredSize(new java.awt.Dimension(260, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 16);
        addServicePanel.add(cmbService, gridBagConstraints);

        lblQuantity.setText("Quantity:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 16, 8, 16);
        addServicePanel.add(lblQuantity, gridBagConstraints);

        spnQuantity.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        spnQuantity.setPreferredSize(new java.awt.Dimension(100, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 16);
        addServicePanel.add(spnQuantity, gridBagConstraints);

        itemButtonsPanel.setOpaque(false);
        itemButtonsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 2));

        btnAddToList.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/add_green.png"))); // NOI18N
        btnAddToList.setText("Add to List");
        btnAddToList.setIconTextGap(8);
        btnAddToList.setPreferredSize(new java.awt.Dimension(160, 34));
        btnAddToList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToListActionPerformed(evt);
            }
        });
        itemButtonsPanel.add(btnAddToList);

        btnRemoveItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/delete_red.png"))); // NOI18N
        btnRemoveItem.setText("Remove Item");
        btnRemoveItem.setIconTextGap(8);
        btnRemoveItem.setPreferredSize(new java.awt.Dimension(160, 34));
        btnRemoveItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveItemActionPerformed(evt);
            }
        });
        itemButtonsPanel.add(btnRemoveItem);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 0, 8, 0);
        addServicePanel.add(itemButtonsPanel, gridBagConstraints);

        lblSavedHint.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblSavedHint.setForeground(new java.awt.Color(102, 102, 102));
        lblSavedHint.setText("Load Saved Invoice:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 16, 8, 8);
        addServicePanel.add(lblSavedHint, gridBagConstraints);

        cmbSavedInvoices.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "New Invoice", "1 - Appointment 1 - 130.0", "2 - Appointment 2 - 30.0" }));
        cmbSavedInvoices.setPreferredSize(new java.awt.Dimension(220, 26));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 8, 16);
        cmbSavedInvoices.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSavedInvoicesActionPerformed(evt);
            }
        });
        addServicePanel.add(cmbSavedInvoices, gridBagConstraints);

        topSplitPanel.add(addServicePanel);

        mainPanel.add(topSplitPanel, java.awt.BorderLayout.NORTH);

        bottomSplitPanel.setOpaque(false);
        bottomSplitPanel.setLayout(new java.awt.BorderLayout(16, 0));

        itemsPanel.setBackground(new java.awt.Color(245, 245, 245));
        itemsPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Invoice Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        itemsPanel.setLayout(new java.awt.BorderLayout());

        tblInvoiceItems.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1 - Cleaning - 30.0", "30.0", "1", "30.0"},
                {"2 - Filling - 50.0", "50.0", "2", "100.0"}
            },
            new String [] {
                "Service Name", "Price (JD)", "Quantity", "Total (JD)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblInvoiceItems.setRowHeight(24);
        itemsScrollPane.setViewportView(tblInvoiceItems);

        itemsPanel.add(itemsScrollPane, java.awt.BorderLayout.CENTER);

        bottomSplitPanel.add(itemsPanel, java.awt.BorderLayout.CENTER);

        totalsPanel.setOpaque(false);
        totalsPanel.setPreferredSize(new java.awt.Dimension(360, 240));
        totalsPanel.setLayout(new java.awt.GridBagLayout());

        lblTotalAmount.setText("Total Amount (JD):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 8, 8, 12);
        totalsPanel.add(lblTotalAmount, gridBagConstraints);

        txtTotalAmount.setEditable(false);
        txtTotalAmount.setBackground(new java.awt.Color(221, 225, 228));
        txtTotalAmount.setText("130.0");
        txtTotalAmount.setPreferredSize(new java.awt.Dimension(170, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 8);
        totalsPanel.add(txtTotalAmount, gridBagConstraints);

        lblPaidAmount.setText("Paid Amount (JD):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 8, 8, 12);
        totalsPanel.add(lblPaidAmount, gridBagConstraints);

        paidPanel.setOpaque(false);
        paidPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));

        spnPaidAmount.setModel(new javax.swing.SpinnerNumberModel(0.0d, 0.0d, null, 10.0d));
        spnPaidAmount.setPreferredSize(new java.awt.Dimension(110, 28));
        paidPanel.add(spnPaidAmount);

        btnCalculate.setText("Calculate");
        btnCalculate.setIconTextGap(8);
        btnCalculate.setPreferredSize(new java.awt.Dimension(110, 28));
        btnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculateActionPerformed(evt);
            }
        });
        paidPanel.add(btnCalculate);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 8);
        totalsPanel.add(paidPanel, gridBagConstraints);

        lblRemaining.setText("Remaining (JD):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 8, 8, 12);
        totalsPanel.add(lblRemaining, gridBagConstraints);

        txtRemaining.setEditable(false);
        txtRemaining.setBackground(new java.awt.Color(221, 225, 228));
        txtRemaining.setText("0.00");
        txtRemaining.setPreferredSize(new java.awt.Dimension(170, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 8);
        totalsPanel.add(txtRemaining, gridBagConstraints);

        btnSaveInvoice.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSaveInvoice.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/save_green.png"))); // NOI18N
        btnSaveInvoice.setText("Save Invoice");
        btnSaveInvoice.setIconTextGap(8);
        btnSaveInvoice.setPreferredSize(new java.awt.Dimension(180, 36));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(16, 0, 8, 0);
        btnSaveInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveInvoiceActionPerformed(evt);
            }
        });
        totalsPanel.add(btnSaveInvoice, gridBagConstraints);

        bottomSplitPanel.add(totalsPanel, java.awt.BorderLayout.EAST);

        mainPanel.add(bottomSplitPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPatientActionPerformed
        if (loading)
            return;
        loadAppointments();
    }//GEN-LAST:event_cmbPatientActionPerformed

    private void cmbSavedInvoicesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSavedInvoicesActionPerformed
        if (loading)
            return;
        loadInvoice();
    }//GEN-LAST:event_cmbSavedInvoicesActionPerformed

    private void btnAddToListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToListActionPerformed
        if (cmbService.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No Service to Add ....");
            return;
        }
        String serviceText = cmbService.getSelectedItem().toString();
        double price = Double.parseDouble(serviceText.split(" - ")[2]);
        int qty = Integer.parseInt(spnQuantity.getValue().toString());
        int found = -1;
        for (int i = 0; i < tblmodel.getRowCount(); i++)
            if (tblInvoiceItems.getValueAt(i, 0).toString().equals(serviceText))
                found = i;
        if (found >= 0) {
            int newQty = Integer.parseInt(tblInvoiceItems.getValueAt(found, 2).toString()) + qty;
            tblmodel.setValueAt(newQty, found, 2);
            tblmodel.setValueAt(price * newQty, found, 3);
        }
        else
            tblmodel.addRow(new Object[]{serviceText, price, qty, price * qty});
        calculate();
    }//GEN-LAST:event_btnAddToListActionPerformed

    private void btnRemoveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveItemActionPerformed
        if (tblInvoiceItems.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Select an Item from the List First ....");
            return;
        }
        tblmodel.removeRow(tblInvoiceItems.getSelectedRow());
        calculate();
    }//GEN-LAST:event_btnRemoveItemActionPerformed

    private void btnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateActionPerformed
        calculate();
    }//GEN-LAST:event_btnCalculateActionPerformed

    private void btnSaveInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveInvoiceActionPerformed
        if (cmbPatient.getSelectedItem() == null || cmbAppointment.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select a Patient and an Appointment ....");
        }
        else if (txtDate.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the Invoice Date as YYYY-MM-DD ....");
        }
        else if (tblmodel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Add at least one Service to the Invoice ....");
        }
        else {
            int appId = Integer.parseInt(cmbAppointment.getSelectedItem().toString().split(" - ")[0]);
            double total = Double.parseDouble(txtTotalAmount.getText());
            double paid = Double.parseDouble(spnPaidAmount.getValue().toString());
            String status = cmbStatus.getSelectedItem().toString();
            try {
                st = conn.createStatement();
                st.executeUpdate("DELETE FROM APPOINTMENT_SERVICES WHERE APPOINTMENT_ID = " + appId);
                for (int i = 0; i < tblmodel.getRowCount(); i++) {
                    int sid = Integer.parseInt(tblInvoiceItems.getValueAt(i, 0).toString().split(" - ")[0]);
                    int qty = Integer.parseInt(tblInvoiceItems.getValueAt(i, 2).toString());
                    double price = Double.parseDouble(tblInvoiceItems.getValueAt(i, 1).toString());
                    st.executeUpdate("INSERT INTO APPOINTMENT_SERVICES (APPOINTMENT_ID, SERVICE_ID, QUANTITY, UNIT_PRICE) VALUES ("
                        + appId + ", " + sid + ", " + qty + ", " + price + ")");
                }
                if (txtInvoiceId.getText().isEmpty()) {
                    st.executeUpdate("INSERT INTO INVOICES (APPOINTMENT_ID, INVOICE_DATE, TOTAL_AMOUNT, PAID_AMOUNT, STATUS) VALUES ("
                        + appId + ", '" + txtDate.getText() + "', " + total + ", " + paid + ", '" + status + "')");
                }
                else {
                    st.executeUpdate("Update INVOICES set APPOINTMENT_ID = " + appId + ", INVOICE_DATE = '" + txtDate.getText()
                        + "', TOTAL_AMOUNT = " + total + ", PAID_AMOUNT = " + paid + ", STATUS = '" + status
                        + "' Where INVOICE_ID = " + txtInvoiceId.getText());
                }
                JOptionPane.showMessageDialog(this, "Invoice Saved .... ");
                readData();
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Invoice Not Saved, this Appointment may already have an Invoice .... " + ex);
            }
        }
    }//GEN-LAST:event_btnSaveInvoiceActionPerformed


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BillingInvoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BillingInvoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BillingInvoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BillingInvoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BillingInvoice().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addServicePanel;
    private javax.swing.JPanel bottomSplitPanel;
    private javax.swing.JButton btnAddToList;
    private javax.swing.JButton btnCalculate;
    private javax.swing.JButton btnRemoveItem;
    private javax.swing.JButton btnSaveInvoice;
    private javax.swing.JComboBox<String> cmbAppointment;
    private javax.swing.JComboBox<String> cmbPatient;
    private javax.swing.JComboBox<String> cmbSavedInvoices;
    private javax.swing.JComboBox<String> cmbService;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JPanel datePanel;
    private javax.swing.JPanel invoiceInfoPanel;
    private javax.swing.JPanel itemButtonsPanel;
    private javax.swing.JPanel itemsPanel;
    private javax.swing.JScrollPane itemsScrollPane;
    private javax.swing.JLabel lblAppointment;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblInvoiceId;
    private javax.swing.JLabel lblPaidAmount;
    private javax.swing.JLabel lblPatient;
    private javax.swing.JLabel lblQuantity;
    private javax.swing.JLabel lblRemaining;
    private javax.swing.JLabel lblSavedHint;
    private javax.swing.JLabel lblService;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTotalAmount;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel paidPanel;
    private javax.swing.JSpinner spnPaidAmount;
    private javax.swing.JSpinner spnQuantity;
    private javax.swing.JTable tblInvoiceItems;
    private javax.swing.JPanel topSplitPanel;
    private javax.swing.JPanel totalsPanel;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtInvoiceId;
    private javax.swing.JTextField txtRemaining;
    private javax.swing.JTextField txtTotalAmount;
    // End of variables declaration//GEN-END:variables
}
