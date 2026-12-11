import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("ЛР 6: Статический полиморфизм");
        Author author = new Author("Дж. Роулинг");

        System.out.println("\n1. Работа с классом Price");
        Price basePrice = new Price(1000, 50);
        Price tax = new Price(200, 0);
        
        Price total = basePrice.plus(tax);
        Price totalWithCopies = total.times(3);
        
        System.out.println("Базовая цена: " + basePrice);
        System.out.println("Цена с налогом: " + total);
        System.out.println("За 3 шт: " + totalWithCopies);
        
        if (basePrice.compareTo(tax) < 0) {
            System.out.println("Базовая цена дешевле налога");
        } else {
            System.out.println("Налог дешевле базовой цены (compareTo работает!)");
        }

        System.out.println("\n2. Перегрузка методов");
        BaseProduct p1 = new PaperBook("Гарри Поттер", author, 1000.0, 5);
        BaseProduct p2 = new EBook("Ведьмак (электронный)", author, 500.0, 2.5);
        
        List<BaseProduct> shop = new ArrayList<>();
        shop.add(p1);
        shop.add(p2);

        BaseProduct foundByTitle = Utils.find(shop, "Гарри Поттер");
        BaseProduct foundById = Utils.find(shop, 2);       
        
        if (foundByTitle != null) System.out.println("Найдено по названию: " + foundByTitle.describe());
        if (foundById != null) System.out.println("Найдено по ID: " + foundById.describe());

        System.out.println("\n3. Обобщенный метод");
        System.out.println("Процент (Integer): " + Utils.calculatePercent(3, 12) + "%");
        System.out.println("Процент (Double):  " + Utils.calculatePercent(1.5, 6.0) + "%");

        System.out.println("\n4. Обобщенный класс Catalog");
        Catalog<PaperBook> paperBooks = new Catalog<>();
        paperBooks.add((PaperBook) p1); 
        
        Catalog<BaseProduct> generalCatalog = new Catalog<>();
        generalCatalog.add(p2);

        System.out.println("Каталог бумажных книг до переноса:");
        paperBooks.printAll();
        paperBooks.transferTo(generalCatalog);

        System.out.println("Общий каталог после переноса:");
        generalCatalog.printAll();
    }
}

