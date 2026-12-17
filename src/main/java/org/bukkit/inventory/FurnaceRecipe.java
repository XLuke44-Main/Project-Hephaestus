package org.bukkit.inventory;

import org.bukkit.Material;
import org.bukkit.material.MaterialData;

public class FurnaceRecipe implements Recipe {
    private ItemStack output;
    private MaterialData ingredient;

    public FurnaceRecipe(ItemStack result, Material source) {
        this(result, source.getNewData((byte) 0));
        if (this.ingredient == null) {
            setInput(new MaterialData(source));
        }
    }

    public FurnaceRecipe(ItemStack result, MaterialData source) {
        this.output = result;
        this.ingredient = source;
    }

    public FurnaceRecipe setInput(MaterialData input) {
        this.ingredient = input;
        return this;
    }

    public FurnaceRecipe setInput(Material input) {
        setInput(input.getNewData((byte) 0));
        if (this.ingredient == null) {
            setInput(new MaterialData(input));
        }
        return this;
    }

    public MaterialData getInput() {
        return (MaterialData) ingredient;
    }

    public ItemStack getResult() {
        return output;
    }
}
