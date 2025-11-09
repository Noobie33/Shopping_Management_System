package frames;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;


public class OwnerHomeFrame extends JFrame implements ActionListener
{
	
	private JButton ownerBtn, customerBtn, employeeBtn, productBtn, logoutBtn, orderBtn, orderLineBtn, paymentBtn, profileBtn, passBtn;
	private JPanel panel;
	private User u;
	
	public OwnerHomeFrame(User u)
	{
		
		super("owner Home Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		
		this.ownerBtn=new JButton("Owner operation");
		this.ownerBtn.setBounds(210,50,150,30);
		this.ownerBtn.addActionListener(this);
		this.panel.add(ownerBtn);
		
		this.customerBtn=new JButton("Customer operation");
		this.customerBtn.setBounds(370,50,150,30);
		this.customerBtn.addActionListener(this);
		this.panel.add(customerBtn);
		
		this.employeeBtn=new JButton("Employee operation");
		this.employeeBtn.setBounds(530,50,150,30);
		this.employeeBtn.addActionListener(this);
		this.panel.add(employeeBtn);
		
		this.productBtn=new JButton("Product operation");
		this.productBtn.setBounds(210,100,150,30);
		this.productBtn.addActionListener(this);
		this.panel.add(productBtn);
		
		this.orderBtn=new JButton("Order operation");
		this.orderBtn.setBounds(370,100,150,30);
		this.orderBtn.addActionListener(this);
		this.panel.add(orderBtn);
		
		this.orderLineBtn=new JButton("Order Line operation");
		this.orderLineBtn.setBounds(530,100,200,30);
		this.orderLineBtn.addActionListener(this);
		this.panel.add(orderLineBtn);

		
		this.paymentBtn=new JButton("View Payments");
		this.paymentBtn.setBounds(210,150,150,30);
		this.paymentBtn.addActionListener(this);
		this.panel.add(paymentBtn);
		
		this.profileBtn=new JButton("Update Profile");
		this.profileBtn.setBounds(370,150,150,30);
		this.profileBtn.addActionListener(this);
		this.panel.add(profileBtn);
		
		this.passBtn=new JButton("Update Password");
		this.passBtn.setBounds(530,150,200,30);
		this.passBtn.addActionListener(this);
		this.panel.add(passBtn);
		
		this.logoutBtn = new JButton("Log Out");
		this.logoutBtn.setBounds(370,200,150,30);
		this.logoutBtn.addActionListener(this);
		this.panel.add(logoutBtn);
		
		this.add(panel);
		this.u=u;
	}
	
   public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(command.equals(ownerBtn.getText()))
		{
			OwnerOperationFrame oof=new OwnerOperationFrame(this.u);
			this.setVisible(false);
			oof.setVisible(true);
		}
		if(command.equals(customerBtn.getText()))
		{
			CustomerOperationFrame cof = new CustomerOperationFrame(this.u);
			this.setVisible(false);
			cof.setVisible(true);
		}
		if(command.equals(employeeBtn.getText()))
		{
			EmployeeOperationFrame eof = new EmployeeOperationFrame(this.u);
			this.setVisible(false);
			eof.setVisible(true);
		}
		if(command.equals(productBtn.getText()))
		{
			ProductOperationFrame pof = new ProductOperationFrame(this.u);
			this.setVisible(false);
			pof.setVisible(true);
		}
		if(command.equals(orderBtn.getText()))
		{
			OrderOperationFrame oof = new OrderOperationFrame(this.u);
			this.setVisible(false);
			oof.setVisible(true);
		}
		if(command.equals(orderLineBtn.getText()))
		{
			OrderLineOperationFrame olof = new OrderLineOperationFrame(this.u);
			this.setVisible(false);
			olof.setVisible(true);
		}
		if(command.equals(paymentBtn.getText()))
		{
			PaymentFrame pf = new PaymentFrame(this.u);
			this.setVisible(false);
			pf.setVisible(true);
		}
		
		
		if(command.equals(profileBtn.getText()))
		{
			OwnerUpdateProfileFrame ouf= new OwnerUpdateProfileFrame(this.u);
			this.setVisible(false);
			ouf.setVisible(true);
		}
		
		if(command.equals(passBtn.getText()))
		{
			OwnerUpdatePasswordFrame  opf = new OwnerUpdatePasswordFrame (this.u);
			this.setVisible(false);
			opf.setVisible(true);
		}

		if (command.equals(logoutBtn.getText()))
	    {
            LoginFrame lf = new LoginFrame();
            this.setVisible(false);
            lf.setVisible(true);
         }

		
		
		
	}
}

	

