package pr_27;

import java.util.PriorityQueue;

public class TestHashtab {
    public static void main(String[] args) {
        testHashTable();
        testPriorityQueue();
    }

    private static void testHashTable() {
        hashtab dictionary = new hashtab();
        dictionary.hashtabInit();

        System.out.println("=== Добавление элементов ===");

        dictionary.hashtabAdd("apple", "Яблоко");
        dictionary.hashtabAdd("banana", "Банан");
        dictionary.hashtabAdd("orange", "Апельсин");
        dictionary.hashtabAdd("grape", "Виноград");
        dictionary.hashtabAdd("lemon", "Лимон");
        dictionary.hashtabAdd("pear", "Груша");
        dictionary.hashtabAdd("peach", "Персик");
        dictionary.hashtabAdd("plum", "Слива");
        dictionary.hashtabAdd("cherry", "Вишня");
        dictionary.hashtabAdd("melon", "Дыня");

        dictionary.printTable();

        System.out.println("\n=== Поиск по ключу ===");

        System.out.println("apple : " + dictionary.hashtabLookup("apple"));
        System.out.println("banana : " + dictionary.hashtabLookup("banana"));
        System.out.println("unknown : " + dictionary.hashtabLookup("unknown"));

        System.out.println("\n=== Изменение значения ===");

        System.out.println("До изменения: "
                + dictionary.hashtabLookup("apple"));

        dictionary.hashtabAdd("apple", "Красное яблоко");

        System.out.println("После изменения: "
                + dictionary.hashtabLookup("apple"));

        System.out.println("\n=== Проверка коллизии ===");

        dictionary.hashtabAdd("Aa", "Первое значение");
        dictionary.hashtabAdd("BB", "Второе значение");

        System.out.println("Aa : " + dictionary.hashtabLookup("Aa"));
        System.out.println("BB : " + dictionary.hashtabLookup("BB"));

        System.out.println("\n=== Удаление ===");

        System.out.println("До удаления: "
                + dictionary.hashtabLookup("banana"));

        dictionary.hashtabDelete("banana");

        System.out.println("После удаления: "
                + dictionary.hashtabLookup("banana"));

        System.out.println("\n=== Итоговая таблица ===");

        dictionary.printTable();
    }

    private static void testPriorityQueue() {
        System.out.println("\n=== PriorityQueue ===");

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        queue.add(45);
        queue.add(12);
        queue.add(78);
        queue.add(3);
        queue.add(56);
        queue.add(21);
        queue.add(90);
        queue.add(8);
        queue.add(34);
        queue.add(17);

        System.out.println("Добавлено 10 элементов.");

        System.out.println("Извлечение 5 элементов:");

        for (int i = 0; i < 5; i++) {
            System.out.println(queue.poll());
        }
    }
}