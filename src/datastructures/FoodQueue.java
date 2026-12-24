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

    public FoodRequest dequeue() {
        // queue boş ise direkt null döndürür, boş değil ise ilk baştaki isteği çıkarır ve return eder
        // O(1) -> front pointer'ı nedeniyle
        Node<FoodRequest> removedNode;
        if (front == null) {
            return null;
        } else {
            removedNode = front;
            front = front.next;
            if (front == null) { //front'u ilerlettiğimizde artık liste bittiyse
                rear = null;
            }
        }
        size--;
        return removedNode.data;
    }

    public int size() { //O(1)
        return size;
    }

    public void printQueue() {
        // print etmek için tüm listeyi dolaşır -> O(n)
        if (front == null) {
            System.out.println("Queue is empty.");
        } else {
            Node<FoodRequest> current = front;
            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }
        }
        System.out.println("Count of requests: " + size());
    }

    public boolean isEmpty() { //O(1)
        return (front == null);
    }

    public FoodRequest peek() {
        //queue'nin ilk elemanına bakar
        if (front == null) {
            return null;
        }
        return front.data;
    }
}
