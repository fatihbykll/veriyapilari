import java.util.ArrayList;
import java.util.HashMap;


public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        SimpleHashMap<Integer,String> map=new SimpleHashMap<>();
        map.put(1,"Linux");
        map.put(2,"Windows");
        map.put(3,"MacOs");

        System.out.println("2.id: "+map.get(2));

    }
}

