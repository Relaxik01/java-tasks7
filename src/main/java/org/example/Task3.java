package org.example;

public class Task3 {
    private final int[] data; // Массив для хранения элементов
    private int topIndex;     // Индекс верхушки стека (-1, если пусто)
    private final int capacity;

    // по умолчанию ёмкость 1000
    public Task3() {
        this(1000);
    }

    // Конструктор с заданной ёмкостью
    public Task3(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.topIndex = -1; // Стек пуст
    }

    // Добавить элемент
    public void push(int value) {
        if (topIndex + 1 >= capacity) {
            throw new IllegalStateException("Переполнение стека");
        }
        topIndex++;
        data[topIndex] = value;
    }

    // Удалить и вернуть верхний элемент
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }
        int value = data[topIndex];
        topIndex--;
        return value;
    }

    // Посмотреть верхний элемент (не удаляя)
    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }
        return data[topIndex];
    }

    // Получить размер
    public int size() {
        return topIndex + 1;
    }

    // Проверить, пуст ли стек
    public boolean isEmpty() {
        return topIndex == -1;
    }
}