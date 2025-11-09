package interfaces;
import java.lang.*;
import entities.*;


public interface IProductRepo
{
	void addProduct(Product pr);
	void removeProduct(String key);
	void updateProduct(Product pr);
	Product searchProductByProductId(String id);
	Product[] getAllProduct();
	
}