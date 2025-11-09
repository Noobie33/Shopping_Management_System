package entities;
import java.lang.*;

public class Customer extends User
{
	private int discountPercentage;
	private String membershipType;
	
	public Customer()
	{
		super();
	}
	
	public Customer(String userId, String name, String email, String phoneNo, String gender, int age, String address, int role, String securityAns, String password, int discountPercentage, String membershipType)
	{
		super(userId, name, email, phoneNo, gender, age, address, role, securityAns, password);
		this.discountPercentage=discountPercentage;
		this.membershipType=membershipType;
	}
	
	public void setDiscountPercentage(int discountPercentage)
	{
		this.discountPercentage=discountPercentage;
	}
	
	public void setMembershipType(String membershipType)
	{
		this.membershipType=membershipType;
	}
	
	public int getDiscountPercentage()
	{
		return this.discountPercentage;
	}
	
	public String getMembershipType()
	{
		return this.membershipType;
	}
	
	
	public String toStringCustomer()
	{
		String str=this.userId+","+this.name+","+this.email+","+this.phoneNo+","+this.gender+","+this.age+","+this.address+","+this.discountPercentage+","+this.membershipType+"\n";
		return str;
	}
	
	public Customer formCustomer(String str)
	{
		String[] info=str.split(",");
		Customer c=new Customer();
		c.setUserId(info[0]);
		c.setName(info[1]);
		c.setEmail(info[2]);
		c.setPhoneNo(info[3]);
		c.setGender(info[4]);
		c.setAge(Integer.parseInt(info[5]));
		c.setAddress(info[6]);
		c.setDiscountPercentage(Integer.parseInt(info[7]));
		c.setMembershipType(info[8]);
		
		return c;
	}
	
	
}