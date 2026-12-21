import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class Main {
    private static final BufferedReader IN =
            new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));

    private static PrintStream out = System.out;

    public static void main(String[] args) {
        PrintStream utf8 = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        System.setOut(utf8);
        System.setErr(utf8);
        out = utf8;

        Shop shop = new Shop();
        Administrator admin = new Administrator("Администратор", shop);

        Author tolkien = new Author("J.R.R. Tolkien");
        Genre fantasy = new Genre("Fantasy");
        Genre sciFi = new Genre("Sci-Fi");

        shop.addProduct(new PaperBook("The Hobbit", tolkien, fantasy, Price.ofRubles(800), 5));
        shop.addProduct(new EBook("The Lord of the Rings", tolkien, fantasy, Price.ofRubles(500), 2.5));
        shop.addProduct(new PaperBook("Dune", new Author("F. Herbert"), sciFi, Price.ofRubles(1000), 2));
        shop.addProduct(new AudioBook("The Silmarillion", tolkien, fantasy, Price.ofRubles(700), 600, "Narrator"));

        Reader currentReader = null;

        while (true) {
            out.println("\n================ ГЛАВНОЕ МЕНЮ ================");
            out.println("1. Войти как читатель");
            out.println("2. Войти как администратор");
            out.println("0. Выход");

            int choice = readInt("Выбор: ", 0, 2);
            if (choice == 0) {
                out.println("Выход из программы");
                break;
            }

            if (choice == 1) {
                if (currentReader == null) {
                    String name = readString("Введите ваше имя: ");
                    currentReader = new Reader(name);
                    out.println("Читатель \"" + name + "\" создан");
                }
                menuReader(shop, currentReader);
            } else {
                menuAdmin(shop, admin);
            }
        }
    }

    private static void menuReader(Shop shop, Reader reader) {
        while (true) {
            out.println("\n========== МЕНЮ ЧИТАТЕЛЯ ==========");
            out.println("1. Просмотреть каталог");
            out.println("2. Просмотреть доступные книги");
            out.println("3. Отсортировать по цене");
            out.println("4. Найти книгу по названию");
            out.println("5. Оценить книгу");
            out.println("6. Добавить книгу в избранное");
            out.println("7. Указать любимый жанр");
            out.println("8. Купить книгу");
            out.println("9. Показать состояние и рекомендации");
            out.println("10. Показать скидки для книги");
            out.println("11. Назад в главное меню");

            int choice = readInt("Выбор: ", 1, 11);
            switch (choice) {
                case 1 -> shop.printCatalog();
                case 2 -> shop.printAvailable();
                case 3 -> shop.printSortedByPrice();
                case 4 -> {
                    String title = readString("Введите название: ");
                    Optional<BaseProduct> book = shop.find(title);
                    if (book.isPresent()) {
                        out.println("Найдено: " + book.get().describe());
                    } else {
                        out.println("Книга не найдена");
                    }
                }
                case 5 -> actionRateBook(reader, shop);
                case 6 -> actionAddFavorite(reader, shop);
                case 7 -> {
                    String genre = readString("Введите любимый жанр: ");
                    reader.addPreferredGenre(genre);
                }
                case 8 -> actionBuy(reader, shop);
                case 9 -> {
                    shop.buildRecommendations(reader);
                    reader.printStatus();
                }
                case 10 -> actionShowDiscounts(shop);
                case 11 -> {
                    return;
                }
            }
        }
    }

    private static void menuAdmin(Shop shop, Administrator admin) {
        while (true) {
            out.println("\n========== МЕНЮ АДМИНИСТРАТОРА ==========");
            out.println("1. Просмотреть каталог");
            out.println("2. Добавить печатную книгу");
            out.println("3. Добавить электронную книгу");
            out.println("4. Добавить аудиокнигу");
            out.println("5. Изменить наличие книги");
            out.println("6. Снять книгу с продажи");
            out.println("7. Средняя цена по каталогу");
            out.println("8. Назад в главное меню");

            int choice = readInt("Выбор: ", 1, 8);
            switch (choice) {
                case 1 -> shop.printCatalog();
                case 2 -> actionAddPaperBook(admin);
                case 3 -> actionAddEBook(admin);
                case 4 -> actionAddAudioBook(admin);
                case 5 -> actionChangeStock(admin, shop);
                case 6 -> actionWithdraw(admin, shop);
                case 7 -> out.println("Средняя цена: " + shop.averagePrice());
                case 8 -> {
                    return;
                }
            }
        }
    }

    private static void printBooksWithIds(Shop shop) {
        out.println("\n=== Книги в каталоге (ID) ===");
        if (shop.getCatalog().isEmpty()) {
            out.println("  (каталог пуст)");
            return;
        }
        for (BaseProduct b : shop.getCatalog()) {
            out.println("  #" + b.getId()
                    + "  " + b.getTitle()
                    + " [" + b.getFormat() + "]"
                    + "  цена: " + b.getPrice()
                    + (b.isAvailable() ? "" : "  (снята/недоступна)"));
        }
    }

    private static void actionRateBook(Reader reader, Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID книги для оценки (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        Optional<BaseProduct> bookOpt = shop.find(id);
        if (bookOpt.isEmpty()) {
            out.println("Книга не найдена");
            return;
        }
        int rating = readInt("Оценка (1..5): ", 1, 5);
        try {
            reader.rateBook(bookOpt.get(), rating);
        } catch (InvalidRatingException e) {
            out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void actionAddFavorite(Reader reader, Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID книги для избранного (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        Optional<BaseProduct> bookOpt = shop.find(id);
        if (bookOpt.isEmpty()) {
            out.println("Книга не найдена");
            return;
        }
        reader.addToFavorites(bookOpt.get());
    }

    private static void actionBuy(Reader reader, Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID книги для покупки (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        int qty = readInt("Количество: ", 1, 1000);
        try (PurchaseSession session = new PurchaseSession(reader.getName())) {
            shop.sellToReader(reader, id, qty);
        } catch (OutOfStockException e) {
            out.println("Отказ: " + e.getMessage());
        } catch (BookNotFoundException e) {
            out.println("Отказ: " + e.getMessage());
        } catch (Exception e) {
            out.println("Ошибка: " + e.getMessage());
        } finally {
            out.println("Попытка покупки завершена");
        }
    }

    private static void actionShowDiscounts(Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID книги для показа скидок (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        Optional<BaseProduct> bookOpt = shop.find(id);
        if (bookOpt.isEmpty()) {
            out.println("Книга не найдена");
            return;
        }

        BaseProduct book = bookOpt.get();
        Sale sale = new Sale(book, DiscountPolicy.noDiscount());
        out.print("Без скидки: ");
        sale.printFinalPrice();

        sale.setPolicy(DiscountPolicy.studentDiscount());
        out.print("Студенческая: ");
        sale.printFinalPrice();

        sale.setPolicy(DiscountPolicy.promoDiscount(100));
        out.print("Промокод 100 руб: ");
        sale.printFinalPrice();
    }

    private static void actionAddPaperBook(Administrator admin) {
        String title = readString("Название: ");
        String author = readString("Автор: ");
        String genre = readString("Жанр: ");
        Price price = readPrice("Цена:");
        int stock = readInt("Количество на складе: ", 0, 1_000_000);

        admin.addBook(new PaperBook(title, new Author(author), new Genre(genre), price, stock));
    }

    private static void actionAddEBook(Administrator admin) {
        String title = readString("Название: ");
        String author = readString("Автор: ");
        String genre = readString("Жанр: ");
        Price price = readPrice("Цена:");
        double size = readDouble("Размер файла (МБ): ", 0.1, 10000.0);

        admin.addBook(new EBook(title, new Author(author), new Genre(genre), price, size));
    }

    private static void actionAddAudioBook(Administrator admin) {
        String title = readString("Название: ");
        String author = readString("Автор: ");
        String genre = readString("Жанр: ");
        Price price = readPrice("Цена:");
        int duration = readInt("Длительность (мин): ", 1, 100_000);
        String narrator = readString("Чтец: ");

        admin.addBook(new AudioBook(title, new Author(author), new Genre(genre),
                price, duration, narrator));
    }

    private static void actionChangeStock(Administrator admin, Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID печатной книги (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        Optional<BaseProduct> bookOpt = shop.find(id);
        if (bookOpt.isEmpty()) {
            out.println("Книга не найдена");
            return;
        }
        int newStock = readInt("Новое количество на складе: ", 0, 1_000_000);
        admin.changeStock(bookOpt.get(), newStock);
    }

    private static void actionWithdraw(Administrator admin, Shop shop) {
        printBooksWithIds(shop);
        int id = readInt("Введите ID книги для снятия с продажи (0 — отмена): ", 0, 1_000_000);
        if (id == 0) return;

        Optional<BaseProduct> bookOpt = shop.find(id);
        if (bookOpt.isEmpty()) {
            out.println("Книга не найдена");
            return;
        }
        admin.withdrawFromSale(bookOpt.get());
    }

    private static Price readPrice(String prompt) {
        out.println(prompt);
        long rub = readInt("  Рубли: ", 0, 9_999_999);
        int kop = readInt("  Копейки: ", 0, 99);
        return Price.of(rub, kop);
    }

    private static String readLine(String prompt) {
        while (true) {
            out.print(prompt);
            out.flush();
            try {
                String line = IN.readLine();
                if (line == null) continue;
                line = line.trim();
                if (!line.isEmpty()) return line;
            } catch (IOException ignored) {
            }
            out.println("Ошибка: строка не может быть пустой");
        }
    }

    private static String readString(String prompt) {
        return readLine(prompt);
    }

    private static int readInt(String prompt, int minVal, int maxVal) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= minVal && value <= maxVal) return value;
            } catch (NumberFormatException ignored) {
            }
            out.println("Ошибка: введите целое число от " + minVal + " до " + maxVal);
        }
    }

    private static double readDouble(String prompt, double minVal, double maxVal) {
        while (true) {
            String line = readLine(prompt);
            try {
                double value = Double.parseDouble(line);
                if (value >= minVal && value <= maxVal) return value;
            } catch (NumberFormatException ignored) {
            }
            out.println("Ошибка: введите число от " + minVal + " до " + maxVal);
        }
    }
}