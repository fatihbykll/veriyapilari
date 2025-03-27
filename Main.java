import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        MyQueue<Integer> queue=new MyQueue<>();

        queue.offer(20);
        queue.offer(35);
        queue.offer(5);

        System.out.println("ilk eleman:"+queue.peek());
        System.out.println("ilk elemanı çıkar:"+queue.poll());

        System.out.println("ilk eleman:"+queue.peek());

        System.out.println("kuyruk boş mu"+queue.isEmpty());
        System.out.println("kuyruk boyutu:"+queue.size);





    }
}

