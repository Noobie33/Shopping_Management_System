package entities;
import java.lang.*;

public class OrderLine
{
	private String orderLineId, orderId, productId;
	private int quantity, amount;
	
	public OrderLine()
	{
	}
	
	public OrderLine(String orderLineId, String orderId, String productId, int quantity, int amount)
	{
		this.orderLineId=orderLineId;
		this.orderId=orderId;
		this.productId=productId;
		this.quantity=quantity;
		this.amount=amount;
	}
	
	
	public void setOrderLineId(String orderLineId)
	{
		this.orderLineId=orderLineId;
	}
	
	public void setOrderId(String orderId)
	{
		this.orderId=orderId;
	}
	
	public void setProductId(String productId)
	{
		this.productId=productId;
	}
	
	public void setQuantity(int quantity)
	{
		this.quantity=quantity;
	}
	
	public void setAmount(int amount)
	{
		this.amount=amount;
	}
	
	public String getOrderLineId()
	{
		return this.orderLineId;
	}
	
	public String getOrderId()
	{
		return this.orderId;
	}
	
	public String getProductId()
	{
		return this.productId;
	}
	
	public int getQuantity()
	{
		return this.quantity;
	}
	
	public int getAmount()
	{
		return this.amount;
	}
	
	public String toStringOrderLine()
	{
		String str=this.orderLineId+","+this.orderId+","+this.productId+","+this.quantity+","+this.amount+"\n";
		return str;
	}
	
	public OrderLine formOrderLine(String str)
	{
		String[] info=str.split(",");
		
		OrderLine ord1=new OrderLine();
		ord1.setOrderLineId(info[0]);
		ord1.setOrderId(info[1]);
		ord1.setProductId(info[2]);
		ord1.setQuantity(Integer.parseInt(info[3]));
		ord1.setAmount(Integer.parseInt(info[4]));
		
		return ord1;
		
	}
}