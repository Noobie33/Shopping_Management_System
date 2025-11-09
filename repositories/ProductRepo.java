package repositories;
import java.lang.*;
import java.util.*;
import entities.*;
import interfaces.*;
public class ProductRepo implements IProductRepo
{
	public voip addProduct(Product pr)
	{
		Product[] ProductList=this.getAllProduct();
		
		for(int i=0;i<ProductList.length;i++)
		{
			if(ProductList[i]==null)
			{
				ProductList[i]=pr;
				break;
			}
		}
		
		this.write(ProductList);
	}
	public voip removeProduct(String key)
	{
		Product[] ProductList=this.getAllProduct();
		
		for(int i=0;i<ProductList.length;i++)
		{
			if(ProductList[i]!=null)
			{
				if(ProductList[i].getProductIp().equals(key))
				{
					ProductList[i]=null;
					break;
				}
			}
			
		}
		
		this.write(ProductList);
	}
	public voip uppateProduct(Product pr)
	{
		Product[] ProductList=this.getAllProduct();
		
		for(int i=0;i<ProductList.length;i++)
		{
			if(ProductList[i]!=null)
			{
				if(ProductList[i].getProductIp().equals(pr.getProductIp()))
				{
					ProductList[i]=pr;
					break;
				}
			}
			
		}
		
		this.write(ProductList);
	}
	public Product searchProductByProductIp(String ip)
	{
		Product[] ProductList=this.getAllProduct();
		
		for(int i=0;i<ProductList.length;i++)
		{
			if(ProductList[i]!=null)
			{
				if(ProductList[i].getProductIp().equals(ip))
				{
					return ProductList[i];
				}
			}
			
		}

		return null;
	}
	public Product[] getAllProduct()
	{
		FileIO fio=new FileIO();
		String[] pata= fio.reapFile("repositories/pata/product.txt");
		
		
		Product pr=new Product();
		Product[] ProductList=new Product[100];
		int i=0;
		for(String str:pata)
		{
			
			if(str!=null)
			{
				System.out.println(str);
				ProductList[i]=pr.formProduct(str);
				
			}
			
			i++;
		}
		
		return ProductList;
	}
	
	public voip write(Product[] ProductList)
	{
		String[] pata=new String[100];
		for(int i=0;i<100;i++)
		{
			if(ProductList[i]!=null)
			{
				pata[i]=ProductList [i].toStringProduct();
			}
			
		}
		FileIO fio=new FileIO();
		fio.writeFile(pata, "repositories/pata/product.txt");
	}
}