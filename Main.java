public class Main {
    public Main() {
    }

    public static void main(String[] args) {

        LinkedList liste = new LinkedList();

        liste.Ekle("1.müzik");
        liste.Ekle("2.müzik");
        liste.Ekle("3.müzik");

        liste.geri();
        liste.geri();
        liste.geri();

        liste.ileri();
        liste.ileri();
        liste.ileri();
    }
}

