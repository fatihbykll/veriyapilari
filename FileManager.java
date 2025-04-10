import java.util.HashMap;

public class FileManager {

    private HashMap<Integer,String> openFiles;

    private  int fileId=0;

    public FileManager()
    {
        openFiles=new HashMap<>();
    }

    public int openFile(String fileName)
    {
        fileId++;
        openFiles.put(fileId,fileName);
        System.out.println("Dosya eklendi:"+fileName);

        return fileId;
    }

    public void closeFile(int fileId)
    {
        if (openFiles.containsKey(fileId))
        {
            System.out.println("Kapanan dosya:"+openFiles.get(fileId));
            openFiles.remove(fileId);
        }else
        {
            System.out.println("Dosya bulunamadı.");
        }
    }
    public void listOpen(){
        for (Integer id : openFiles.keySet())
        {
            System.out.println(openFiles.get(id));
        }
    }
}
