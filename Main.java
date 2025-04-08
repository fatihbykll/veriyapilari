import java.util.ArrayList;
import java.util.Hashtable;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        Hashtable<String, ArrayList<String>> sehirler=new Hashtable<>();

        ArrayList<String> ilceler=new ArrayList<>();
        ilceler.add("OF");

        sehirler.put("Trabzon",ilceler);

        ArrayList<String> ilcelerList=sehirler.get("Trabzon");
        for (String ilce:ilceler )
        {
            System.out.println(ilce);
        }
        sehirler.get("Trabzon").add("Sürmene");
        for (String ilce:ilceler )
        {
            System.out.println(ilce);
        }

    }
}

