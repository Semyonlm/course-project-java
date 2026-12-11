import java.util.ArrayList;
import java.util.List;

public class Catalog<T extends BaseProduct> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void printAll() {
        for (T item : items) {
            System.out.println("  - " + item.describe());
        }
    }

    public <U super T> void transferTo(Catalog<U> otherCatalog) {
        for (T item : items) {
            otherCatalog.add(item);
        }
        items.clear();
    }
}