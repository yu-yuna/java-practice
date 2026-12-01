package pr_28.z2;

import java.util.HashMap;

public class NameMap {

    public HashMap<Integer, String[]> createMap() {
        HashMap<Integer, String[]> map = new HashMap<>();

        map.put(1, new String[]{"Иванов", "Алексей"});
        map.put(2, new String[]{"Петров", "Иван"});
        map.put(3, new String[]{"Сидоров", "Алексей"});
        map.put(4, new String[]{"Смирнов", "Мария"});
        map.put(5, new String[]{"Кузнецов", "Иван"});
        map.put(6, new String[]{"Попов", "Анна"});
        map.put(7, new String[]{"Васильев", "Мария"});
        map.put(8, new String[]{"Новиков", "Дмитрий"});
        map.put(9, new String[]{"Михайлов", "Анна"});
        map.put(10, new String[]{"Новиков", "Алексей"});

        return map;
    }

    public int getSameFirstNameCount(HashMap<Integer, String[]> map, String firstName) {
        int count = 0;

        for (String[] person : map.values()) {
            if (person[1].equals(firstName)) {
                count++;
            }
        }

        return count;
    }

    public int getSameLastNameCount(HashMap<Integer, String[]> map, String lastName) {
        int count = 0;

        for (String[] person : map.values()) {
            if (person[0].equals(lastName)) {
                count++;
            }
        }

        return count;
    }
}