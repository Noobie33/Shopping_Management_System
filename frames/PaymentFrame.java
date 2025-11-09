package frames;

import java.lang.*;
import javax.swing.*;
import entities.*;
import repositories.*;

public class PaymentFrame extends JFrame
{
	public PaymentFrame(User u)
	{
		super("Payment Operation Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}