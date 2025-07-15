public class Product {
    private String title;
    private String productionDate;
    private String producer;
    private String country;
    private int price;
    private boolean status;

    public Product(String title, String productionDate, String producer, String country, int price, boolean status) {
        this.title = title;
        this.productionDate = productionDate;
        this.producer = producer;
        this.country = country;
        this.price = price;
        this.status = status;
    }

    public void info() {
        System.out.println("Товар: " + title + ", дата производства: " + productionDate + ", производитель: " +
                producer + ", страна происхождения: " + country + ", цена: " + price +
                ", состояние бронирования покупателем: " + status);
    }

    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Apple iPhone 16 Pro Max", "15.01.2025",
                "Apple Inc.", "USA", 6199, true);
        productsArray[2] = new Product("Xiaomi Mi Band 9", "10.03.2025",
                "Xiaomi Tech", "China", 199, false);
        productsArray[3] = new Product("Apple iPhone 15", "26.02.2024",
                "Apple Inc.", "USA", 3200, false);
        productsArray[4] = new Product("Huawei P70 Ultra", "21.02.2025",
                "Huawei Technologies", "China", 4099, true);
        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].info();
        }
    }
}
