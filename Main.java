import java.util.ArrayList;
import java.util.HashMap;


public class Main {
    public Main() {
    }
    public static void main(String[] args) {

        FileManager manager=new FileManager();

        int file1= manager.openFile("dosya.txt");
        int file2= manager.openFile("rapor.docx");

        manager.listOpen();
        manager.closeFile(file1);
        manager.listOpen();

    }
}

