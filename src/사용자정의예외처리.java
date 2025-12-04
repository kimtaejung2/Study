class S extends Exception {
    public S(){}
    public S(String s) {
        super(s);
    }
}

public class 사용자정의예외처리 extends S{
    public static void abc() throws ArithmeticException {
        System.out.println(3/0);
    }
    public static void main(String[] args) {
        try{
            abc();
        } catch(ArithmeticException e){
            System.out.println(e);
        }


    }
}
