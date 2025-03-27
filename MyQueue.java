public class MyQueue<T> {
    private Node<T> front; //ilk eleman
    private Node<T> rear; //son eleman
    public int size;

    public MyQueue(){
        this.front=this.rear=null;
        this.size=0;

    }
    public void offer(T data){

        Node<T> newNode=new Node<>(data);
        if (rear==null){
            front=rear=newNode;
        }
        else {
            rear.next=newNode; //2.dügümün nextine yeni dügümü esitliyorum
            rear=newNode; //3.dügüm= son eleman
        }
        size++;
    }
    public T poll(){
        if (isEmpty()){
            return null;
        }
        else {
            T data= front.data;
            front=front.next;
            if (front==null){
                rear=null;
            }
            size--;
            return data;
        }
    }
    public T peek(){
        return isEmpty() ? null : front.data;

    }

    public boolean isEmpty(){
        return front==null;
    }
}

