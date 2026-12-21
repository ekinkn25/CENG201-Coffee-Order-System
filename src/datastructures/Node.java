package datastructures;

public class Node<T> {
    //package-private: aynı paketten erişim var -> bu yüzden getter/setter yazmadım
    T data;
    Node<T> next;

    public Node(T data) {
        this.data = data;
        this.next = null; //son düğümde null
    }
}
