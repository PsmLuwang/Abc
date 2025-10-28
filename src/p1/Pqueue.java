package p1;
import java.util.PriorityQueue;

public class Pqueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue();
        pq.add(50);
        pq.add(10);
        pq.add(40);
        pq.add(5);
        pq.add(70);
        
        
        // This shows the heap structure, not sorted order
        System.out.println("Direct print: " + pq);
        
        // To get elements in ascending order, poll them one by one
        System.out.println("Elements in ascending order:");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}
