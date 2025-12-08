interface W {
    abstract void abc(String s);
}

public class 람다 {
    public static void main(String[] args) {
        W w = (String s) -> {System.out.println("hello " + s);};
        w.abc("user");
    }
}
