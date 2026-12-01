package src;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.List;

public class Parser {

    private final Gson gson = new Gson();

    public List<Wikipedia> parseResponse(String jsonResponse) {
        List<Wikipedia> articlesList = new ArrayList<>();

        if (jsonResponse == null || jsonResponse.isBlank()) {
            return articlesList;
        }

        JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
        JsonObject queryObj = jsonObject.getAsJsonObject("query");

        if (queryObj == null) {
            return articlesList;
        }

        JsonArray searchArray = queryObj.getAsJsonArray("search");
        if (searchArray == null) {
            return articlesList;
        }

        for (JsonElement element : searchArray) {
            Wikipedia article = gson.fromJson(element, Wikipedia.class);
            articlesList.add(article);
        }

        return articlesList;
    }
}