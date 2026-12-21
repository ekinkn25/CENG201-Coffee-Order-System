package model;

public class Order {
    // bir müşterinin verdiği aktif sipariş kayıtları
    private int orderId;
    private String customerName;
    private int tableNumber;
    private int itemCount;
    private long orderTime; // time when the order created in millisecond

    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getItemCount() {
        return itemCount;
    }

    public long getOrderTime() {
        return orderTime;
    }

    public long getWaitingMinutes(long now) {
        // waiting time of order in minute
        long waitingMinutes = (now - orderTime) / 60000;
        return waitingMinutes;
    }

    @Override
    public String toString() {
        return "order id: " + orderId + ", customer name: " + customerName + ", table number: " + tableNumber + ", item count: " + itemCount;
    }
}
