package service;

import datastructures.CompletedOrderStack;
import datastructures.FoodQueue;
import datastructures.OrderList;
import model.CompletedOrderRecord;
import model.FoodRequest;
import model.Order;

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

    public void processFoodRequest() {
        // O(n) -> (1) queue'den aldığımız isteği aktif listede bulma aşaması | (2) completed olup id ile araştırıp lsiteden çıkarma aşaması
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
}
