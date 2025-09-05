package ObserverPattern;
import java.util.ArrayList;
import java.util.List;
import DataModels.Order;


/**
 * Interface (Observer) สำหรับผู้สังเกตการณ์
 */


public class OrderProcessor {
    private final List<OrderObserver> Observer = new ArrayList<>();
    public static void register(OrderObserver observer){
        Observer.add(observer);
    }
    public void unregister(OrderObserver observer){
        Observer.remove(observer);
    }
    private void notifyObservers(Order order){
        for (OrderObserver observer : Observer ){
            observer.update(order);
        }
    }
    public void processOrder(Order order){
        System.out.println("\nProcessing order " + order.orderId() + "...");
        //... ตรรกะการประมวลผลคำสั่งซื้ออื่น ๆ ...
        System.out.println("Order processed successfully.");

        // เเจ้งเตือนผู้ติดตามทั้งหมด
        notifyObservers(order);
    }
}
