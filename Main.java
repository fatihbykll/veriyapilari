import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        Queue<Ogrenci> kuyruk=new PriorityQueue<>((k1,k2)->Integer.compare(k2.getNumara(),k2.getNumara())); //büyükten küçüğe yada küçükten büyüğe sıralar
        kuyruk.offer(new Ogrenci("fatih",12));
        kuyruk.offer(new Ogrenci("fatih",21));
        kuyruk.offer(new Ogrenci("fatih",10));

        
        System.out.println(kuyruk.peek()); //gösterir
        System.out.println(kuyruk.poll()); //siler
        System.out.println(kuyruk.peek());
    }
}

