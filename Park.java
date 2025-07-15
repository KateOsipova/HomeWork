public class Park {
    private String name;
    private String workTime;

    public Park(String name, String workTime) {
        this.name = name;
        this.workTime = workTime;
    }

    public String getName() {
        return name;
    }

    public String getWorkTime() {
        return workTime;
    }

    public class Attractions {
        private String name;
        private String workTime;
        private int price;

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
        Park park1 = new Park("Парк Горького", "8:00 - 24:00");
        Park park2 = new Park("Парк Челюскинцев", "8:00 - 24:00");
        Attractions attraction1 = park1.new Attractions("Колесо обозрения", "10:00 - 20:00", 6);
        Attractions attraction2 = park2.new Attractions("Американские горки", "12:00 - 22:00", 8);
        System.out.println(park1.getName() + " работает " + park1.getWorkTime() + ".");
        System.out.println(park2.getName() + " работает " + park2.getWorkTime() + ".");
        attraction1.info();
        attraction2.info();
    }
}
