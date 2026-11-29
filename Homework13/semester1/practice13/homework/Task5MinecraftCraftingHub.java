package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

public class Task5MinecraftCraftingHub {
    static abstract class GameItem {
        private String id;
        private String name;
        private double unitWeight;
        GameItem(String id,String name,double unitWeight){
            this.id=id;
            this.name=name;
            this.unitWeight=unitWeight;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        double getUnitWeight() {
            return unitWeight;
        }

        abstract String getCategory();
    }
    static class ResourceItem extends GameItem{
        ResourceItem(String id,String name,double unitWeight){
            super(id, name, unitWeight);
        }
        String getCategory(){
            return "ресурс";
        }
    }
    static class CraftedItem extends GameItem{
        int power;
        int getPower(){
            return power;
        }
        CraftedItem(int power,String id,String name,double unitWeight){
            super(id, name, unitWeight);
            this.power=power;
        }
        String getCategory(){
            return "спорядження";
        }
    }
        static class Recipe{
            String recipeId;
            private CraftedItem result;
            Recipe(String recipeId,CraftedItem result){
                this.recipeId=recipeId;
                this.result=result;
            }
            public String getRecipeId(){
                return recipeId;
            }
        CraftedItem getResult() {
            return result;
        }
        private HashMap<String, Integer> ingredients = new HashMap<>();
        void addIngredient(String itemId, int qty){
            if (itemId != null && !itemId.isBlank() && qty > 0){
                ingredients.put(itemId,qty);
            }
        }
        HashMap<String, Integer> getIngredientsCopy(){
            return new HashMap<>(ingredients);
        }
        }
        static class PlayerInventory {
            private HashMap<String, GameItem> catalog= new HashMap<>();
            private HashMap<String, Integer> quantities= new HashMap<>();
            private HashMap<String, Recipe> recipes= new HashMap<>();
            PlayerInventory( HashMap<String, GameItem> catalog, HashMap<String, Integer> quantities, HashMap<String, Recipe> recipes){
                this.catalog=catalog;
                this.quantities=quantities;
                this.recipes=recipes;
            }
            PlayerInventory(){
            }
            HashMap<String, Integer> getQuantitiesCopy(){
                return new HashMap<>(quantities);
            }

            void addItem(GameItem item, int count) {
                if (item == null || count <= 0) {
                    return;
                }
                String id = item.getId();
                catalog.putIfAbsent(id, item);
                quantities.put(id, quantities.getOrDefault(id, 0) + count);
            }

            void registerRecipe(Recipe recipe) {
                if (recipe == null || recipe.getRecipeId() == null || recipe.getRecipeId().isBlank()) {
                    return;
                }
                recipes.put(recipe.getRecipeId(), recipe);
            }

            boolean canCraft(String recipeId) {
                if (recipeId == null || recipeId.isBlank()) {
                    return false;
                }
                Recipe recipe = recipes.get(recipeId);
                if (recipe == null) {
                    return false;
                }
                for (Map.Entry<String, Integer> entry : recipe.getIngredientsCopy().entrySet()) {
                    String ingredientId = entry.getKey();
                    int needed = entry.getValue();
                    int available = quantities.getOrDefault(ingredientId, 0);
                    if (available < needed) {
                        return false;
                    }
                }
                return true;
            }

            boolean craft(String recipeId) {
                if (!canCraft(recipeId)) {
                    return false;
                }
                Recipe recipe = recipes.get(recipeId);
                for (Map.Entry<String, Integer> entry : recipe.getIngredientsCopy().entrySet()) {
                    String ingredientId = entry.getKey();
                    int needed = entry.getValue();
                    int remaining = quantities.getOrDefault(ingredientId, 0) - needed;
                    quantities.put(ingredientId, remaining);
                }
                addItem(recipe.getResult(), 1);
                return true;
            }

            int cleanEmptySlots() {
                int removedCount = 0;
                Iterator<Map.Entry<String, Integer>> iterator = quantities.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<String, Integer> entry = iterator.next();
                    Integer qty = entry.getValue();
                    if (qty == null || qty <= 0) {
                        iterator.remove();
                        removedCount++;
                    }
                }
                return removedCount;
            }

            public HashMap<String, Double> getWeightByCategory() {
                HashMap<String, Double> weightByCategory = new HashMap<>();
                for (Map.Entry<String, Integer> entry : quantities.entrySet()) {
                    String itemId = entry.getKey();
                    int qty = entry.getValue();
                    if (qty <= 0) {
                        continue;
                    }
                    GameItem item = catalog.get(itemId);
                    if (item != null) {
                        String category = item.getCategory();
                        double weight = item.getUnitWeight() * qty;
                        weightByCategory.put(category, weightByCategory.getOrDefault(category, 0.0) + weight);
                    }
                }
                return weightByCategory;
            }
        }
    public static void main(String[] args) {
        PlayerInventory inventory = new PlayerInventory();
        inventory.addItem(new ResourceItem("WOOD", "Деревина", 0.5), 4);
        inventory.addItem(new ResourceItem("IRON", "Залізний злиток", 1.2), 3);
        inventory.addItem(new ResourceItem("COAL", "Вугілля", 0.3), 2);
        CraftedItem sword = new CraftedItem(45, "SWORD" , "Залізний меч", 2.0);
        Recipe swordRecipe = new Recipe("R-SWORD", sword);
        swordRecipe.addIngredient("IRON", 2);
        swordRecipe.addIngredient("WOOD", 1);
        CraftedItem torch = new CraftedItem(10, "TORCH", "Смолоскип", 0.4);
        Recipe torchRecipe = new Recipe("R-TORCH", torch);
        torchRecipe.addIngredient("COAL", 2);
        torchRecipe.addIngredient("WOOD", 1);
        inventory.registerRecipe(swordRecipe);
        inventory.registerRecipe(torchRecipe);
        System.out.println("Крафт R-SWORD (1-й): " + inventory.craft("R-SWORD"));
        System.out.println("Крафт R-SWORD (2-й): " + inventory.craft("R-SWORD"));
        System.out.println("Крафт R-TORCH:       " + inventory.craft("R-TORCH"));
        int removed = inventory.cleanEmptySlots();
        System.out.println("Очищено порожніх слотів: " + removed);

        HashMap<String, Double> weightByCategory = inventory.getWeightByCategory();
        double totalWeight = 0.0;
        for (Map.Entry<String, Double> entry : weightByCategory.entrySet()) {
            System.out.printf("Категорія %s: %.2f кг%n", entry.getKey(), entry.getValue());
            totalWeight += entry.getValue();
        }
        System.out.printf("Загальна вага: %.2f кг%n", totalWeight);
        HashMap<String, Integer> copy = inventory.getQuantitiesCopy();
        int sizeBeforeClear = copy.size();
        copy.clear();
        System.out.printf("Копія до clear(): %d, після clear(): %d, в інвентарі: %d%n",
                sizeBeforeClear, copy.size(), inventory.getQuantitiesCopy().size());
    }

}
