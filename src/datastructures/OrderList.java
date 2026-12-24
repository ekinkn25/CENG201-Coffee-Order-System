package datastructures;

import model.Order;

public class OrderList {
    private Node<Order> head;
    private Node<Order> tail;
    private int size;

    public void addOrder(Order o) {
        // Singly formatında içine order alan linked list
        // gelen siparişi en sona ekler
        // karmaşıklık -> O(1)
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
            while (walker != null){
                System.out.println(walker.data);
                walker = walker.next;
            }
        }
        System.out.println("Count of orders: " + size);
    }
}
