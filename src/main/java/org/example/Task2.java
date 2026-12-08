package org.example;

import java.util.Scanner;

public class Task2 {

    // Внутренний класс для нашего собственного дека символов
    static class CharDeque {
        private char[] data; // Массив для хранения символов
        private int head;    // Индекс начала (откуда забираем слева)
        private int tail;    // Индекс конца (куда добавляем справа)
        private int size;    // Текущее количество элементов

        // создаем дек с начальной емкостью
        public CharDeque(int capacity) {
            data = new char[capacity];
            head = 0;
            tail = 0;
            size = 0;
        }

        // Добавить символ в конец
        public void addLast(char c) {
            data[tail] = c;
            tail = (tail + 1) % data.length; // Зацикливаем индекс
            size++;
        }

        // Забрать символ из начала
        public char removeFirst() {
            if (isEmpty()) throw new IllegalStateException("Дек пуст!");
            char c = data[head];
            head = (head + 1) % data.length; // Сдвигаем начало
            size--;
            return c;
        }

        // Забрать символ с конца
        public char removeLast() {
            if (isEmpty()) throw new IllegalStateException("Дек пуст!");
            tail = (tail - 1 + data.length) % data.length; // Сдвигаем конец назад
            char c = data[tail];
            size--;
            return c;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Читаем строку целиком
        String input = sc.nextLine();

        // Выводим результат проверки
        if (isPalindrome(input)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }

    // Метод проверки на палиндром
    public static boolean isPalindrome(String str) {
        // 1. Убираем пробелы и приводим к нижнему регистру
        StringBuilder cleaned = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!Character.isWhitespace(c)) { // Игнорируем пробелы
                cleaned.append(Character.toLowerCase(c)); // Приводим к нижнему регистру
            }
        }

        String s = cleaned.toString();
        int n = s.length();

        // Если пустая строка — это палиндром
        if (n == 0) return true;

        // 2. Кладем все символы в наш дек
        CharDeque deque = new CharDeque(n);
        for (int i = 0; i < n; i++) {
            deque.addLast(s.charAt(i));
        }

        // 3. Сравниваем символы с концов
        while (deque.size() > 1) {
            char left = deque.removeFirst(); // Берем слева
            char right = deque.removeLast(); // Берем справа

            // Если символы не равны — это не палиндром
            if (left != right) {
                return false;
            }
        }

        return true;
    }
}