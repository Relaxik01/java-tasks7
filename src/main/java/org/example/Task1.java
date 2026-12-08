package org.example;

public class Task1 {

    // Внутренний класс для ячейки нашего списка
    private static class Node {
        int value;      // Значение, которое хранится в узле
        Node prev;      // Ссылка на предыдущий узел
        Node next;      // Ссылка на следующий узел

        Node(int value) {
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head; // Указатель на начало (первый элемент)
    private Node tail; // Указатель на конец (последний элемент)
    private int size;  // Сколько элементов сейчас в деке

    // создаем пустой дек
    public Task1() {
        head = null;
        tail = null;
        size = 0;
    }

    // Возвращает количество элементов
    public int size() {
        return size;
    }

    // Проверяет, пуст ли дек
    public boolean isEmpty() {
        return size == 0;
    }

    // Добавление в начало (O(1))
    public void addFirst(int value) {
        Node newNode = new Node(value); // Создаем новый узел
        if (isEmpty()) {
            // Если дек пуст, новый узел становится и началом, и концом
            head = newNode;
            tail = newNode;
        } else {
            // Иначе новый узел встает перед текущим head
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // Добавление в конец (O(1))
    public void addLast(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            // Новый узел встает после текущего tail
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Просмотр первого элемента (O(1))
    public int getFirst() {
        if (isEmpty()) {
            // пустое чтение вызывает исключение
            throw new IllegalStateException("Дек пуст, нечего смотреть!");
        }
        return head.value; // Берем значение из начала
    }

    // Просмотр последнего элемента (O(1))
    public int getLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Дек пуст, нечего смотреть!");
        }
        return tail.value; // Берем значение из конца
    }

    // Удаление с начала (O(1))
    public int removeFirst() {
        if (isEmpty()) {
            // пустое удаление вызывает исключение
            throw new IllegalStateException("Дек пуст, нечего удалять!");
        }
        int value = head.value; // Запоминаем значение, которое будем удалять
        head = head.next;       // Сдвигаем начало на следующий узел

        if (head == null) {
            // Если после сдвига список стал пустым, обнуляем и конец
            tail = null;
        } else {
            // Иначе у нового начала обнуляем ссылку назад
            head.prev = null;
        }
        size--; // Уменьшаем счетчик
        return value; // Возвращаем удаленное значение
    }

    // Удаление с конца (O(1))
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Дек пуст, нечего удалять!");
        }
        int value = tail.value; // Запоминаем значение
        tail = tail.prev;       // Сдвигаем конец на предыдущий узел

        if (tail == null) {
            // Если список стал пустым, обнуляем и начало
            head = null;
        } else {
            // Иначе у нового конца обнуляем ссылку вперед
            tail.next = null;
        }
        size--;
        return value;
    }

    // Вспомогательный метод для тестов (вывод всего дека)
    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}