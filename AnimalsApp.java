public class AnimalsApp {
    public static void main(String[] args) {
        Cat cat = new Cat("Барсик");
        Dog dog = new Dog("Барбос");
        cat.run(88);
        dog.run(4000);
        cat.swim(56);
        dog.swim(90);
        System.out.println("Создано котов: " + Cat.getCountCat());
        System.out.println("Создано собак: " + Dog.getCountDog());
        System.out.println("Создано животных: " + Animal.getCountAnimal());
        Cat[] cats = new Cat[3];
        cats[0] = new Cat("Мурзик");
        cats[1] = new Cat("Пушок");
        cats[2] = new Cat("Тига");
        Bowl bowl = new Bowl(10);

        cats[0].eat(bowl, 5);
        cats[1].eat(bowl, 3);
        cats[2].eat(bowl, 7);

        bowl.addFood(50);
        cats[2].eat(bowl, 40);
    }
}
