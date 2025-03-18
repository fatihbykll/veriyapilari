public class LinkedList {
    Node head;
    Node tail;

    public LinkedList() {
    }

    void Ekle(String x) {
        Node dugum = new Node(x);
        if (this.head == null) {
            this.head = dugum;
            this.tail = dugum;
            System.out.print("dizi olusturuldu ");
        } else {
            this.tail.next = dugum;
            dugum.back = this.tail;
            dugum.next = this.head;
            this.tail = dugum;
            this.head.back = this.tail;
            System.out.println("Listenin sonuna düğüm eklendi");
        }

    }

    void geri() {
        if (this.head != null && this.tail.back != null) {
            this.tail = this.tail.back;
            System.out.println("geri gidildi " + this.tail.data);
        } else {
            System.out.println("geri gidilecek sayfa yok");
        }

    }

    void ileri() {
        if (this.head != null && this.tail.next != null) {
            this.tail = this.tail.next;
            System.out.println("ileri gidildi " + this.tail.data);
        }

    }

    void yazdir() {
        if (this.head == null) {
            System.out.println("Liste boş");
        } else {
            for(Node temp = this.head; temp != null; temp = temp.next) {
                System.out.println(temp.data + "->");
            }

            System.out.println("Son");
        }

    }
}