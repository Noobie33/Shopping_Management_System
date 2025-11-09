package frames;

import java.lang.*;
import javax.swing.*;
import entities.*;
import repositories.*;

public class OwnerUpdateProfileFrame extends JFrame
{
	public OwnerUpdateProfileFrame(User u)
	{
		super("Profile Operation Frame");
		this.setSize(1000,800);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}