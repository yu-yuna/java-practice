package pr_28.z2;

import java.util.HashMap;

public class TestNameMap {

    public static void main(String[] args) {
        NameMap nameMap = new NameMap();

        HashMap<Integer, String[]> map = nameMap.createMap();

        System.out.println("Алексей: "
                + nameMap.getSameFirstNameCount(map, "Алексей"));

        System.out.println("Новиков: "
                + nameMap.getSameLastNameCount(map, "Новиков"));
    }
}