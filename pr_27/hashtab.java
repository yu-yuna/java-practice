package pr_27;

import java.util.LinkedList;

public class hashtab {
    private static final int TABLE_SIZE = 16;
    private LinkedList<Entry>[] table;

    private static class Entry {
        String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    @SuppressWarnings("unchecked")
    public void hashtabInit() {
        table = new LinkedList[TABLE_SIZE];

        for (int i = 0; i < TABLE_SIZE; i++) {
            table[i] = new LinkedList<>();
        }
    }

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), TABLE_SIZE);
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);

        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        table[index].add(new Entry(key, value));
    }

    public String hashtabLookup(String key) {
        int index = hashtabHash(key);

        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);

        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                table[index].remove(entry);
                return true;
            }
        }

        return false;
    }

    public void printTable() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            if (!table[i].isEmpty()) {
                System.out.print(i + ": ");

                for (Entry entry : table[i]) {
                    System.out.print(
                            "[" + entry.key + " = " + entry.value + "] ");
                }

                System.out.println();
            }
        }
    }
}