import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class RecommendationList {
    private static final int MAX_SIZE = 5;

    private final String ownerName;
    private final List<WeakReference<BaseProduct>> books = new ArrayList<>();

    public RecommendationList(String ownerName) {
        this.ownerName = ownerName;
    }

    public boolean addBook(BaseProduct book) {
        if (book == null) return false;
        if (books.size() >= MAX_SIZE) return false;

        boolean available;
        if (book instanceof Sellable s) {
            available = s.isAvailable();
        } else {
            available = book.isAvailable();
        }
        if (!available) return false;
        if (contains(book)) return false;

        books.add(new WeakReference<>(book));
        return true;
    }

    public void clear() {
        books.clear();
    }

    public int getSize() {
        return books.size();
    }

    public boolean contains(BaseProduct book) {
        for (WeakReference<BaseProduct> ref : books) {
            BaseProduct existing = ref.get();
            if (existing != null && existing.getId() == book.getId()) {
                return true;
            }
        }
        return false;
    }

    public void print() {
        if (books.isEmpty()) {
            System.out.println("  (рекомендаций нет)");
            return;
        }
        for (WeakReference<BaseProduct> ref : books) {
            BaseProduct b = ref.get();
            if (b != null) {
                System.out.println("  - " + b.getTitle() + " [" + b.getGenre().getName() + "]");
            }
        }
    }
}