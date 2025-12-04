public class 예외처리 {
    public static void main(String[] args){
        try{
            int a = Integer.parseInt("A");
            System.out.println(3/0);
        } catch(ArithmeticException | NumberFormatException e){
            System.out.println(e);
        }
    }
}
