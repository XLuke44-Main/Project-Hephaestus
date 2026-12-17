package org.bukkit.inventory;

import org.bukkit.Material;
import org.bukkit.material.MaterialData;

import java.util.HashMap;

public class ShapedRecipe implements Recipe {
    private ItemStack output;
    private String[] rows;
    private HashMap<Character, MaterialData> ingredients = new HashMap<Character, MaterialData>();

    public ShapedRecipe(ItemStack result) {
        this.output = result;
    }

    public ShapedRecipe shape(String... shape) {
        if (shape == null || shape.length > 3 || shape.length < 1) {
            throw new IllegalArgumentException("Crafting recipes should be 1, 2, or 3 rows.");
        }
        for (String row : shape) {
            if (row == null || row.length() > 3 || row.length() < 1) {
                throw new IllegalArgumentException("Crafting rows should be 1, 2, or 3 characters.");
            }
        }
        this.rows = shape;

        HashMap<Character, MaterialData> ingredientsTemp = this.ingredients;

        this.ingredients = new HashMap<Character, MaterialData>();
        for (char key : ingredientsTemp.keySet()) {
            try {
                setIngredient(key, ingredientsTemp.get(key));
            } catch (IllegalArgumentException e) {}
        }
        return this;
    }

    public ShapedRecipe setIngredient(char key, MaterialData ingredient) {
        if (!hasKey(key)) {
            throw new IllegalArgumentException("Symbol " + key + " does not appear in the shape.");
        }
        ingredients.put(key, ingredient);
        return this;
    }

    public ShapedRecipe setIngredient(char key, Material ingredient) {
        return setIngredient(key, ingredient, 0);
    }

    public ShapedRecipe setIngredient(char key, Material ingredient, int raw) {
        MaterialData data = ingredient.getNewData((byte) raw);

        if (data == null) {
            data = new MaterialData(ingredient, (byte) raw);
        }
        return setIngredient(key, data);
    }

    private boolean hasKey(char c) {
        String key = Character.toString(c);

        for (String row : rows) {
            if (row.contains(key)) {
                return true;
            }
        }
        return false;
    }

    public HashMap<Character, MaterialData> getIngredientMap() {
        return ingredients;
    }

    public String[] getShape() {
        return rows;
    }

    public ItemStack getResult() {
        return output;
    }
}
