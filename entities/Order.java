package entities;
import java.lang.*;

public class Order
{
	private String orderId, userId, orderStatus, paymentStatus, orderDate;
	private int totalAmount, paidAmount, dueAmount; 
	
	public Order()
	{
	}
	
	public Order(String orderId, String userId, String orderStatus, String paymentStatus, int totalAmount, int paidAmount, int dueAmount, String orderDate)
	{
		this.orderId=orderId;
		this.userId=userId;
		this.orderStatus=orderStatus;
		this.paymentStatus=paymentStatus;
		this.totalAmount=totalAmount;
		this.paidAmount=paidAmount;
		this.dueAmount=dueAmount;
		this.orderDate=orderDate;
	}
	
	public void setOrderId(String orderId)
	{
		this.orderId=orderId;
	}
	
	public void setUserId(String userId)
	{
		this.userId=userId;
	}
	
	public void setOrderStatus(String orderStatus)
	{
		this.orderStatus=orderStatus;
	}
	
	public void setPaymentStatus(String paymentStatus)
	{
		this.paymentStatus=paymentStatus;
	}
	
	public void setTotalAmount(int totalAmount)
	{
		this.totalAmount=totalAmount;
	}
	
	public void setPaidAmount(int paidAmount)
	{
		this.paidAmount=paidAmount;
	}
	
	public void setDueAmount(int dueAmount)
	{
		this.dueAmount=dueAmount;
	}
	
	public void setOrderDate(String orderDate)
	{
		this.orderDate=orderDate;
	}
	
	public String getOrderId()
	{
		return this.orderId;
	}
	
	public String getUserId()
	{
		return this.userId;
	}
	
	public String getOrderStatus()
	{
		return this.orderStatus;
	}
	
	public String getPaymentStatus()
	{
		return this.paymentStatus;
	}
	
	public int getTotalAmount()
	{
		return this.totalAmount;
	}
	
	public int getPaidAmount()
	{
		return this.paidAmount;
	}

	public int getDueAmount()
	{
		return this.dueAmount;
	}
	
	public String getOrderDate()
	{
		return this.orderDate;
	}
	
	public String toStringOrder()
	{
		String str=this.orderId+","+this.userId+","+this.orderStatus+","+this.paymentStatus+","+this.totalAmount+","+this.paidAmount+","+this.dueAmount+","+this.orderDate+"\n";
		return str;
	}
	
	public Order formOrder(String str)
	{
		String[] info=str.split(",");
		
		Order ord=new Order();
		ord.setOrderId(info[0]);
		ord.setUserId(info[1]);
		ord.setOrderStatus(info[2]);
		ord.setPaymentStatus(info[3]);
		ord.setTotalAmount(Integer.parseInt(info[4]));
		ord.setPaidAmount(Integer.parseInt(info[5]));
		ord.setDueAmount(Integer.parseInt(info[6]));
		ord.setOrderDate(info[7]);
		
		return ord;
		
	}
}