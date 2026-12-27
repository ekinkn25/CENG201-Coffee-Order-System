package service;

import algorithms.OrderSorter;
import datastructures.CompletedOrderStack;
import datastructures.FoodQueue;
import datastructures.OrderList;
import model.CompletedOrderRecord;
import model.FoodRequest;
import model.Order;
import model.OrderStatus;

public class RestaurantSystem {
    private OrderList orderList; //kayıtlı siparişler
    private FoodQueue foodQueue; // hazırlık istekleri
    private CompletedOrderStack completedStack; //kapanan kayıtlar

    public RestaurantSystem() {
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedStack = new CompletedOrderStack();
    }

    public void addOrder(Order order) {
        // sipariş gelir -> aktif sipariş listesinin sonuna ekler -> O(1) tail olduğu için
        orderList.addOrder(order);
    }

    public void addFoodRequest(FoodRequest request) {
        // istek gelir -> mutfakta sıranın en sonuna ekler -> O(1) rear olduğu için
        foodQueue.enqueue(request);
    }

    public void addCompletedOrder(CompletedOrderRecord record) {
        // kapanan sipariş(completed ya da cancelled) -> kayıt stack'in en üstüne konulur -> O(1) top olduğu için
        completedStack.push(record);
    }

    public void cancelOrder(int id) {
        // sipariş listede arar (O(n))
        Order cancelled = orderList.removeOrder(id); //silinen siparişi döndürüyor
        if (cancelled == null) {
            // eğer cancel etmek istediğimiz bu id'li sipariş bulunamazsa
            System.out.println("Order #" + id + " is not found.");
            return;
        }

        long now = System.currentTimeMillis();
        completedStack.push(new CompletedOrderRecord(id, cancelled.getCustomerName(), now, OrderStatus.CANCELLED));

        System.out.println("Order #" + id + " is cancelled.");
    }

    public void processFoodRequest() {
        // O(n) -> (1) queue'den aldığımız isteği aktif listede bulma aşaması | (2) completed olup id ile araştırıp listeden çıkarma aşaması
        long now = System.currentTimeMillis();

        FoodRequest nextRequest = foodQueue.dequeue(); // sıradaki isteği queue'den alırız

        if (nextRequest == null) {
            // mutfakta yapılacak iş yok ise
            System.out.println("No food request. Queue is empty.");
            return;
        }

        Order order = orderList.findOrder(nextRequest.getOrderId()); // queue'den aldığımız isteği aktif listede buluruz
        if (order == null) {
            // eğer listede bu id'li bir iş bulunamazsa
            System.out.println("Order #" + nextRequest.getOrderId() + " is not found.");
            return;
        }

        String customerName = order.getCustomerName();

        orderList.removeOrder(nextRequest.getOrderId()); //bu iş completed -> listeden çıkarılır
        completedStack.push(new CompletedOrderRecord(nextRequest.getOrderId(), customerName, now)); //kaydı kapananlar stack'e taşınır

        System.out.println(">>> Processed request for Order #" + nextRequest.getOrderId() + " (" + customerName + "). Moved to completed records.");

    }

    // printOrders, printFoodQueue, printCompletedOrders -> O(n) -> baştan sona geziyorlar
    public void printOrders() {
        System.out.println("--- Active Orders (Linked List) ---");
        orderList.printList();
    }

    public void printFoodQueue() {
        System.out.println("--- Food Queue (Queue) ---");
        foodQueue.printQueue();
    }

    public void printCompletedOrders() {
        System.out.println("--- Completed Orders (Stack) ---");
        completedStack.printStack();
    }

    public void printSystemState() {
        printOrders();
        System.out.println();
        printFoodQueue();
        System.out.println();
        printCompletedOrders();
    }

    public void printSortedOrders(long now) {
        // kopyasını aldığımız Order arrayini sıralıyoruz -> en kötü durumda O(n^2)
        Order[] orders = orderList.toArray(); // kopyasını aldık

        if (orderList.isEmpty()) {
            System.out.println("No active orders.");
            return;
        }

        OrderSorter.sortByWaitingTime(orders, now);

        System.out.println("--- Orders By Waiting Time (longest first) ---");
        for (int i = 0; i < orders.length; i++) {
            System.out.println((i + 1) + ". " + orders[i] + " ||| waiting time: " + orders[i].getWaitingMinutes(now) + " min");
        }
    }
}
