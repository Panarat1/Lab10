package ObserverPattern;
import DataModels.*;
 /**
  * Concrete Observer : ระบบจัดการสินค้า
  */

public class InventoryService implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("[Inventory Service] Stock has benn updated for order:" + order.orderId());
    }
    
}