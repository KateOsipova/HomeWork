public class Park {
    public class Attractions {
        String name;
        String workTime;
        int price;

        public Attractions(String name, String workTime, int price) {
            this.name = name;
            this.workTime = workTime;
            this.price = price;
        }

        public void info() {
            System.out.println("Аттракцион: " + name + ". Время работы: " + workTime + ". Стоимость, руб : " + price + ".");
        }
    }

    public static void main(String[] args) {
        Attractions attraction1 = new Park().new Attractions("Колесо обозрения", "10:00 - 20:00", 6);
        Attractions attraction2 = new Park().new Attractions("Американские горки", "12:00 - 22:00", 8);
        attraction1.info();
        attraction2.info();
    }
}
