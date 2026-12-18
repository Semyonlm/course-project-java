import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Shop {
    private final List<BaseProduct> catalog = new ArrayList<>();
    private final Map<Integer, BaseProduct> catalogById = new TreeMap<>();

    public void addProduct(BaseProduct product) {
        catalog.add(product);
        catalogById.put(product.getId(), product);
    }

    public List<BaseProduct> getCatalog() {
        return catalog;
    }
    public void printSortedByPrice() {
        System.out.println("Каталог, отсортированный по цене");
        catalog.stream()
               .sorted(Comparator.comparingDouble(BaseProduct::getPrice))
               .forEach(p -> System.out.println(p.getTitle() + " : " + p.getPrice() + " руб."));
    }
    public void printAvailableProducts() {
        System.out.println("Доступные к продаже товары (Фильтрация)");
        catalog.stream()
               .filter(item -> {
                   if (item instanceof Sellable s) {
                       return s.isAvailable();
                   }
                   return false;
               })
               .forEach(p -> System.out.println(p.getTitle()));
    }
    public long countAvailableProducts() {
        return catalog.stream()
               .filter(item -> item instanceof Sellable s && s.isAvailable())
               .count();
    }
    public BaseProduct findMostExpensive() {
        return catalog.stream()
               .max(Comparator.comparingDouble(BaseProduct::getPrice))
               .orElse(null);
    }
    public void processPayment(Payment payment) {
        if (payment instanceof Cash c) {
            System.out.println("Оплачено наличными: " + c.amount());
        } else if (payment instanceof Card c) {
            System.out.println("Оплачено картой *" + c.lastDigits() + ": " + c.amount());
        } else if (payment instanceof BonusPoints b) {
            System.out.println("Списано бонусов: " + b.points());
        }
    }
}