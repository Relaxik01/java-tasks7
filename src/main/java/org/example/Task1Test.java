package org.example;

public class Task1Test {

    // Функция-помощник для проверки условий
    static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("[OK] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
        }
    }

    public static void main(String[] args) {
        System.out.println("Начинаем тестирование Task1 (LinkedIntDeque)");

        // 1. Проверка пустого состояния
        Task1 deque = new Task1();
        check(deque.isEmpty() == true, "Новый дек пуст");
        check(deque.size() == 0, "Размер нового дека равен 0");

        // 2. Проверка исключений на пустом деке
        try {
            deque.getFirst();
            check(false, "getFirst() на пустом деке должен бросать исключение");
        } catch (IllegalStateException e) {
            check(true, "getFirst() на пустом деке бросил IllegalStateException");
        }

        try {
            deque.removeLast();
            check(false, "removeLast() на пустом деке должен бросать исключение");
        } catch (IllegalStateException e) {
            check(true, "removeLast() на пустом деке бросил IllegalStateException");
        }

        // 3. Тест добавления и просмотра
        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);

        check(deque.size() == 3, "Размер дека после 3 добавлений равен 3");
        check(deque.getFirst() == 5, "Первый элемент (5)");
        check(deque.getLast() == 20, "Последний элемент (20)");

        // 4. Тест FIFO (First-In-First-Out) для очереди
        deque.addLast(30); // [5, 10, 20, 30]
        int fifoVal = deque.removeFirst(); // Должно вернуть 5
        check(fifoVal == 5, "FIFO: удален первый добавленный элемент (5)");

        // 5. Тест LIFO (Last-In-First-Out) для стека
        int lifoVal = deque.removeLast(); // Должно вернуть 30
        check(lifoVal == 30, "LIFO: удален последний добавленный элемент (30)");

        // 6. Проверка граничных состояний
        // Осталось [10, 20]
        deque.removeFirst(); // Удаляем 10
        deque.removeLast();  // Удаляем 20
        check(deque.isEmpty() == true, "Дек снова пуст после удаления всех элементов");

        // 7. Смешанный тест для уверенности
        deque.addLast(100);
        deque.addFirst(50);
        // [50, 100]
        check(deque.toString().equals("[50, 100]"), "Смешанный тест порядка элементов");

        System.out.println("--- Тестирование завершено ---");
    }
}