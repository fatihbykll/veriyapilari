public class SimpleHashMap <K,V>{
    public class Entry<K,V>
    {
        K key;
        V value;

        Entry(K key,V value)
        {
            this.key=key;
            this.value=value;
        }
    }
    int capacity=15;
    private  Entry<K,V>[] table;

    public  SimpleHashMap()
    {
        table=new Entry[capacity];
    }
    public int getIndex(K key)  //hash fonk.
    {
        return Math.abs(key.hashCode())%capacity;
    }
    public  void put(K key,V value)
    {
        int index=getIndex(key);
        //ram eklenecek
        //ram dizisinin elemanı
        Entry<K,V> newEntry=new Entry<>(key,value);
        table[index]=newEntry;
    }

    public V get (K key)
    {
        int index=getIndex(key);
        //table[5]
        Entry<K,V> entry=table[index];
        return entry.value;
    }

}
