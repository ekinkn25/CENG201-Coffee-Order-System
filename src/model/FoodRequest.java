package model;

public class FoodRequest {
    // mutfağa giden adisyon kağıdı
    private int orderId;
    private int foodRequestCount; // hazırlanacak ürünlerin sayısı
    private long requestTime;

    public FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getFoodRequestCount() {
        return foodRequestCount;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "Food Request | #" + orderId + " order id, " + foodRequestCount + " items";
    }
}
