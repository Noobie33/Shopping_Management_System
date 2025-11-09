package frames;

import java.lang.*;
import javax.swing.*;
import entities.*;
import repositories.*;

public class OwnerUpdatePasswordFrame  extends JFrame
{
	public OwnerUpdatePasswordFrame (User u)
	{
		super("Password Operation Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}