package frames;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class EmployeeDetailsFrame extends JFrame implements ActionListener
{
    private JLabel userIdLabel, nameLabel, emailLabel, phoneNoLabel, genderLabel, ageLabel, addressLabel, securityQuesLabel, securityAnsLabel, passLabel, designationLabel, salaryLabel;
    private JTextField userTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, securityAnsTF, designationTF, salaryTF;
    private JPasswordField passPF;
    private JRadioButton maleRB, femaleRB;
    private ButtonGroup bg;
    private JButton updateBtn, resetBtn, backBtn, searchBtn;
    private JPanel panel;
    private User u;
    
    public EmployeeDetailsFrame(User u)
    {
        super("Employee Operation Frame");
        this.setSize(800,600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.panel = new JPanel();
        this.panel.setLayout(null);
        
        this.userIdLabel = new JLabel("User Id:");
        this.userIdLabel.setBounds(50,50,60,30);
        this.panel.add(userIdLabel);
        
        this.userTF = new JTextField();
        this.userTF.setBounds(120,50,100,30);
        this.panel.add(userTF);
        
        this.nameLabel = new JLabel("Name:");
        this.nameLabel.setBounds(50,100,60,30);
        this.panel.add(nameLabel);
        
        this.nameTF = new JTextField();
        this.nameTF.setBounds(120,100,100,30);
        this.panel.add(nameTF);
        
        this.emailLabel = new JLabel("Email:");
        this.emailLabel.setBounds(50,150,60,30);
        this.panel.add(emailLabel);
        
        this.emailTF = new JTextField();
        this.emailTF.setBounds(120,150,100,30);
        this.panel.add(emailTF);
        
        this.phoneNoLabel = new JLabel("Phone No:");
        this.phoneNoLabel.setBounds(50,200,60,30);
        this.panel.add(phoneNoLabel);
        
        this.phoneNoTF = new JTextField();
        this.phoneNoTF.setBounds(120,200,100,30);
        this.panel.add(phoneNoTF);
        
        this.genderLabel = new JLabel("Gender:");
        this.genderLabel.setBounds(50,250,60,30);
        this.panel.add(genderLabel);
        
        this.maleRB = new JRadioButton("Male");
        this.maleRB.setBounds(120,250,60,30);
        this.panel.add(maleRB);
        
        this.femaleRB = new JRadioButton("Female");
        this.femaleRB.setBounds(190,250,80,30);
        this.panel.add(femaleRB);
        
        this.bg = new ButtonGroup();
        bg.add(maleRB);
        bg.add(femaleRB);
        
        this.ageLabel = new JLabel("Age:");
        this.ageLabel.setBounds(50,300,60,30);
        this.panel.add(ageLabel);
        
        this.ageTF = new JTextField();
        this.ageTF.setBounds(120,300,100,30);
        this.panel.add(ageTF);
        
        this.addressLabel = new JLabel("Address:");
        this.addressLabel.setBounds(280,50,60,30);
        this.panel.add(addressLabel);
        
        this.addressTF = new JTextField();
        this.addressTF.setBounds(350,50,100,30);
        this.panel.add(addressTF);
        
        this.securityQuesLabel = new JLabel("Security Ques: What is your pet name?:");
        this.securityQuesLabel.setBounds(280,100,300,30);
        this.panel.add(securityQuesLabel);
        
        this.securityAnsLabel = new JLabel("Security Ans:");
        this.securityAnsLabel.setBounds(280,150,100,30);
        this.panel.add(securityAnsLabel);
        
        this.securityAnsTF = new JTextField();
        this.securityAnsTF.setBounds(390,150,100,30);
        this.panel.add(securityAnsTF);
        
        this.passLabel = new JLabel("Password:");
        this.passLabel.setBounds(280,200,100,30);
        this.panel.add(passLabel);
        
        this.passPF = new JPasswordField();
        this.passPF.setBounds(390,200,100,30);
        this.panel.add(passPF);
        
        this.designationLabel = new JLabel("Designation:");
        this.designationLabel.setBounds(280,250,100,30);
        this.panel.add(designationLabel);
        
        this.designationTF = new JTextField();
        this.designationTF.setBounds(390,250,100,30);
        this.panel.add(designationTF);
        
        this.salaryLabel = new JLabel("Salary:");
        this.salaryLabel.setBounds(280,300,100,30);
        this.panel.add(salaryLabel);
        
        this.salaryTF = new JTextField();
        this.salaryTF.setBounds(390,300,100,30);
        this.panel.add(salaryTF);
        
        this.updateBtn = new JButton("Update Profile");
        this.updateBtn.setBounds(50,350,150,30);
        this.updateBtn.addActionListener(this);
        this.panel.add(updateBtn);
        
        this.resetBtn = new JButton("Reset");
        this.resetBtn.setBounds(210,350,100,30);
        this.resetBtn.addActionListener(this);
        this.panel.add(resetBtn);
        
        this.searchBtn = new JButton("Search");
        this.searchBtn.setBounds(320,350,100,30);
        this.searchBtn.addActionListener(this);
        this.panel.add(searchBtn);
        
        this.backBtn = new JButton("Back");
        this.backBtn.setBounds(430,350,100,30);
        this.backBtn.addActionListener(this);
        this.panel.add(backBtn);
        
        this.panel.revalidate();
        this.panel.repaint();
        
        this.add(panel);
        
        this.u = u;
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();
        
        if (command.equals(updateBtn.getText()))
        {
            String userId, name, email, phoneNo, gender, address, securityAns, pass, designation;
            int age, salary;
            if ((!userTF.getText().isEmpty()) && (!nameTF.getText().isEmpty()) && (!emailTF.getText().isEmpty()) && (!phoneNoTF.getText().isEmpty()) && ((maleRB.isSelected()) || (femaleRB.isSelected())) && (!ageTF.getText().isEmpty()) && (!addressTF.getText().isEmpty()) && (!securityAnsTF.getText().isEmpty()) && (!passPF.getText().isEmpty()) && (!designationTF.getText().isEmpty()) && (!salaryTF.getText().isEmpty()))
            {
                userId = userTF.getText();
                EmployeeRepo erp = new EmployeeRepo();
                Employee e = erp.searchEmployeeByUserId(userId);
                if (e != null)
                {
                    try
                    {
                        name = nameTF.getText();
                        email = emailTF.getText();
                        phoneNo = phoneNoTF.getText();
                        gender = maleRB.isSelected() ? "Male" : "Female";
                        age = Integer.parseInt(ageTF.getText());
                        address = addressTF.getText();
                        securityAns = securityAnsTF.getText();
                        pass = passPF.getText();
                        designation = designationTF.getText();
                        salary = Integer.parseInt(salaryTF.getText());
                        
                        e.setName(name);
                        e.setEmail(email);
                        e.setPhoneNo(phoneNo);
                        e.setGender(gender);
                        e.setAge(age);
                        e.setAddress(address);
                        e.setSecurityAns(securityAns);
                        e.setPassword(pass);
                        e.setDesignation(designation);
                        e.setSalary(salary);
                        
                        erp.updateEmployee(e);
                        JOptionPane.showMessageDialog(this, "Profile Updated");
                    }
                    catch (Exception ex)
                    {
                        JOptionPane.showMessageDialog(this, "Invalid input");
                    }
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "User ID not found");
                }
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Fill up all fields");
            }
        }
        
        if (command.equals(resetBtn.getText()))
        {
            userTF.setText("");
            nameTF.setText("");
            emailTF.setText("");
            phoneNoTF.setText("");
            bg.clearSelection();
            ageTF.setText("");
            addressTF.setText("");
            securityAnsTF.setText("");
            passPF.setText("");
            designationTF.setText("");
            salaryTF.setText("");
        }
        
        if (command.equals(searchBtn.getText()))
        {
            String userId = userTF.getText();
            if (!userId.isEmpty())
            {
                EmployeeRepo erp = new EmployeeRepo();
                Employee e = erp.searchEmployeeByUserId(userId);
                if (e != null)
                {
                    nameTF.setText(e.getName());
                    emailTF.setText(e.getEmail());
                    phoneNoTF.setText(e.getPhoneNo());
                    if (e.getGender().equals("Male"))
                    {
                        maleRB.setSelected(true);
                    }
                    else if (e.getGender().equals("Female"))
                    {
                        femaleRB.setSelected(true);
                    }
                    ageTF.setText(Integer.toString(e.getAge()));
                    addressTF.setText(e.getAddress());
                    securityAnsTF.setText(e.getSecurityAns());
                    passPF.setText(e.getPassword());
                    designationTF.setText(e.getDesignation());
                    salaryTF.setText(Integer.toString(e.getSalary()));
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Invalid user ID");
                }
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Provide user ID");
            }
        }
        
        if (command.equals(backBtn.getText()))
        {
            EmployeeHomeFrame ehf = new EmployeeHomeFrame(this.u);
            this.setVisible(false);
            ehf.setVisible(true);
        }
    }
}


