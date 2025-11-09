package frames;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class EmployeeHomeFrame extends JFrame implements ActionListener {
    private JButton profileBtn, passBtn, manageBtn, logoutBtn;
    private JPanel panel;
    private User u;

    public EmployeeHomeFrame(User u) {
        super("Employee Home Frame");
        this.setSize(800, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.panel = new JPanel();
        this.panel.setLayout(null);

        this.profileBtn = new JButton("Update Profile");
        this.profileBtn.setBounds(50, 50, 150, 30);
        this.profileBtn.addActionListener(this);
        this.panel.add(profileBtn);

        this.passBtn = new JButton("Update Password");
        this.passBtn.setBounds(210, 50, 150, 30);
        this.passBtn.addActionListener(this);
        this.panel.add(passBtn);

        this.manageBtn = new JButton("Manage Employees");
        this.manageBtn.setBounds(370, 50, 150, 30);
        this.manageBtn.addActionListener(this);
        this.panel.add(manageBtn);

      /*this.viewAllPaymentsBtn = new JButton("View All Payments");
        this.viewAllPaymentsBtn.setBounds(530, 50, 150, 30);
        this.viewAllPaymentsBtn.addActionListener(this);
        this.panel.add(viewAllPaymentsBtn);*/

        this.logoutBtn = new JButton("Back");
        this.logoutBtn.setBounds(690, 50, 100, 30);
        this.logoutBtn.addActionListener(this);
        this.panel.add(logoutBtn);

        this.add(panel);
        this.u = u;
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if (command.equals(profileBtn.getText())) {
            EmployeeUpdateProfileFrame eupf = new EmployeeUpdateProfileFrame(this.u);
            this.setVisible(false);
            eupf.setVisible(true);
        }

        if (command.equals(passBtn.getText())) {
            EmployeeUpdatePasswordFrame eupwf = new EmployeeUpdatePasswordFrame(this.u);
            this.setVisible(false);
            eupwf.setVisible(true);
        }

        if (command.equals(manageBtn.getText())) {
            EmployeeDetailsFrame eof = new EmployeeDetailsFrame(this.u);
            this.setVisible(false);
            eof.setVisible(true);
        }

      /*if (command.equals(viewAllPaymentsBtn.getText())) {
            EmployeeAllPaymentFrame eapf = new EmployeeAllPaymentFrame(this.u);
            this.setVisible(false);
            eapf.setVisible(true);
        }*/

        if (command.equals(logoutBtn.getText())) {
            LoginFrame lf = new LoginFrame();
            this.setVisible(false);
            lf.setVisible(true);
        }
    }
}
