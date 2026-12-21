import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Shop {
    private final List<BaseProduct> catalog = new ArrayList<>();
    private final Map<Integer, BaseProduct> catalogById = new TreeMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public List<BaseProduct> getCatalog() {
        return catalog;
    }

    public void addProduct(BaseProduct product) {
        if (product == null) return;
        catalogById.put(product.getId(), product);
        catalog.add(product);
    }

    public Optional<BaseProduct> find(int id) {
        return Optional.ofNullable(catalogById.get(id));
    }

    public Optional<BaseProduct> find(String title) {
        return catalog.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    public void printCatalog() {
        System.out.println("\n=== Каталог ===");
        printBooksTable(catalog);
    }

    public void printAvailable() {
        List<BaseProduct> available = catalog.stream()
                .filter(b -> b instanceof Sellable s ? s.isAvailable() : b.isAvailable())
                .collect(Collectors.toList());
        System.out.println("\n=== Доступные к продаже ===");
        printBooksTable(available);
    }

    public void printSortedByPrice() {
        List<BaseProduct> sorted = catalog.stream()
                .sorted(Comparator.comparingDouble(b -> b.getPrice().asDouble()))
                .collect(Collectors.toList());
        System.out.println("\n=== Отсортировано по цене ===");
        printBooksTable(sorted);
    }

    public void printTransactions() {
        System.out.println("\n=== История покупок ===");
        if (transactions.isEmpty()) {
            System.out.println("  (история пуста)");
            return;
        }
        for (Transaction t : transactions) {
            System.out.println("  " + t.readerName() + " купил \""
                    + t.productTitle() + "\" x" + t.quantity());
        }
    }

    public void sellToReader(Reader reader, int bookId, int quantity) {
        BaseProduct book = find(bookId)
                .orElseThrow(() -> new BookNotFoundException(String.valueOf(bookId)));

        if (reader.hasPurchased(book.getTitle())) {
            throw new IllegalStateException("Книга уже куплена: " + book.getTitle());
        }

        if (!(book instanceof Sellable sellable)) {
            throw new IllegalStateException("Товар нельзя продать: " + book.getTitle());
        }

        sellable.sell(quantity);
        reader.buyBook(book, quantity);
        transactions.add(new Transaction(reader.getName(), book.getTitle(), quantity, true));
    }

    public void buildRecommendations(Reader reader) {
        if (!reader.hasActivity()) {
            System.out.println("Недостаточно данных для персональных рекомендаций");
            return;
        }

        RecommendationList list = reader.getRecommendations();
        list.clear();

        Map<String, Integer> genreWeights = new TreeMap<>();
        for (String g : reader.getPreferredGenres()) {
            genreWeights.merge(g, 2, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : reader.getRatings().entrySet()) {
            int rating = entry.getValue();
            if (rating >= 4) {
                find(entry.getKey()).ifPresent(b ->
                        genreWeights.merge(b.getGenre().getName(), rating - 3, Integer::sum));
            }
        }

        List<BaseProduct> scored = catalog.stream()
                .filter(b -> b instanceof Sellable s ? s.isAvailable() : b.isAvailable())
                .filter(b -> !reader.hasPurchased(b.getTitle()))
                .filter(b -> genreWeights.getOrDefault(b.getGenre().getName(), 0) > 0)
                .sorted(Comparator.comparingInt((BaseProduct b) ->
                        genreWeights.getOrDefault(b.getGenre().getName(), 0)).reversed())
                .collect(Collectors.toList());

        for (BaseProduct b : scored) {
            if (!list.addBook(b)) break;
        }

        System.out.println("Сформировано рекомендаций: " + list.getSize());
    }

    public Price averagePrice() {
        if (catalog.isEmpty()) return Price.ofRubles(0);

        Statistics<Long> stats = new Statistics<>();
        for (BaseProduct b : catalog) {
            stats.add(b.getPrice().totalKopecks());
        }
        long avg = Math.round(stats.average());
        return Price.of(avg / 100, (int) (avg % 100));
    }

    private void printBooksTable(List<BaseProduct> books) {
        int wId = 3, wTitle = 22, wAuthor = 16, wGenre = 10, wFormat = 11, wPrice = 10, wStock = 9;
        int totalWidth = 2 + wId + 3 + wTitle + 3 + wAuthor + 3 + wGenre + 3 + wFormat + 3 + wPrice + 3 + wStock + 2;
        String line = "-".repeat(totalWidth);

        System.out.println(line);
        System.out.printf("| %-3s | %-22s | %-16s | %-10s | %-11s | %-10s | %-9s |%n",
                "№", "Название", "Автор", "Жанр", "Формат", "Цена, руб.", "Наличие");
        System.out.println(line);

        int index = 1;
        for (BaseProduct b : books) {
            String stock = "—";
            if (b instanceof PaperBook paper) {
                stock = paper.getStock() + " шт.";
            }
            boolean available = b instanceof Sellable s ? s.isAvailable() : b.isAvailable();
            if (!available) stock = "снята";

            System.out.printf("| %-3d | %-22.22s | %-16.16s | %-10.10s | %-11.11s | %-10s | %-9s |%n",
                    index++,
                    b.getTitle(),
                    b.getAuthor().getName(),
                    b.getGenre().getName(),
                    b.getFormat(),
                    b.getPrice().shortString(),
                    stock);
        }
        System.out.println(line);
    }
}