package datastructures;

import model.CompletedOrderRecord;

/*
* kapanan şiparişleri tutar -> yani tamamlananlar + iptal edilenler
* restorandaki karşılığı -> kasadaki fiş çivisi
* kimin en son bittiyse onunki en üstte olması için stack kullanıldı
*/

public class CompletedOrderStack {
    private Node<CompletedOrderRecord> top; //stackin en üst kısmı
    private int size;

    public void push(CompletedOrderRecord record) {
        // yeni gelen record stackin en üstüne eklenir -> O(1) en üste pushlanır
        Node<CompletedOrderRecord> newCompleted = new Node<CompletedOrderRecord>(record);
        newCompleted.next = top;
        top = newCompleted;
        size++;
    }

    public CompletedOrderRecord pop() {
        // stackin en üstteki recordu çıkarılır ve döndürülür boş ise null gelir -> O(1) en üstteki alınır
        if (top == null) {
            return null;
        }
        Node<CompletedOrderRecord> poppedRecord = top;
        top = top.next;
        size--;
        return poppedRecord.data;
    }

    public CompletedOrderRecord peek() {
        // stackin en üstteki recorduna bakılır -> O(1) en üsttekine bakılır
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public int size() {
        // Stack'in boyutunu döndürür
        return size;
    }

    public boolean isEmpty() {
        return (top == null);
    }

    public void printStack() {
        //tüm stack'i en baştan en aşağıya doğru gezer ve tüm recordların datalarını printler
        //tüm stacki gezdiği için -> O(n)
        if (top == null) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("TOP");
            Node<CompletedOrderRecord> current = top;
            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }
        }
        System.out.println("Count of records in Stack: " + size);
    }
}
