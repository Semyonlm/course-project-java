import java.util.function.Function;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void applyDiscount(double basePrice, Function<Double, Double> discountRule) {
        double finalPrice = discountRule.apply(basePrice);
        System.out.printf("Базовая цена: %.2f руб. -> Итоговая: %.2f руб.%n", basePrice, finalPrice);
    }

    public static void main(String[] args) {
        System.out.println("ЛР 7: Коллекции, Stream API и Лямбды");
        Author author = new Author("Дж. Роулинг");

        System.out.println("\n1. Function и Лямбды");
        double price = 1000.0;
        
        Function<Double, Double> noDiscount = p -> p;
        Function<Double, Double> studentDiscount = p -> p * 0.85;
        Function<Double, Double> promoCode = p -> Math.max(0.0, p - 100.0);

        System.out.print("Без скидки: ");
        applyDiscount(price, noDiscount);
        System.out.print("Студенческая: ");
        applyDiscount(price, studentDiscount);
        System.out.print("Промокод: ");
        applyDiscount(price, promoCode);

        System.out.println("\n2. Работа с каталогом");
        BaseProduct p1 = new PaperBook("Гарри Поттер", author, 1500.0, 5);
        BaseProduct p2 = new EBook("Ведьмак", author, 500.0, 2.5);
        BaseProduct p3 = new PaperBook("Хоббит", author, 800.0, 0);

        Shop myShop = new Shop();
        myShop.addProduct(p1);
        myShop.addProduct(p2);
        myShop.addProduct(p3);

        myShop.printSortedByPrice();
        myShop.printAvailableProducts();

        System.out.println("Доступных товаров: " + myShop.countAvailableProducts());
        
        BaseProduct expensive = myShop.findMostExpensive();
        if (expensive != null) {
            System.out.println("Самый дорогой товар: " + expensive.getTitle());
        }

        System.out.println("\n3. Sealed Interface (Способы оплаты)");
        Payment pay1 = new Cash(new Price(1500, 0));
        Payment pay2 = new Card(new Price(500, 0), "1234");
        Payment pay3 = new BonusPoints(500);

        myShop.processPayment(pay1);
        myShop.processPayment(pay2);
        myShop.processPayment(pay3);

        System.out.println("\n4. Долги читателей");
        Map<String, Price> debts = new TreeMap<>();
        debts.put("Иванов", new Price(100, 0));
        debts.merge("Петров", new Price(50, 50), Price::plus); 
        
        debts.forEach((name, debt) -> System.out.println("Долг " + name + ": " + debt));
    }
}