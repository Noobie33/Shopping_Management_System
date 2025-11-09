package frames;

import java.lang.*;
import javax.swing.*;
import entities.*;
import repositories.*;

public class CustomerOperationFrame extends JFrame
{
	public CustomerOperationFrame(User u)
	{
		super("Customer Operation Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}