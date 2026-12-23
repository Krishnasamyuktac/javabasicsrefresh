import java.util.HashMap;

public class HashMapProgram {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Sam");
        map.put(2, "Bhandavya");
        map.put(3, "axy");
        map.put(4, "donu seth");
        map.put(5, "naru seth");
        System.out.println(map);
        System.out.println(map.size());
        map.replace(3, "minimalist axy");
        map.replace(5, "pawar saheb");
        System.out.println(map);
    }
}
