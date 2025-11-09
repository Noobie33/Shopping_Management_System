package repositories;
import java.lang.*;
import java.util.*;
import entities.*;
import interfaces.*;
public class OrderRepo implements IOrderRepo
{
	public void addOrder(Order ord)
	{
		Order[] OrderList=this.getAllOrder();
		
		for(int i=0;i<OrderList.length;i++)
		{
			if(OrderList[i]==null)
			{
				OrderList[i]=ord;
				break;
			}
		}
		
		this.write(OrderList);
	}
	public void removeOrder(String key)
	{
		Order[] OrderList=this.getAllOrder();
		
		for(int i=0;i<OrderList.length;i++)
		{
			if(OrderList[i]!=null)
			{
				if(OrderList[i].getOrderId().equals(key))
				{
					OrderList[i]=null;
					break;
				}
			}
			
		}
		
		this.write(OrderList);
	}
	public void updateOrder(Order ord)
	{
		Order[] OrderList=this.getAllOrder();
		
		for(int i=0;i<OrderList.length;i++)
		{
			if(OrderList[i]!=null)
			{
				if(OrderList[i].getOrderId().equals(ord.getOrderId()))
				{
					OrderList[i]=ord;
					break;
				}
			}
			
		}
		
		this.write(OrderList);
	}
	
	
	
	public Order searchOrderByOrderId(String id)
	{
		Order[] OrderList=this.getAllOrder();
		System.out.println("Boo");
		for(int i=0;i<OrderList.length;i++)
		{
			if(OrderList[i]!=null)
			{
				if(OrderList[i].getOrderId().equals(id))
				{
					return OrderList[i];
				}
			}
			
		}

		return null;
	}
	
	
	public Order[] searchOrderByUserId(String id)
	{
		Order[] OrderList=this.getAllOrder();
		Order[] foundOrder=new Order[100];
		
		for(int i=0;i<OrderList.length;i++)
		{
			if(OrderList[i]!=null)
			{
				if(OrderList[i].getUserId().equals(id))
				{
					foundOrder[i]=OrderList[i];
				}
			}
			
		}

		return foundOrder;
	}
	
	

	
	public Order[] getAllOrder()
	{
		FileIO fio=new FileIO();
		String[] data= fio.readFile("repositories/data/order.txt");
		
		
		Order ord=new Order();
		Order[] OrderList=new Order[100];
		int i=0;
		for(String str:data)
		{
			
			if(str!=null)
			{
				System.out.println(str);
				OrderList[i]=ord.formOrder(str);
				
			}
			
			i++;
		}
		
		return OrderList;
	}
	
	public void write(Order[] OrderList)
	{
		String[] data=new String[100];
		for(int i=0;i<100;i++)
		{
			if(OrderList[i]!=null)
			{
				data[i]=OrderList [i].toStringOrder();
			}
			
		}
		FileIO fio=new FileIO();
		fio.writeFile(data, "repositories/data/order.txt");
	}
}