import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        Queue<String> kuyruk=new LinkedList<>();
        kuyruk.offer("fatih");
        kuyruk.offer("emirhan");
        kuyruk.offer("furkan");

        System.out.println(kuyruk.peek()); //gösterir
        System.out.println(kuyruk.poll()); //siler
        System.out.println(kuyruk.peek());
    }
}

