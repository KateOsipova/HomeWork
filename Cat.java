public class Cat extends Animal {
    private static int countCat = 0;
    private boolean satiation = false;

    public Cat(String name) {
        super(name);
        countCat++;
    }

    @Override
    void run(int length) {
        if (length > 0 && length <= 200) {
            super.run(length);
        } else {
            System.out.println(name + " не может пробежать " + length + " м.");
        }
    }

    @Override
    void swim(int length) {
        System.out.println(name + " не умеет плавать.");
    }

    public static int getCountCat() {
        return countCat;
    }

    void eat(Bowl bowl, int foodCount) {
        if (bowl.getFoodCount() < foodCount) {
            System.out.println("Недостаточно еды. " + "Кот " + name + " голоден.");
        } else {
            bowl.eat(foodCount);
            satiation = true;
            System.out.println("Кот " + name + " сыт.");
        }
    }
}
