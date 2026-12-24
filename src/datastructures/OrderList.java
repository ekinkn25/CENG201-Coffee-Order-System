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
}
