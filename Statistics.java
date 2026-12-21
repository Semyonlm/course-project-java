import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Statistics<T extends Number> {
    private final List<T> values = new ArrayList<>();

    public void add(T value) {
        values.add(value);
    }

    public int count() {
        return values.size();
    }

    public double average() {
        return values.stream()
                .mapToDouble(Number::doubleValue)
                .average()
                .orElse(0.0);
    }

    public double min() {
        return values.stream()
                .min(Comparator.comparingDouble(Number::doubleValue))
                .map(Number::doubleValue)
                .orElse(0.0);
    }

    public double max() {
        return values.stream()
                .max(Comparator.comparingDouble(Number::doubleValue))
                .map(Number::doubleValue)
                .orElse(0.0);
    }
}