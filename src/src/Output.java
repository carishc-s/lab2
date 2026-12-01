package src;

import java.util.List;

public class Output {

    public void showResults(List<Wikipedia> articles) {
        if (articles == null || articles.isEmpty()) {
            System.out.println("По вашему запросу ничего не найдено. Попробуйте ввести другой запрос.");
            return;
        }

        System.out.println("\nРезультаты поиска:");
        int number = 1;
        for (Wikipedia article : articles) {
            System.out.println(number + ". " + article.getTitle());
            number++;
        }
    }
}