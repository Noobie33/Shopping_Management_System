package frames;

import java.lang.*;
import javax.swing.*;
import entities.*;
import repositories.*;

public class OrderLineOperationFrame extends JFrame
{
	public OrderLineOperationFrame(User u)
	{
		super("Product Operation Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}