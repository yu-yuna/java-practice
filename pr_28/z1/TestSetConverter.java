package pr_28.z1;

import java.util.HashSet;

public class TestSetConverter {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        set.add("banana");
        set.add("apple");
        set.add("orange");
        set.add("grape");
        set.add("lemon");

        SetConverter converter = new SetConverter();

        System.out.println("HashSet: " + set);
        System.out.println("TreeSet: " + converter.convert(set));
    }
}