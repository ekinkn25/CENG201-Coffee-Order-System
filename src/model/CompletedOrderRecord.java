package model;

public class CompletedOrderRecord {
    // bitirilen siparişlerin kaydı
    private int orderId;
    private String customerName;
    private long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCompletionTime() {
        return completionTime;
    }

    @Override
    public String toString() {
        return "Completed Order Info | #" + orderId + ", ordered by " + customerName;
    }
}
