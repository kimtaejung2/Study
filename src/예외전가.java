public class 예외전가 {
     void abc() throws ArrayIndexOutOfBoundsException, NumberFormatException, ArithmeticException {
         int a [] = new int[1];
         System.out.println(a[1] + 3/0 + Integer.parseInt("A"));
     }

     void bcd() {
         try{
             abc();
         } catch(ArrayIndexOutOfBoundsException | NumberFormatException | ArithmeticException e) {
             System.out.println("Catch the Exception!");
         }
     }

     void main(String[] args) {
         bcd();
     }
}
