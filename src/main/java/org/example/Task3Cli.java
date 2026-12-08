package org.example;

import java.util.Scanner;

public class Task3Cli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Task3 stack = new Task3(1000); // Ёмкость 1000 по условию

        // Читаем строки до EXIT
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim(); // Убираем пробелы по краям

            // Пустую строку просто пропускаем
            if (line.isEmpty()) continue;

            // Разбиваем строку на части по пробелам
            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase(); // Команда нечувствительна к регистру

            // Обрабатываем команды
            if (command.equals("EXIT")) {
                break; // Выход из программы
            }
            else if (command.equals("PUSH")) {
                // Проверяем, что аргумент ровно один и это целое число
                if (parts.length != 2) {
                    System.out.println("ERROR");
                    continue;
                }
                try {
                    int value = Integer.parseInt(parts[1]);
                    stack.push(value);
                    // Успешный PUSH ничего не выводит
                } catch (NumberFormatException e) {
                    System.out.println("ERROR"); // Не число
                } catch (IllegalStateException e) {
                    System.out.println("ERROR"); // Переполнение
                }
            }
            else if (command.equals("POP")) {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                    continue;
                }
                try {
                    System.out.println(stack.pop());
                } catch (IllegalStateException e) {
                    System.out.println("ERROR"); // Пусто
                }
            }
            else if (command.equals("TOP")) {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                    continue;
                }
                try {
                    System.out.println(stack.top());
                } catch (IllegalStateException e) {
                    System.out.println("ERROR"); // Пусто
                }
            }
            else if (command.equals("SIZE")) {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                    continue;
                }
                System.out.println(stack.size());
            }
            else if (command.equals("EMPTY")) {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                    continue;
                }
                System.out.println(stack.isEmpty() ? "YES" : "NO");
            }
            else {
                // Неизвестная команда
                System.out.println("ERROR");
            }
        }
        sc.close();
    }
}