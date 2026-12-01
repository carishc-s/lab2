package src;

import java.awt.Desktop;
import java.net.URI;

public class Open {
    private static final String ARTICLE_URL = "https://ru.wikipedia.org/w/index.php?curid=";

    public void openArticleByPageId(int pageid) throws Exception {
        String fullUrl = ARTICLE_URL + pageid;

        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(fullUrl));
            System.out.println("Ссылка успешно передана в браузер.");
        } else {
            System.out.println("Не удалось открыть браузер автоматически.");
            System.out.println("Откройте ссылку вручную: " + fullUrl);
        }
    }
}