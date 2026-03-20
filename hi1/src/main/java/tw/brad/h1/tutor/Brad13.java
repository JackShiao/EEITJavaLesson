package tw.brad.h1.tutor;

import tw.brad.h1.entity.Order;
import tw.brad.h1.entity.OrderItem;
import tw.brad.h1.service.OrderService;
import tw.brad.h1.service.OrderServiceImp;

public class Brad13 {
    public static void main(String[] args) {
        OrderService service = new OrderServiceImp();

        // service.addItem(1L, "item1", 4, 100);
        // service.addItem(1L, "item2", 14, 200);
        // service.addItem(1L, "item3", 5, 300);
        // service.addItem(1L, "item4", 7, 400);

        Order o1 = service.getOrderWithItems(2L); // 2L 是訂單 id
        if (o1 != null) {
            System.out.println("訂單ID: " + o1.getId());
            System.out.println("品項列表:");
            for (OrderItem item : o1.getItems()) {
                System.out.println("  品名: " + item.getPname() + ", 數量: " + item.getQty() + ", 價格: " + item.getPrice());
            }
        } else {
            System.out.println("查無此訂單");
        }
    }
}
