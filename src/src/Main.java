package src;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Поиск по Википедии");

        Input input = new Input();
        Api api = new Api();
        Parser parser = new Parser();
        Output output = new Output();
        Open articleOpener = new Open();

        while (true) {
            try {
                String query = input.readSearchQuery();

                System.out.println("Отправка запроса...");

                String jsonResponse = api.sendSearchQuery(query);
                List<Wikipedia> articles = parser.parseResponse(jsonResponse);

                output.showResults(articles);

                int articleIndex = input.chooseArticleIndex(articles.size());

                if (articleIndex == 0) {
                    System.out.println("Выход из программы.");
                    break;
                }

                Wikipedia selectedArticle = articles.get(articleIndex - 1);

                System.out.println("Открываем статью: \"" + selectedArticle.getTitle() + "\"...");
                articleOpener.openArticleByPageId(selectedArticle.getPageid());

            } catch (Exception e) {
                String errorDetails = (e.getMessage() != null)
                        ? e.getMessage()
                        : e.getClass().getSimpleName();
                System.out.println("\nВНИМАНИЕ! Произошла ошибка: " + errorDetails);
                System.out.println("Проверьте интернет-соединение и попробуйте снова.");
            }
        }
    }
}