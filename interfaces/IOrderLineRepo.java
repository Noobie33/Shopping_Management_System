package interfaces;
import java.lang.*;
import entities.*;

public interface IOrderLineRepo
{
	 void addOrderLine(OrderLine ordl);
	 void removeOrderLine(String key);
	 void updateOrderLine(OrderLine ordl);
	 OrderLine searchOrderLineByOrderLineId(String orderLineId);
	 OrderLine[] searchOrderLineByOrderId(String orderId);
	 OrderLine[] searchOrderLineByProductId(String productId);
	 OrderLine[] getAllOrderLine();
	 
	
}