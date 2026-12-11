import java.util.List;

public class Utils {
    
    public static <T extends Number> double calculatePercent(T part, T whole) {
        if (whole.doubleValue() == 0) {
            throw new IllegalArgumentException("На ноль делить нельзя!");
        }
        return 100.0 * part.doubleValue() / whole.doubleValue();
    }

    public static BaseProduct find(List<BaseProduct> items, String title) {
        for (BaseProduct item : items) {
            if (item.getTitle().equals(title)) return item;
        }
        return null;
    }

    public static BaseProduct find(List<BaseProduct> items, int id) {
        for (BaseProduct item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }
}