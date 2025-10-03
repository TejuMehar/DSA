import java.util.PriorityQueue;
public class CreateQueue {
    public static void main(String args[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(2);
        pq.add(4);
        pq.add(7);
        pq.add(10);


        while(!pq.isEmpty()){
            System.out.print(pq.poll() + " ");
        }
    }
}