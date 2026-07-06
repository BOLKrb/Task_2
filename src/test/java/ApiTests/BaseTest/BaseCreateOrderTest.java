package ApiTests.BaseTest;

import GSON.Ingredient.IngredientsList;
import Service.IngredientService;
import org.junit.jupiter.api.BeforeEach;

public class BaseCreateOrderTest extends BaseTest {

    protected IngredientService ingredientService;

    protected IngredientsList ingredientsList;

    protected String accessToken;

    @BeforeEach
    public void baseOrderSetUp() {
        ingredientService = new IngredientService();

        ingredientsList = ingredientService.getListOfHashIdsOfIngredients(3);

        userService.createUser(userData);

        accessToken = userService.getUserAccessToken(userCredentials);
    }
}
