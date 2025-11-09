package interfaces;
import java.lang.*;
import entities.*;


public interface IOrderRepo
{
	void addOrder(Order ord);
	void removeOrder(String key);
	void updateOrder(Order ord);
	Order searchOrderByOrderId(String id);
	Order[] searchOrderByUserId(String id);
	Order[] getAllOrder();
	
}