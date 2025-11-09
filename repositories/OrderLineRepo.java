package repositories;
import java.lang.*;
import java.util.*;
import entities.*;
import interfaces.*;
public class OrderLineRepo implements IOrderLineRepo
{
	public void addOrderLine(OrderLine ord1)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]==null)
			{
				orderLineList[i]=ord1;
				break;
			}
		}
		
		this.write(orderLineList);
	}
	public void removeOrderLine(String key)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]!=null)
			{
				if(orderLineList[i].getOrderLineId().equals(key))
				{
					orderLineList[i]=null;
					break;
				}
			}
			
		}
		
		this.write(orderLineList);
	}
	public void updateOrderLine(OrderLine ord1)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]!=null)
			{
				if(orderLineList[i].getOrderLineId().equals(ord1.getOrderLineId()))
				{
					orderLineList[i]=ord1;
					break;
				}
			}
			
		}
		
		this.write(orderLineList);
	}
	
	
	
	public OrderLine searchOrderLineByOrderLineId(String id)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]!=null)
			{
				if(orderLineList[i].getOrderLineId().equals(id))
				{
					return orderLineList[i];
				}
			}
			
		}

		return null;
	}
	
	
	public OrderLine[] searchOrderLineByOrderId(String id)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		OrderLine[] foundOrderLine=new OrderLine[100];
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]!=null)
			{
				if(orderLineList[i].getOrderId().equals(id))
				{
					foundOrderLine[i]=orderLineList[i];
				}
			}
			
		}

		return foundOrderLine;
	}
	
	public OrderLine[] searchOrderLineByProductId(String id)
	{
		OrderLine[] orderLineList=this.getAllOrderLine();
		OrderLine[] foundOrderLine=new OrderLine[100];
		
		for(int i=0;i<orderLineList.length;i++)
		{
			if(orderLineList[i]!=null)
			{
				if(orderLineList[i].getProductId().equals(id))
				{
					foundOrderLine[i]=orderLineList[i];
				}
			}
			
		}

		return foundOrderLine;
	}

	
	public OrderLine[] getAllOrderLine()
	{
		FileIO fio=new FileIO();
		String[] data= fio.readFile("repositories/data/OrderLine.txt");
		
		
		OrderLine ord1=new OrderLine();
		OrderLine[] orderLineList=new OrderLine[100];
		int i=0;
		for(String str:data)
		{
			
			if(str!=null)
			{
				System.out.println(str);
				orderLineList[i]=ord1.formOrderLine(str);
				
			}
			
			i++;
		}
		
		return orderLineList;
	}
	
	public void write(OrderLine[] orderLineList)
	{
		String[] data=new String[100];
		for(int i=0;i<100;i++)
		{
			if(orderLineList[i]!=null)
			{
				data[i]=orderLineList [i].toStringOrderLine();
			}
			
		}
		FileIO fio=new FileIO();
		fio.writeFile(data, "repositories/data/OrderLine.txt");
	}
}