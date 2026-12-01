package src;

import java.util.Scanner;


public class Input {
    private final Scanner scanner = new Scanner(System.in);

    public String readSearchQuery() {
        while (true) {
            System.out.print("Введите запрос для Википедии: ");
            String input = scanner.nextLine();

            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println("Запрос не может быть пустым! Повторите ввод.");
        }
    }


    public int chooseArticleIndex(int maxCount) {
        while (true) {
            System.out.print("\nВведите номер нужной статьи для открытия в браузере (0 для выхода): ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 0 && choice <= maxCount) {
                    return choice;
                }
                System.out.println("Некорректный выбор! Выберите число до " + maxCount + " или 0.");
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите корректное число!");
            }
        }
    }
}