package Service;

import GSON.Ingredient.IngredientsList;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class IngredientService {

    public IngredientService() {}

    // Получить список хешей ингридиентов
    public IngredientsList getListOfHashIdsOfIngredients(int count) {
        Response response = given()
                .when()
                .get("/api/ingredients");

        List<String> ids = response.jsonPath().getList("data._id");
        List<String> subList = ids.subList(0, count);

        return new IngredientsList(subList);
    }
}