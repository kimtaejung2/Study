import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class 맵 {
    public static void main(String[] args) {
        Map<String, String> map = new LinkedHashMap<>();

        map.put("Name", "Kimtaejung");
        map.put("Age", "22");
        map.put("Height", "180");

        map.replace("Height", "165");
        map.remove("Height", "165");

        System.out.println(map);
    }
}
