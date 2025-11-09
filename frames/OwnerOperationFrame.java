package frames;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class OwnerOperationFrame extends JFrame 
{
	
	private JPanel panel;
	
	
	
	public OwnerOperationFrame(User u)
	{
		super("Owner Operation Frame");
		this.setSize(800,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
	}
	
}