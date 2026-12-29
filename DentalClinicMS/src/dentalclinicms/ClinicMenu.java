package dentalclinicms;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class ClinicMenu extends JMenuBar {

    JFrame owner;
    String username;
    String role;

    public ClinicMenu(JFrame owner, String username, String role) {
        this.owner = owner;
        this.username = username;
        this.role = role;

        JMenu home = new JMenu("Home");
        JMenu pat = new JMenu("Patients");
        JMenu doc = new JMenu("Doctors");
        JMenu app = new JMenu("Appointments");
        JMenu bill = new JMenu("Billing");
        JMenu rep = new JMenu("Reports");
        JMenu usr = new JMenu("Users");

        JMenuItem miMenu = new JMenuItem("Main Menu");
        JMenuItem miExit = new JMenuItem("Exit");
        JMenuItem miPatient = new JMenuItem("Patient Data");
        JMenuItem miDoctor = new JMenuItem("Doctor Data");
        JMenuItem miAppoint = new JMenuItem("Appointment Data");
        JMenuItem miCalendar = new JMenuItem("Appointment Calendar");
        JMenuItem miService = new JMenuItem("Services");
        JMenuItem miInvoice = new JMenuItem("Invoices");
        JMenuItem miReport = new JMenuItem("Reports and Analytics");
        JMenuItem miUser = new JMenuItem("System Users");

        home.add(miMenu);
        home.add(miExit);
        pat.add(miPatient);
        doc.add(miDoctor);
        app.add(miAppoint);
        app.add(miCalendar);
        bill.add(miService);
        bill.add(miInvoice);
        rep.add(miReport);
        usr.add(miUser);

        add(home);
        add(pat);
        add(doc);
        add(app);
        add(bill);
        add(rep);
        if (role.equals("Admin"))
            add(usr);

        miMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MainMenu m = new MainMenu(username, role);
                m.show();
                owner.hide();
            }
        });

        miExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                int x = JOptionPane.showConfirmDialog(owner, "Are You Sure to Exit ...");
                if (x == 0)
                    System.exit(0);
            }
        });

        miPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PatientManagement f = new PatientManagement(username, role);
                f.show();
                owner.hide();
            }
        });

        miDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DoctorManagement f = new DoctorManagement(username, role);
                f.show();
                owner.hide();
            }
        });

        miAppoint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AppointmentManagement f = new AppointmentManagement(username, role);
                f.show();
                owner.hide();
            }
        });

        miCalendar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AppointmentCalendar f = new AppointmentCalendar(username, role);
                f.show();
                owner.hide();
            }
        });

        miService.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ServicesManagement f = new ServicesManagement(username, role);
                f.show();
                owner.hide();
            }
        });

        miInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BillingInvoice f = new BillingInvoice(username, role);
                f.show();
                owner.hide();
            }
        });

        miReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReportsAnalytics f = new ReportsAnalytics(username, role);
                f.show();
                owner.hide();
            }
        });

        miUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UserManagement f = new UserManagement(username, role);
                f.show();
                owner.hide();
            }
        });
    }
}
