package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class UserManagement extends javax.swing.JFrame {

    DefaultTableModel  tblmodel = new DefaultTableModel();
    Connection   conn;
    Statement    st;
    ResultSet    rs;
    String username = "admin";
    String role = "Admin";

    public UserManagement() {
        this("admin", "Admin");
    }

    public UserManagement(String username, String role) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.username = username;
        this.role = role;
        setJMenuBar(new ClinicMenu(this, username, role));
        tblmodel = (DefaultTableModel) tblUsers.getModel();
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
            rs = st.executeQuery("Select * From USERS ORDER BY USER_ID");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("USER_ID"), rs.getString("USERNAME"), rs.getString("PASSWORD_HASH"),
                    rs.getString("ROLE")});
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
        lblUserId = new javax.swing.JLabel();
        txtUserId = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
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
        tblUsers = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("User Management - Admin Only");

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        mainPanel.setPreferredSize(new java.awt.Dimension(900, 530));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 10));

        formPanel.setBackground(new java.awt.Color(245, 245, 245));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "User Account Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(11, 83, 148))); // NOI18N
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblUserId.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblUserId.setText("User ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 100, 6, 16);
        formPanel.add(lblUserId, gridBagConstraints);

        txtUserId.setEditable(false);
        txtUserId.setBackground(new java.awt.Color(221, 225, 228));
        txtUserId.setPreferredSize(new java.awt.Dimension(190, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 100);
        formPanel.add(txtUserId, gridBagConstraints);

        lblUsername.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblUsername.setText("Username:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 100, 6, 16);
        formPanel.add(lblUsername, gridBagConstraints);

        txtUsername.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 100);
        formPanel.add(txtUsername, gridBagConstraints);

        lblPassword.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPassword.setText("Password:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 100, 6, 16);
        formPanel.add(lblPassword, gridBagConstraints);

        txtPassword.setPreferredSize(new java.awt.Dimension(460, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 100);
        formPanel.add(txtPassword, gridBagConstraints);

        lblRole.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblRole.setText("Role:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 100, 6, 16);
        formPanel.add(lblRole, gridBagConstraints);

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Receptionist", "Admin" }));
        cmbRole.setPreferredSize(new java.awt.Dimension(240, 28));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 6, 100);
        formPanel.add(cmbRole, gridBagConstraints);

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

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "admin", "", "Admin"},
                {"2", "reception", "", "Receptionist"}
            },
            new String [] {
                "ID", "Username", "Password", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsers.setRowHeight(24);
        tblUsers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsersMouseClicked(evt);
            }
        });
        tableScrollPane.setViewportView(tblUsers);

        tableSectionPanel.add(tableScrollPane, java.awt.BorderLayout.CENTER);

        mainPanel.add(tableSectionPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String user1 = txtUsername.getText();
        String pass1 = txtPassword.getText();
        String role1 = cmbRole.getSelectedItem().toString();

        if (user1.isEmpty() || pass1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Username and Password ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "INSERT INTO USERS (USERNAME, PASSWORD_HASH, ROLE) VALUES ('" + user1 + "', '" + pass1 + "', '" + role1 + "')";
                st.executeUpdate(sql);
                readData();
                JOptionPane.showMessageDialog(this, "New User Added to DB .... ");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "User Not Added or Duplicated Username .... ");
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtUserId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a User from the Table First ....");
        }
        else {
            String id1 = txtUserId.getText();
            String user1 = txtUsername.getText();
            String pass1 = txtPassword.getText();
            String role1 = cmbRole.getSelectedItem().toString();

            if (user1.isEmpty() || pass1.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Enter Username and Password ....");
            }
            else {
                String sql = "Update USERS set USERNAME = '" + user1 + "', PASSWORD_HASH = '" + pass1 + "', ROLE = '" + role1 + "' Where USER_ID = " + id1;
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblUsers.setValueAt(user1, tblUsers.getSelectedRow(), 1);
                    tblUsers.setValueAt(pass1, tblUsers.getSelectedRow(), 2);
                    tblUsers.setValueAt(role1, tblUsers.getSelectedRow(), 3);
                    JOptionPane.showMessageDialog(this, "User Updated .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "User Not Updated or Duplicated Username .... ");
                }
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtUserId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a User from the Table First ....");
        }
        else {
            int x = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete this User ...");
            if (x == 0) {
                String sql = "DELETE FROM USERS WHERE USER_ID = " + txtUserId.getText();
                try {
                    st = conn.createStatement();
                    st.executeUpdate(sql);
                    tblmodel.removeRow(tblUsers.getSelectedRow());
                    JOptionPane.showMessageDialog(this, "User Deleted .... ");
                }
                catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Can not Delete this User .... ");
                }
            }
            else
                JOptionPane.showMessageDialog(this, "Delete Cancelled .... ");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtUserId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        cmbRole.setSelectedIndex(0);
        txtSearch.setText("");
        readData();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        tblmodel.setRowCount(0);
        try {
            st = conn.createStatement();
            rs = st.executeQuery("Select * From USERS WHERE USERNAME LIKE '%" + txtSearch.getText() + "%'");
            int rows = 0;
            while (rs.next()) {
                tblmodel.insertRow(rows, new Object[]{rs.getInt("USER_ID"), rs.getString("USERNAME"), rs.getString("PASSWORD_HASH"),
                    rs.getString("ROLE")});
                rows++;
            }
            if (rows == 0)
                JOptionPane.showMessageDialog(this, "User Not Found ....");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void tblUsersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsersMouseClicked
        txtUserId.setText(tblUsers.getValueAt(tblUsers.getSelectedRow(), 0).toString());
        txtUsername.setText(tblUsers.getValueAt(tblUsers.getSelectedRow(), 1).toString());
        txtPassword.setText(tblUsers.getValueAt(tblUsers.getSelectedRow(), 2).toString());
        cmbRole.setSelectedItem(tblUsers.getValueAt(tblUsers.getSelectedRow(), 3).toString());
    }//GEN-LAST:event_tblUsersMouseClicked


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(UserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UserManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JPanel crudButtonsPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblUserId;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JPanel tableSectionPanel;
    private javax.swing.JTable tblUsers;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtUserId;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
