public class FoodCompartment extends Compartment{
    private final String[] meals = {"Космические котлеты", "Космический кисель", "Космическое картофельное пюре", "Космическое мороженое", "Космические сосиски", "Космический суп-рассольник", "Космические голубцы", "Космический кисель из яблок"};
    private final int[] foodSupply = {15, 5, 15, 10, 15, 20, 15, 5};
    private final int[] satiety = {40, 10, 30, 15, 35, 30, 40, 10};
    public int getFoodSupply() {
        int allFoodNumber = 0;
        for (int i = 0; i < foodSupply.length; i++) {
            allFoodNumber += foodSupply[i];
        }
        return allFoodNumber;
    }

    public void spoilFood(boolean fridgeWorking) {
        if (!fridgeWorking) {
            for (int i = 0; i < foodSupply.length; i ++) {
                if (foodSupply[i] > 0) {
                    foodSupply[i] -= 1 ;
                }
            }
        }
    }

    public String getMealName(int mealId) {
        return meals[mealId];
    }

    public int getSatiety(int mealId) {
        return satiety[mealId];
    }

    public boolean hasFood() {
        for (int i = 0; i < foodSupply.length; i++) {
            if (foodSupply[i] > 0) {
                return true;
            }
        }
        return false;
    }

    public int takePortion() {
        if (!hasFood()) {
            return -1;
        }
        int mealId = (int) (Math.random() * foodSupply.length);
        while (foodSupply[mealId] <= 0) {
            mealId = (int) (Math.random() * foodSupply.length);
        }
        foodSupply[mealId] -= 1;
        return mealId;
    }

    @Override
    public String getStatus() {
        String result = "Пищевой отсек: осталось " + getFoodSupply() + " порций еды\n";
        for (int i = 0; i < meals.length; i++) {
            result += meals[i] + ": " + foodSupply[i] + ".\n";
        }
        return result;
    }

    @Override
    public String toString() {
        return getStatus();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        FoodCompartment other = (FoodCompartment) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }
}
