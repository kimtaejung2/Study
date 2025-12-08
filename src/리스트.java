import java.util.LinkedList;
import java.util.List;

public class 리스트 {
    public static void main(String []args){
        List<String> list = new LinkedList<String>();
        list.add(0, "apple");
        list.add(1, "banana");
        list.clear();
        list.add(0, "grape");
        list.add(1, "orange");
        list.set(0, "apple");
        list.remove(1);
        list.remove("apple");
        System.out.println(list);
    }
}
