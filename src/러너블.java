class U implements  Runnable {
    @Override
    public void run() {
        String []a = new String[]{"어느 새벽 달이 지나가네", "파도에 소리쳐봐도", "그렇게", "내일이 있어서야"};
        try {Thread.sleep(2500);}catch(InterruptedException e){}
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
            try{Thread.sleep(5000);}catch(InterruptedException e){}
        }
    }
}


public class 러너블 {
    public static void main(String[] args) {
        U u1 = new U();
        Thread u = new Thread(u1);  // Runnable 인터페이스에는 start()메서드도 정의되어 있지 않기 때문에
        u.start();                  //  Thread 클래스에 객체를 전달해 start()메서드를 사용한다.

        String []a = new String[]{"난 오늘도 전하지 못한 말들이 있나", "들리지 않으니", "억지라도 웃어 보이는 건"};
        for(int i=0;i<a.length;i++){
            try{Thread.sleep(5000);}catch(InterruptedException e){}
            System.out.println(a[i]);
        }
        try{u.join();}catch(InterruptedException e){}finally {
            System.out.println("시스템 종료.");
        }
    }
}
