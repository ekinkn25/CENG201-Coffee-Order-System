import datastructures.OrderList;
import model.Order;


public class Main {
    public static void main(String[] args) {

        System.out.println("=======  TASK 1: Order List (LinkedList):  =======");
        runTask1Demo();

        System.out.println();

        System.out.println("Queue:");
        runTask2Demo();

        System.out.println();

        System.out.println("Stack:");
        runTask3Demo();

        System.out.println();

        System.out.println("Sorting and integrated system:");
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
        if (found1 == null){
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
        //task 2 is going to be written here
    }

    private static void runTask3Demo() {
        //task 3 is going to be written here
    }

    private static void runTask4Demo() {
        //task 4 is going to be written here
    }
}
