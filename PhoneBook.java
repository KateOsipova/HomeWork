import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, List<Integer>> phoneBook = new HashMap<>();

    public void add(String name, Integer phoneNumber) {
        if (!phoneBook.containsKey(name)) {
            phoneBook.put(name, new ArrayList<>());
        }
        phoneBook.get(name).add(phoneNumber);
    }

    public List<Integer> get(String name) {
        if (phoneBook.containsKey(name)) {
            return phoneBook.get(name);
        } else {
            return null;
        }
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Петров", 123);
        phoneBook.add("Петров", 345);
        phoneBook.add("Иванов", 678);
        System.out.println("Номера телефонов Петровых: " + phoneBook.get("Петров"));
        System.out.println("Номера телефонов Ивановых: " + phoneBook.get("Иванов"));
        System.out.println("Номера телефонов Алексеевых: " + phoneBook.get("Алексеев"));
    }
}