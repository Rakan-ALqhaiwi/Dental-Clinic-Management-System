package dentalclinicms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class SignIn extends javax.swing.JFrame {

    Connection   conn;
    Statement    st;
    ResultSet    rs;

    public SignIn() {
        initComponents();
        this.setLocationRelativeTo(null);
        try {
            conn = DriverManager.getConnection("jdbc:derby:dentalclinic_db;create=true", "app", "app");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Data base not Found  or Username or Password Error....");
        }
    }

    void login() {
        if (txtUsername.getText().isEmpty() || txtPassword.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Username and Password ....");
        }
        else {
            try {
                st = conn.createStatement();
                String sql = "Select * From USERS WHERE USERNAME ='" + txtUsername.getText() + "' AND PASSWORD_HASH ='" + txtPassword.getText() + "'";
                rs = st.executeQuery(sql);
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Welcome  ...." + txtUsername.getText());
                    MainMenu m = new MainMenu(rs.getString("USERNAME"), rs.getString("ROLE"));
                    m.show();
                    this.hide();
                }
                else
                    JOptionPane.showMessageDialog(this, "Wrong Username or Password ....");
            }
            catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "No Data Found ...." + ex);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        leftBrandPanel = new javax.swing.JPanel();
        lblLogoIcon = new javax.swing.JLabel();
        lblBrandTitle = new javax.swing.JLabel();
        rightFormPanel = new javax.swing.JPanel();
        lblLoginHeader = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        usernameBoxPanel = new javax.swing.JPanel();
        lblUsernameIcon = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        passwordBoxPanel = new javax.swing.JPanel();
        lblPasswordIcon = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        actionButtonPanel = new javax.swing.JPanel();
        btnLogin = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dental Clinic Management System - Login");
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(247, 247, 247));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(28, 28, 28, 28));
        mainPanel.setPreferredSize(new java.awt.Dimension(660, 340));
        mainPanel.setLayout(new java.awt.BorderLayout(20, 0));

        leftBrandPanel.setOpaque(false);
        leftBrandPanel.setPreferredSize(new java.awt.Dimension(235, 280));
        leftBrandPanel.setLayout(new java.awt.GridBagLayout());

        lblLogoIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogoIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/tooth.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 14, 0);
        leftBrandPanel.add(lblLogoIcon, gridBagConstraints);

        lblBrandTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblBrandTitle.setForeground(new java.awt.Color(11, 83, 148));
        lblBrandTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBrandTitle.setText("<html><center>Dental Clinic<br>Management System</center></html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        leftBrandPanel.add(lblBrandTitle, gridBagConstraints);

        mainPanel.add(leftBrandPanel, java.awt.BorderLayout.WEST);

        rightFormPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(212, 212, 212)), javax.swing.BorderFactory.createEmptyBorder(12, 26, 12, 8)));
        rightFormPanel.setOpaque(false);
        rightFormPanel.setLayout(new java.awt.GridBagLayout());

        lblLoginHeader.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblLoginHeader.setForeground(new java.awt.Color(11, 83, 148));
        lblLoginHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLoginHeader.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/user_blue.png"))); // NOI18N
        lblLoginHeader.setText("User Login");
        lblLoginHeader.setIconTextGap(10);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 22, 0);
        rightFormPanel.add(lblLoginHeader, gridBagConstraints);

        lblUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblUsername.setText("Username:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 12);
        rightFormPanel.add(lblUsername, gridBagConstraints);

        usernameBoxPanel.setBackground(new java.awt.Color(255, 255, 255));
        usernameBoxPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 195, 200)));
        usernameBoxPanel.setPreferredSize(new java.awt.Dimension(240, 34));
        usernameBoxPanel.setLayout(new java.awt.BorderLayout());

        lblUsernameIcon.setBackground(new java.awt.Color(238, 240, 242));
        lblUsernameIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblUsernameIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/user_gray.png"))); // NOI18N
        lblUsernameIcon.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(190, 195, 200)));
        lblUsernameIcon.setOpaque(true);
        lblUsernameIcon.setPreferredSize(new java.awt.Dimension(36, 34));
        usernameBoxPanel.add(lblUsernameIcon, java.awt.BorderLayout.WEST);

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtUsername.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
        txtUsername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsernameActionPerformed(evt);
            }
        });
        usernameBoxPanel.add(txtUsername, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        rightFormPanel.add(usernameBoxPanel, gridBagConstraints);

        lblPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPassword.setText("Password:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 12);
        rightFormPanel.add(lblPassword, gridBagConstraints);

        passwordBoxPanel.setBackground(new java.awt.Color(255, 255, 255));
        passwordBoxPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 195, 200)));
        passwordBoxPanel.setPreferredSize(new java.awt.Dimension(240, 34));
        passwordBoxPanel.setLayout(new java.awt.BorderLayout());

        lblPasswordIcon.setBackground(new java.awt.Color(238, 240, 242));
        lblPasswordIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPasswordIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/lock_gray.png"))); // NOI18N
        lblPasswordIcon.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(190, 195, 200)));
        lblPasswordIcon.setOpaque(true);
        lblPasswordIcon.setPreferredSize(new java.awt.Dimension(36, 34));
        passwordBoxPanel.add(lblPasswordIcon, java.awt.BorderLayout.WEST);

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPassword.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });
        passwordBoxPanel.add(txtPassword, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        rightFormPanel.add(passwordBoxPanel, gridBagConstraints);

        actionButtonPanel.setOpaque(false);
        actionButtonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 14, 5));

        btnLogin.setBackground(new java.awt.Color(11, 83, 148));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/login_white.png"))); // NOI18N
        btnLogin.setText("Login");
        btnLogin.setIconTextGap(8);
        btnLogin.setPreferredSize(new java.awt.Dimension(125, 36));
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        actionButtonPanel.add(btnLogin);

        btnClear.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnClear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dentalclinicms/icons/clear_red.png"))); // NOI18N
        btnClear.setText("Clear");
        btnClear.setIconTextGap(8);
        btnClear.setPreferredSize(new java.awt.Dimension(125, 36));
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        actionButtonPanel.add(btnClear);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(18, 0, 0, 0);
        rightFormPanel.add(actionButtonPanel, gridBagConstraints);

        mainPanel.add(rightFormPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsernameActionPerformed
        txtPassword.requestFocusInWindow();
    }//GEN-LAST:event_txtUsernameActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        login();
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        login();
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtUsername.setText("");
        txtPassword.setText("");
    }//GEN-LAST:event_btnClearActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SignIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SignIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SignIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SignIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SignIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel actionButtonPanel;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblBrandTitle;
    private javax.swing.JLabel lblLoginHeader;
    private javax.swing.JLabel lblLogoIcon;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPasswordIcon;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblUsernameIcon;
    private javax.swing.JPanel leftBrandPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel passwordBoxPanel;
    private javax.swing.JPanel rightFormPanel;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JPanel usernameBoxPanel;
    // End of variables declaration//GEN-END:variables
}
