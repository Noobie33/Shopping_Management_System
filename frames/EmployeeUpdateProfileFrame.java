package frames;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class EmployeeUpdateProfileFrame extends JFrame implements ActionListener {
    private JLabel userIdLabel, nameLabel, emailLabel, phoneNoLabel, genderLabel, ageLabel, addressLabel, designationLabel, salaryLabel;
    private JTextField userTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, designationTF, salaryTF;
    private JRadioButton maleRB, femaleRB;
    private ButtonGroup bg;
    private JButton updateBtn, backBtn;
    private JPanel panel;
    private User u;

    public EmployeeUpdateProfileFrame(User u) {
        super("Update Profile");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.panel = new JPanel();
        this.panel.setLayout(null);

        this.userIdLabel = new JLabel("User ID:");
        this.userIdLabel.setBounds(50, 50, 100, 30);
        this.panel.add(userIdLabel);

        this.userTF = new JTextField(u.getUserId());
        this.userTF.setBounds(160, 50, 200, 30);
        this.userTF.setEditable(false); // User ID should not be editable
        this.panel.add(userTF);

        this.nameLabel = new JLabel("Name:");
        this.nameLabel.setBounds(50, 100, 100, 30);
        this.panel.add(nameLabel);

        this.nameTF = new JTextField(u.getName());
        this.nameTF.setBounds(160, 100, 200, 30);
        this.panel.add(nameTF);

        this.emailLabel = new JLabel("Email:");
        this.emailLabel.setBounds(50, 150, 100, 30);
        this.panel.add(emailLabel);

        this.emailTF = new JTextField(u.getEmail());
        this.emailTF.setBounds(160, 150, 200, 30);
        this.panel.add(emailTF);

        this.phoneNoLabel = new JLabel("Phone No:");
        this.phoneNoLabel.setBounds(50, 200, 100, 30);
        this.panel.add(phoneNoLabel);

        this.phoneNoTF = new JTextField(u.getPhoneNo());
        this.phoneNoTF.setBounds(160, 200, 200, 30);
        this.panel.add(phoneNoTF);

        this.genderLabel = new JLabel("Gender:");
        this.genderLabel.setBounds(50, 250, 100, 30);
        this.panel.add(genderLabel);

        this.maleRB = new JRadioButton("Male");
        this.maleRB.setBounds(160, 250, 80, 30);
        this.panel.add(maleRB);

        this.femaleRB = new JRadioButton("Female");
        this.femaleRB.setBounds(240, 250, 80, 30);
        this.panel.add(femaleRB);

        this.bg = new ButtonGroup();
        bg.add(maleRB);
        bg.add(femaleRB);

        if (u.getGender().equals("Male")) {
            maleRB.setSelected(true);
        } else if (u.getGender().equals("Female")) {
            femaleRB.setSelected(true);
        }

        this.ageLabel = new JLabel("Age:");
        this.ageLabel.setBounds(50, 300, 100, 30);
        this.panel.add(ageLabel);

        this.ageTF = new JTextField(String.valueOf(u.getAge()));
        this.ageTF.setBounds(160, 300, 200, 30);
        this.panel.add(ageTF);

        this.addressLabel = new JLabel("Address:");
        this.addressLabel.setBounds(50, 350, 100, 30);
        this.panel.add(addressLabel);

        this.addressTF = new JTextField(u.getAddress());
        this.addressTF.setBounds(160, 350, 200, 30);
        this.panel.add(addressTF);

        this.designationLabel = new JLabel("Designation:");
        this.designationLabel.setBounds(50, 400, 100, 30);
        this.panel.add(designationLabel);

        this.designationTF = new JTextField(((Employee) u).getDesignation());
        this.designationTF.setBounds(160, 400, 200, 30);
        this.panel.add(designationTF);

        this.salaryLabel = new JLabel("Salary:");
        this.salaryLabel.setBounds(50, 450, 100, 30);
        this.panel.add(salaryLabel);

        this.salaryTF = new JTextField(String.valueOf(((Employee) u).getSalary()));
        this.salaryTF.setBounds(160, 450, 200, 30);
        this.panel.add(salaryTF);

        this.updateBtn = new JButton("Update");
        this.updateBtn.setBounds(50, 500, 150, 30);
        this.updateBtn.addActionListener(this);
        this.panel.add(updateBtn);

        this.backBtn = new JButton("Back");
        this.backBtn.setBounds(210, 500, 150, 30);
        this.backBtn.addActionListener(this);
        this.panel.add(backBtn);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if (command.equals(updateBtn.getText())) {
            String name = nameTF.getText();
            String email = emailTF.getText();
            String phoneNo = phoneNoTF.getText();
            String gender = maleRB.isSelected() ? "Male" : "Female";
            int age = Integer.parseInt(ageTF.getText());
            String address = addressTF.getText();
            String designation = designationTF.getText();
            int salary = Integer.parseInt(salaryTF.getText());

            ((Employee) u).setName(name);
            ((Employee) u).setEmail(email);
            ((Employee) u).setPhoneNo(phoneNo);
            ((Employee) u).setGender(gender);
            ((Employee) u).setAge(age);
            ((Employee) u).setAddress(address);
            ((Employee) u).setDesignation(designation);
            ((Employee) u).setSalary(salary);

            EmployeeRepo er = new EmployeeRepo();
            er.updateEmployee((Employee) u);

            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
        } else if (command.equals(backBtn.getText())) {
            EmployeeHomeFrame ehf = new EmployeeHomeFrame(u);
            ehf.setVisible(true);
            this.setVisible(false);
        }
    }
}
