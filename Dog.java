public class Dog extends Animal {
    private static int countDog = 0;

    public Dog(String name) {
        super(name);
        countDog++;
    }

    @Override
    void run(int length) {
        if (length > 0 && length <= 500) {
            super.run(length);
        } else {
            System.out.println(name + " не смог пробежать " + length + " м.");
        }
    }

    @Override
    void swim(int length) {
        if (length > 0 && length <= 10) {
            super.swim(length);
        } else {
            System.out.println(name + " устал, больше не может плыть.");
        }
    }

    public static int getCountDog() {
        return countDog;
    }
}
