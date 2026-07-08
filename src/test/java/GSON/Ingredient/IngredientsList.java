package GSON.Ingredient;

import java.util.List;

public class IngredientsList {

    private List<String> ingredients;

    public IngredientsList(List<String> ingredients){
        this.ingredients = ingredients;
    }

    public IngredientsList() {}

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }
}
