class Fruits<K, V> {
    K key;
    V value;

    Fruits(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void set(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey(){
        return key;
    }

    V getValue(){
        return value;
    }

    public String toString(){
        return this.key + ": " + this.value;
    }
}

public class 제네릭{
    public static void main(String args[]){
        Fruits<String, Integer> obj1 = new Fruits<>("null", 0);
        Fruits<String, Integer> obj2 = new Fruits<>("null", 0);
        Fruits<String, Integer> obj3 = new Fruits<>("null", 0);

        obj1.set("apple", 15);
        obj2.set("banana", 11);
        obj3.set("pineapple", 20);

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}