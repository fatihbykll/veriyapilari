import java.util.Hashtable;

public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        Hashtable<Integer,String> ogrenciler =new Hashtable<>();

        ogrenciler.put(100,"Ali");
        ogrenciler.put(101,"Zeynep");
        ogrenciler.put(102,"Mehmet");


        System.out.println("Tüm öğrenciler: "+ogrenciler);
        System.out.println("102 numaralı öğrenci: "+ogrenciler.get(102));
        System.out.println("102 numaralı öğrenci var mı: "+ogrenciler.containsKey(102));
        ogrenciler.remove(102);



    }
}

