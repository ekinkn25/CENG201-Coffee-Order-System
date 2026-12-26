package model;

public class CompletedOrderRecord {
    // Tamamlanan ya da iptal edilen siparişlerin kaydı
    private int orderId;
    private String customerName;
    private long completionTime;
    private OrderStatus status; //tamamlandı mı yoksa iptal mi edildi bilgisi için kullanılıyor

    // iki constructor yazdım eğer order statusu girmezse completed sayıyor ama girerse o değeri alıyor
    public CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
        this.status = OrderStatus.COMPLETED;
    }

    public CompletedOrderRecord(int orderId, String customerName, long completionTime, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
        this.status = status;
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

    public OrderStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return status + " order | #" + orderId + ", ordered by " + customerName;
    }
}
