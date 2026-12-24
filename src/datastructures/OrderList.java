package datastructures;

import model.Order;

public class OrderList {
    private Node<Order> head;
    private Node<Order> tail;
    private int size;

    public void addOrder(Order o) {
        // gelen siparişi en sona ekler
        // O(1) -> çünkü tail sayesinde listeyi gezmeyiz
        Node<Order> newNode = new Node<>(o);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = tail.next;
        }
        size++;
    }

    public void printList() {
        // this function prints list by visiting every node so it is O(n)
        if (head == null) {
            System.out.println("Order list is empty");
        } else {
            Node<Order> walker = head;
            while (walker != null) {
                System.out.println(walker.data);
                walker = walker.next;
            }
        }
        System.out.println("Count of orders: " + size);
    }

    public Order findOrder(int id) {
        // id'si verilmiş order'ın datası döndürülür eğer bu id'li sipariş yok ise null döndürülür
        // O(n)
        Node<Order> current = head;
        while (current != null) {
            if (current.data.getOrderId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public Order removeOrder(int id) {
        //silinen siparişi döndürür, bulamazsa null verir
        //siparişi tek tek aradığı için O(n)
        Node<Order> current = head;
        Node<Order> previous = null;

        while (current != null) {
            if (current.data.getOrderId() == id) {

                //case1: head siliniyor ise
                if (previous == null) {
                    head = current.next;
                }

                //case2: orta ya da sondaki siliniyor ise
                else {
                    previous.next = current.next;
                }
                if (current == tail) { //eğer tail silimiş ise tailin yeni konumunu belirleriz
                    tail = previous;
                }
                size--;
                return current.data;
            }
            previous = current;
            current = current.next;
        }
        return null; //bulunamadı ise null döndürür
    }

    public int size() {
        //size private yani burası getter gibi çalışır
        // O(1)
        return size;
    }

    public boolean isEmpty() {
        // boş ise true döner
        // O(1)
        return (head == null);
    }

    public Order[] toArray() {
        // Sonradan Task 4'da siparişleri bekleme süresine göre sıralayabilmek
        //O(n)
        Order[] result = new Order[size];
        int index = 0;
        Node<Order> current = head;
        while (current != null) {
            result[index] = current.data;
            index++;
            current = current.next;
        }
        return result;
    }
}
