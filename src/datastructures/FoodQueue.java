package datastructures;

import model.FoodRequest;

public class FoodQueue {
    private Node<FoodRequest> front;
    private Node<FoodRequest> rear;
    private int size; // şuan sipariş verilmiş ve yapılmamış mutfak isteklerinin queue'sinin boyutu

    public void enqueue(FoodRequest request) {
        // enqueue will add food request to the end of the list
        // because of the rear pointer we dont have to search for the last node -> O(1)
        Node<FoodRequest> newNode = new Node<FoodRequest>(request);
        if (front == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = rear.next;
        }
        size++;
    }

}
