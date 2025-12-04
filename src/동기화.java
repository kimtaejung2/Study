class V extends Thread{
    static int data = 3;

    @Override
    public void run(){
        synchronized(this){
            data ++;
            System.out.println("Data: " + data);
            try{Thread.sleep(10);}catch(InterruptedException e){}
        }
    }
}

public class 동기화 {
    public static void main(String[] args){
        V v1 = new V();
        V v2 = new V();

        v1.start();
        try{Thread.sleep(1000);}catch(InterruptedException e){}
        v2.start();
    }
}
