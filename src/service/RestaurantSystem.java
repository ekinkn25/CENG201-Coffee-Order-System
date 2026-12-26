package service;

import datastructures.CompletedOrderStack;
import datastructures.FoodQueue;
import datastructures.OrderList;
import model.CompletedOrderRecord;
import model.FoodRequest;
import model.Order;

public class RestaurantSystem {
    private OrderList orderList; //kayıtlı siparişler
    private FoodQueue foodQueue; // hazırlık records
    private CompletedOrderStack completedStack; //kapanan kayıtlar

    public RestaurantSystem() {
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedStack = new CompletedOrderStack();
    }

    public void addOrder(Order order){
        orderList.addOrder(order);
    }

    public void addFoodRequest(FoodRequest request){
        foodQueue.enqueue(request);
    }

    public void addCompletedOrder(CompletedOrderRecord record){
        completedStack.push(record);
    }

    public void processFoodRequest(){

    }
}
