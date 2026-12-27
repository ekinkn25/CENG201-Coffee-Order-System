import datastructures.CompletedOrderStack;
import datastructures.FoodQueue;
import datastructures.OrderList;
import model.CompletedOrderRecord;
import model.FoodRequest;
import model.Order;
import model.OrderStatus;
import service.RestaurantSystem;


public class Main {
    public static void main(String[] args) {

        System.out.println("=======\\\\\\  TASK 1: Order List (LinkedList):  ///=======");
        runTask1Demo();

        System.out.println();

        System.out.println("=======\\\\\\  TASK 2: Food Queue (Queue):  ///=======");
        runTask2Demo();

        System.out.println();

        System.out.println("=======\\\\\\  TASK 3: Completed Order Stack (Stack):  ///=======");
        runTask3Demo();

        System.out.println();

        System.out.println("=======\\\\\\  TASK 4: Sorting and Integrated System:  ///=======");
        runTask4Demo();
    }

    private static void runTask1Demo() {
        //şuandan 10 dakika önce diyebilmek için yapıldı
        long now = System.currentTimeMillis();

        OrderList orderList1 = new OrderList();

        //yeni orderlar yaratılıyor
        Order order1 = new Order(1, "Ekin", 5, 3, now - 10 * 60000);
        Order order2 = new Order(2, "Arda", 4, 6, now - 20 * 60000);
        Order order3 = new Order(3, "Gulce", 3, 1, now - 15 * 60000);
        Order order4 = new Order(4, "Arca", 2, 2, now - 60000);
        Order order5 = new Order(5, "Ferda", 1, 7, now - 11 * 60000);

        //orderlar listeye ekleniyor
        orderList1.addOrder(order1);
        orderList1.addOrder(order2);
        orderList1.addOrder(order3);
        orderList1.addOrder(order4);
        orderList1.addOrder(order5);

        System.out.println(orderList1.size() + " orders added.");

        orderList1.printList();
        System.out.println();

        // 1 id'li order'ı siliyoruz
        Order removed1 = orderList1.removeOrder(1);
        if (removed1 == null) { //eğer böyle bir order yok ise
            System.out.println("Order not found, nothing removed");
        } else {
            System.out.println("Removed: " + removed1);
        }
        System.out.println("Current list: ");
        orderList1.printList();
        System.out.println();

        //order 1'i sildikten sonra findOrder metodu ile acaba sildik mi diye sorguluyoruz
        System.out.println("Searching for order 1: ");
        Order found1 = orderList1.findOrder(1);
        if (found1 == null) {
            System.out.println("Order 1 not found");
        } else {
            System.out.println("Found: " + found1);
        }
        System.out.println();

        System.out.println("Searching for order 2: ");
        Order found2 = orderList1.findOrder(2);
        System.out.println("Found: " + found2);
        System.out.println();

        System.out.println("Latest version of the list: ");
        orderList1.printList();
        System.out.println();

    }

