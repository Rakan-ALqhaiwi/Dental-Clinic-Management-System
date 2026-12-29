package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ServicesManagement extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    String username = "admin";
    String role = "Admin";

    public ServicesManagement() {
        this("admin", "Admin");
    }

    public ServicesManagement(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblServices.getModel();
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
            rs = st.executeQuery("Select * From SERVICES ORDER BY SERVICE_ID");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("SERVICE_ID"), rs.getString("SERVICE_NAME"), rs.getString("DESCRIPTION"),
                    rs.getDouble("PRICE")});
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
        lblServiceId = new javax.swing.JLabel();
        txtServiceId = new javax.swing.JTextField();
        lblServiceName = new javax.swing.JLabel();
        txtServiceName = new javax.swing.JTextField();
        lblDescription = new javax.swing.JLabel();
        descScrollPane = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextArea();
        lblPrice = new javax.swing.JLabel();
        pricePanel = new javax.swing.JPanel();
        spnPrice = new javax.swing.JSpinner();
        lblCurrency = new javax.swing.JLabel();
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
        tblServices = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Services Management");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 570));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setBackground(new java.awt.Color(245, 245, 245));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Service Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblServiceId.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblServiceId.setText("Service ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblServiceId, gridBagConstraints);

        txtServiceId.setEditable(false);
        txtServiceId.setBackground(new java.awt.Color(221, 225, 228));
        txtServiceId.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtServiceId, gridBagConstraints);

        lblServiceName.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblServiceName.setText("Service Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblServiceName, gridBagConstraints);

        txtServiceName.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(txtServiceName, gridBagConstraints);

        lblDescription.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDescription.setText("Description:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblDescription, gridBagConstraints);

        descScrollPane.setPreferredSize(new java.awt.Dimension(460, 56));

        txtDescription.setColumns(20);
        txtDescription.setLineWrap(true);
        txtDescription.setRows(2);
        txtDescription.setWrapStyleWord(true);
        descScrollPane.setViewportView(txtDescription);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 90);
        formPanel.add(descScrollPane, gridBagConstraints);

        lblPrice.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPrice.setText("Price:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 90, 6, 16);
        formPanel.add(lblPrice, gridBagConstraints);

        pricePanel.setOpaque(false);
        pricePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        spnPrice.setModel(new javax.swing.SpinnerNumberModel(0.0d, 0.0d, null, 5.0d));
        spnPrice.setPreferredSize(new java.awt.Dimension(190, 28));
        pricePanel.add(spnPrice);

        lblCurrency.setText("JD");
        pricePanel.add(lblCurrency);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 90);
        formPanel.add(pricePanel, gridBagConstraints);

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
        gridBagConstraints.gridy = 4;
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

        tblServices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Cleaning", "Teeth cleaning", "30.0"},
                {"2", "Filling", "Tooth filling", "50.0"},
                {"3", "Extraction", "Tooth extraction", "70.0"},
                {"4", "Root Canal", "Root canal treatment", "150.0"},
                {"5", "Whitening", "Teeth whitening", "120.0"}
            },
            new String [] {
                "ID", "Service Name", "Description", "Price (JD)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblServices.setRowHeight(24);
        tblServices.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblServicesMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblServices);

        tableSectionPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(tableSectionPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name1 = txtServiceName.getText();
        String desc1 = txtDescription.getText();
        double price1 = Double.parseDouble(spnPrice.getValue().toString());

        if (name1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Service Name ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "INSERT INTO SERVICES (SERVICE_NAME, DESCRIPTION, PRICE) VALUES ('" + name1 + "', '" + desc1 + "', " + price1 + ")";
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "New Service Added to DB .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Service Not Added or Duplicated Name .... ");
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtServiceId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Service from the Table First ....");
        }
        else {
            String id1 = txtServiceId.getText();
            String name1 = txtServiceName.getText();
            String desc1 = txtDescription.getText();
            double price1 = Double.parseDouble(spnPrice.getValue().toString());

            if (name1.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Service Name ....");
            }
            else {
                String sql = "Update SERVICES set SERVICE_NAME = '" + name1 + "', DESCRIPTION = '" + desc1 + "', PRICE = " + price1 + " Where SERVICE_ID = " + id1;
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblServices.setValueAt(name1, tblServices.getSelectedRow(), 1);
                    tblServices.setValueAt(desc1, tblServices.getSelectedRow(), 2);
                    tblServices.setValueAt(price1, tblServices.getSelectedRow(), 3);
                    JOptionPane.showMessageDialog(this, "Service Updated .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Service Not Updated or Duplicated Name .... ");
                }
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtServiceId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a Service from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this Service ...");
            if (x == 0) {
                String sql = "DELETE FROM SERVICES WHERE SERVICE_ID = " + txtServiceId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblmodel.removeRow(tblServices.getSelectedRow());
                    JOptionPane.showMessageDialog(this, "Service Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete, this Service is used in an Invoice .... ");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtServiceId.setText("");
        txtServiceName.setText("");
        txtDescription.setText("");
        spnPrice.setValue(0.0);
        txtSearch.setText("");
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From SERVICES WHERE SERVICE_NAME LIKE '%" + txtSearch.getText() + "%'");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("SERVICE_ID"), rs.getString("SERVICE_NAME"), rs.getString("DESCRIPTION"),
                    rs.getDouble("PRICE")});
                rows++;
            }
            if (rows == 0)
                JOptionPane.showMessageDialog(this, "Service Not Found ....");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblServicesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblServicesMouseClicked
        txtServiceId.setText(tblServices.getValueAt(tblServices.getSelectedRow(), 0).toString());
        txtServiceName.setText(tblServices.getValueAt(tblServices.getSelectedRow(), 1).toString());
        txtDescription.setText(tblServices.getValueAt(tblServices.getSelectedRow(), 2).toString());
        double price1 = Double.parseDouble(tblServices.getValueAt(tblServices.getSelectedRow(), 3).toString());
        spnPrice.setValue(price1);
    }//GEN-LAST:event_tblServicesMouseClicked


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ServicesManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ServicesManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ServicesManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ServicesManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ServicesManagement().setVisible(true);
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
    private javax.swing.JScrollPane descScrollPane;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblCurrency;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblServiceId;
    private javax.swing.JLabel lblServiceName;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel pricePanel;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JSpinner spnPrice;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JPanel tableSectionPanel;
    private javax.swing.JTable tblServices;
    private javax.swing.JTextArea txtDescription;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtServiceId;
    private javax.swing.JTextField txtServiceName;
    // End of variables declaration//GEN-END:variables
}
