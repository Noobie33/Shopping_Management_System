package entities;
import java.lang.*;

public class Owner extends User
{
	private int companySharePercentage;
	
	public Owner()
	{
		super();
	}
	
	public Owner(String userId, String name, String email, String phoneNo, String gender,int age, String address, int role,String securityAns, String password, int companySharePercentage)
	{
		super(userId, name, email, phoneNo, gender, age, address, role, securityAns, password);
		this.companySharePercentage=companySharePercentage;
	}
	
	public void setCompanySharePercentage(int companySharePercentage)
	{
		this.companySharePercentage=companySharePercentage;
	}
	
	public int getCompanySharePercentage()
	{
		return this.companySharePercentage;
	}
	
	
	public String toStringOwner()
	{
		String str=this.userId+","+this.name+","+this.email+","+this.phoneNo+","+this.gender+","+this.age+","+this.address+","+this.companySharePercentage+"\n";
		return str;
	}
	
	public Owner formOwner(String str)
	{
		String[] info=str.split(",");
		Owner o=new Owner();
		o.setUserId(info[0]);
		o.setName(info[1]);
		o.setEmail(info[2]);
		o.setPhoneNo(info[3]);
		o.setGender(info[4]);
		o.setAge(Integer.parseInt(info[5]));
		o.setAddress(info[6]);
		o.setCompanySharePercentage(Integer.parseInt(info[7]));
		
		return o;
	}
	
	
}