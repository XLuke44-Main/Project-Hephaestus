package org.bukkit.inventory;

import org.bukkit.Material;
import org.bukkit.material.MaterialData;

import java.util.ArrayList;

public class ShapelessRecipe implements Recipe {
    private ItemStack output;
    private ArrayList<MaterialData> ingredients = new ArrayList<MaterialData>();

    public ShapelessRecipe(ItemStack result) {
        this.output = result;
    }

    public ShapelessRecipe addIngredient(MaterialData ingredient) {
        return addIngredient(1, ingredient);
    }

    public ShapelessRecipe addIngredient(Material ingredient) {
        return addIngredient(1, ingredient, 0);
    }

    public ShapelessRecipe addIngredient(Material ingredient, int rawdata) {
        return addIngredient(1, ingredient, rawdata);
    }

    public ShapelessRecipe addIngredient(int count, MaterialData ingredient) {
        if (ingredients.size() + count > 9) {
            throw new IllegalArgumentException("Shapeless recipes cannot have more than 9 ingredients");
        }
        while (count-- > 0) {
            ingredients.add(ingredient);
        }
        return this;
    }

    public ShapelessRecipe addIngredient(int count, Material ingredient) {
        return addIngredient(count, ingredient, 0);
    }

    public ShapelessRecipe addIngredient(int count, Material ingredient, int rawdata) {
        MaterialData data = ingredient.getNewData((byte) rawdata);

        if (data == null) {
            data = new MaterialData(ingredient, (byte) rawdata);
        }
        return addIngredient(count, data);
    }

    public ShapelessRecipe removeIngredient(MaterialData ingredient) {
        this.ingredients.remove(ingredient);
        return this;
    }

    public ItemStack getResult() {
        return output;
    }

    public ArrayList<MaterialData> getIngredientList() {
        return ingredients;
    }
}
