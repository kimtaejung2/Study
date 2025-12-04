class T extends Thread {
    @Override
    public void run() {
        String[] a = new String[]{"아슬히","고개 내민 내게","첫 봄인사를","건네줘요","지울 수 있게", "도와줘요"};
        try{Thread.sleep(100);} catch (InterruptedException e) {}
        for(int i = 0; i < a.length; i++){
            System.out.println(a[i]);
            try{Thread.sleep(1000);} catch (InterruptedException e) {}
        }
    }
}

public class 스레드 {
    public static void main(String[] args) {
        T t1 = new T();
        t1.start();

        int[] a = new int[]{1,2,3,4,5,6};
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i] + ") ");
            try{Thread.sleep(1000);} catch (InterruptedException e) {}
        }
    }
}
