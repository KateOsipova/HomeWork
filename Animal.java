public class Animal {
    protected String name;
    private static int countAnimal = 0;

    public Animal(String name) {
        this.name = name;
        countAnimal++;
    }

    void run(int length) {
        System.out.println(name + " пробежал " + length + " м.");

    }

    void swim(int length) {
        System.out.println(name + " проплыл " + length + " м.");
    }

    public static int getCountAnimal() {
        return countAnimal;
    }
}
