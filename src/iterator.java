import com.sun.source.tree.Tree;

import java.util.LinkedHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class iterator {
    public static void main(String []args){
        Set<Integer> set = new TreeSet<>();
        set.add(1);
        set.add(0);
        set.add(2);
        set.add(2);
        set.add(0);
        set.add(1);

        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }
}