    private static void runTask2Demo() {
        long now = System.currentTimeMillis();//şuandan 10 dakika önce diyebilmek için

        FoodQueue queue = new FoodQueue();

        queue.enqueue(new FoodRequest(1, 2, now - 17 * 60000));
        queue.enqueue(new FoodRequest(2, 4, now - 15 * 60000));
        queue.enqueue(new FoodRequest(3, 3, now - 14 * 60000));
        queue.enqueue(new FoodRequest(4, 1, now - 12 * 60000));
        queue.enqueue(new FoodRequest(5, 1, now - 9 * 60000));
        queue.enqueue(new FoodRequest(6, 2, now - 8 * 60000));
        queue.enqueue(new FoodRequest(7, 3, now - 7 * 60000));
        queue.enqueue(new FoodRequest(8, 4, now - 2 * 60000));

        System.out.println(queue.size() + " food requests added.");
        queue.printQueue();
        System.out.println();

        for (int i = 0; i < 3; i++) { //üç kere ayrı ayrı yapmamak için for döngüsüne aldım
            FoodRequest next = queue.dequeue();
            System.out.println("Order #" + next.getOrderId() + " is ready! " + next.getFoodRequestCount() + " items prepared.");
        }

        System.out.println();
        //3 tane food request gittikten sonraki queue'nin durumu
        System.out.println("Remaining Requests: ");
        queue.printQueue();
        System.out.println();

        //eğer tüm queue'yi boşaltırsak ve dequeue denersek ne olur ?
        System.out.println("Emptying the queue:");
        while (!queue.isEmpty()) {
            FoodRequest request = queue.dequeue();
            System.out.println("Order #" + request.getOrderId() + " is ready!");
        }
        queue.printQueue(); //boş queue çıkmalı
        System.out.println();

        //boş queue'yi dequeue ederek yazdığımız kodun çalışıp çalışmadığına bakıyoruz.
        System.out.println("Dequeue from the empty queue:");
        FoodRequest emptyResult = queue.dequeue();
        if (emptyResult == null) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Order #" + emptyResult.getOrderId() + " is ready!");
        }
        System.out.println();
    }

    private static void runTask3Demo() {
        long now = System.currentTimeMillis(); //şuanki zamandan 10 dk önce diyebilmek için

        CompletedOrderStack stack = new CompletedOrderStack();

        stack.push(new CompletedOrderRecord(1, "Ekin", now - 10 * 60000));
        stack.push(new CompletedOrderRecord(2, "Arda", now - 8 * 60000));
        stack.push(new CompletedOrderRecord(3, "Ferda", now - 6 * 60000));
        stack.push(new CompletedOrderRecord(4, "Aziz", now - 4 * 60000, OrderStatus.CANCELLED));
        stack.push(new CompletedOrderRecord(5, "Alperen", now - 2 * 60000));

        System.out.println(stack.size() + " records added.");
        stack.printStack(); //tüm recordlar eklendiğindeki halini yazdırıyoruz
        System.out.println();

        System.out.println("Latest record (peek): " + stack.peek()); //stack'in en üstüne bakıp döndürüyoruz
        System.out.println();

        for (int i = 0; i < 2; i++) { //iki adet ayrı ayrı pop işlemleri yapmak yerine for döngüsünde yaptırıyoruz, stack olduğu için son eklenen iki kayıt ilk çıktı
            CompletedOrderRecord poppedRecord = stack.pop();
            System.out.println(">>> Popped: " + poppedRecord);
        }
        System.out.println();

        System.out.println("Remaining records: "); //pop edildikten sonra geriye kalan stack
        stack.printStack();
    }

    private static void runTask4Demo() {
        long now = System.currentTimeMillis();

        RestaurantSystem restaurantSystem = new RestaurantSystem();

        // (1) order ekle -> garson geldi siparişinizi sordu ve sisteme siparişinizi girdi
        // (2) orderlerı food requeste ekle -> adisyon kağıdı cihazından mutfağa gelen yemek istekleri
        // (3) bitenleri stacke ekle -> kapanma sırasına göre fişleri fiş çivisine koyduk

        // süreler bilerek karışık sıralı olsaydı insertion sort'un çalışıp çalışmadığını gözlemleyemezdik

        restaurantSystem.addOrder(new Order(1, "Ekin", 5, 2, now - 12 * 60000));
        restaurantSystem.addOrder(new Order(2, "Arda", 7, 1, now - 3 * 60000));
        restaurantSystem.addOrder(new Order(3, "Akgul", 8, 3, now - 5 * 60000));
        restaurantSystem.addOrder(new Order(4, "Gulce", 9, 5, now - 60000));
        restaurantSystem.addOrder(new Order(5, "Alperen", 1, 1, now - 9 * 60000));
        restaurantSystem.addOrder(new Order(6, "Arca", 2, 4, now - 18 * 60000));
        restaurantSystem.addOrder(new Order(7, "Gokberk", 4, 2, now - 2 * 60000));
        restaurantSystem.addOrder(new Order(8, "Ferhan", 3, 2, now - 7 * 60000));
        restaurantSystem.addOrder(new Order(9, "Ada", 6, 3, now - 4 * 60000));
        restaurantSystem.addOrder(new Order(10, "Aziz", 10, 5, now - 6 * 60000));

        // istekler mutfağa ulaştığı sırayla eklendi (FIFO)
        restaurantSystem.addFoodRequest(new FoodRequest(1, 2, now - 11 * 60000));
        restaurantSystem.addFoodRequest(new FoodRequest(5, 1, now - 8 * 60000));
        restaurantSystem.addFoodRequest(new FoodRequest(3, 3, now - 4 * 60000));
        restaurantSystem.addFoodRequest(new FoodRequest(2, 1, now - 2 * 60000));
        restaurantSystem.addFoodRequest(new FoodRequest(4, 5, now));

        restaurantSystem.addCompletedOrder(new CompletedOrderRecord(101, "Selin", now - 30 * 60000));
        restaurantSystem.addCompletedOrder(new CompletedOrderRecord(102, "Mert", now - 20 * 60000, OrderStatus.CANCELLED));

        System.out.println("Initial system state: ");
        restaurantSystem.printSystemState();
        System.out.println();

        System.out.println("Processing 4 food requests: "); // mutfak 4 tane yemeği yaptı
        for (int i = 0; i < 4; i++) {
            restaurantSystem.processFoodRequest();
        }
        System.out.println();

        // 4 işlem sonrası: sipariş 10-4=6 -> istek 5-4=1 -> kayıt 2+4=6
        // 4 tane food request yapıldıktan sonraki queue, linked list, stack durumları
        System.out.println("Final system state: ");
        restaurantSystem.printSystemState();
        System.out.println();

        restaurantSystem.printSortedOrders(now); // şuan food order'ı daha yapılmamış en çok beklemiş müşteriden en az beklemiş müşteriye doğru insertion sort kullanarak sıralar

        System.out.println();
        System.out.println("Cancelling a order: ");
        restaurantSystem.cancelOrder(4);
        System.out.println();

        System.out.println("Cancelling an order that doesn't exists: ");
        restaurantSystem.cancelOrder(99); //olmayan bir order'ı cancel ediyoruz
        System.out.println();

        System.out.println("Processing the next request (order was cancelled): ");
        restaurantSystem.processFoodRequest();
        System.out.println();

        restaurantSystem.printSystemState();
    }
}
