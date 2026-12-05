import java.util.ArrayList;
import java.util.Collections;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        lab-05
        System.out.println("ЛР 5: Полиморфизм и исключения");
        Author author = new Author("Дж. Роулинг");

        System.out.println("\n1. Раннее и позднее связывание");
        BaseProduct product = new PaperBook("Гарри Поттер", author, 1000.0, 2);
        
        System.out.println("Раннее связывание (getKind): " + product.getKind());
        System.out.println("Позднее связывание (describe): " + product.describe());

        System.out.println("\n2. Проверка типа instanceof");
        if (product instanceof Sellable) {
            System.out.println("Объект реализует Sellable, его можно продать.");
        }

        System.out.println("\n3. Демонстрация исключений и finally");
        Sellable item = (Sellable) product;
        
        try {
            System.out.println("Пытаемся продать 1 шт...");
            item.sell(1);
            
            System.out.println("Пытаемся продать еще 2 шт...");
            item.sell(2);
        } catch (OutOfStockException e) {
            System.out.println("Ошибка магазина: " + e.getMessage());
        } finally {
            System.out.println("Журнал: попытка продажи завершена.");
        }

        System.out.println("\n4. Динамическое конфигурирование");
        BaseProduct ebook = new EBook("Гарри Поттер (электронная)", author, 500.0, 2.5);
        Sale sale = new Sale(ebook, new NoDiscount());
        sale.printFinalPrice();

        sale.setPolicy(new StudentDiscount());
        sale.printFinalPrice();

        System.out.println("\n5. Стандартный интерфейс Comparable");
        List<PaperBook> books = new ArrayList<>();
        books.add(new PaperBook("Ведьмак", author, 800.0, 5));
        books.add(new PaperBook("Алхимик", author, 600.0, 3));
        
        System.out.println("До сортировки:");
        for (var b : books) System.out.println(" - " + b.getTitle());
        
        Collections.sort(books);
        
        System.out.println("После сортировки (по алфавиту):");
        for (var b : books) System.out.println(" - " + b.getTitle());
    }
}

