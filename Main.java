import java.util.Hashtable;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        Hashtable<String,String[]> sehirler=new Hashtable<>();
        sehirler.put("Trabzon",new String[]{"OF","Arsin"});
        sehirler.put("Ankara",new String[]{"Çankaya","Hayamana"});

        String[] ilceler=sehirler.get("Trabzon");
        for (String ilce:ilceler )
        {
            System.out.println(ilce);
        }

    }
}

