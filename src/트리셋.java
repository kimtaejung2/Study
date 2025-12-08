import java.util.Set;
import java.util.TreeSet;

public class 트리셋 {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        set.add("apple");
        set.add("banana");
        set.add("coconut");

        System.out.println(set.pollFirst());
        System.out.println(set);
    }
}
