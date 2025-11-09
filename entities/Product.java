package entities;
import java.lang.*;

public class Product
{
	private String productId, name, category, details;
	private int pricePerUnit,availableQuantity;
	
	public Product()
	{
	}
	
	public Product(String productId, String name, String category, int pricePerUnit, int availableQuantity, String details)
	{
		this.productId=productId;
		this.name=name;
		this.category=category;
		this.pricePerUnit=pricePerUnit;
		this.availableQuantity=availableQuantity;
		this.details=details;
	}
	
	public void setProductId(String productId)
	{
		this.productId=productId;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setCategory(String category)
	{
		this.category=category;
	}
	
	public void setPricePerUnit(int pricePerUnit)
	{
		this.pricePerUnit=pricePerUnit;
	}
	
	public void setAvailableQuantity(int availableQuantity)
	{
		this.availableQuantity=availableQuantity;
	}
	
	public void setDetails(String details)
	{
		this.details=details;
	}
	
	public String getProductId()
	{
		return this.productId;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public String getCategory()
	{
		return this.category;
	}
	
	public int getPricePerUnit()
	{
		return this.pricePerUnit;
	}
	
	public int getAvailableQuantity()
	{
		return this.availableQuantity;
	}
	
	public String getDetails()
	{
		return this.details;
	}
	
	public String toStringProduct()
	{
		String str=this.productId+","+this.name+","+this.category+","+this.pricePerUnit+","+this.availableQuantity+","+this.details+"\n";
		return str;
	}
	
	public Product formProduct(String str)
	{
		String[] info=str.split(",");
		
		Product pr=new Product();
		pr.setProductId(info[0]);
		pr.setName(info[1]);
		pr.setCategory(info[2]);
		pr.setPricePerUnit(Integer.parseInt(info[3]));
		pr.setAvailableQuantity(Integer.parseInt(info[4]));
		pr.setDetails(info[5]);
		
		return pr;
		
	}
	
	
}