public class Bowl {
    private int foodCount;

    public Bowl(int foodCount) {
        this.foodCount = foodCount;
    }

    public int getFoodCount() {
        return foodCount;
    }

    public void eat(int foodCount) {
        this.foodCount -= foodCount;
    }

    public void addFood(int foodCount) {
        if (foodCount > 0) {
            this.foodCount += foodCount;
        }
    }
}
