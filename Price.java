public class Price implements Comparable<Price> {
    private final long totalKopecks;

    public Price(long rubles, int kopecks) {
        this.totalKopecks = rubles * 100 + kopecks;
    }

    private Price(long totalKopecks) {
        this.totalKopecks = totalKopecks;
    }

    public Price plus(Price other) {
        return new Price(this.totalKopecks + other.totalKopecks);
    }

    public Price times(int count) {
        return new Price(this.totalKopecks * count);
    }

    @Override
    public int compareTo(Price other) {
        return Long.compare(this.totalKopecks, other.totalKopecks);
    }

    @Override
    public String toString() {
        return String.format("%d,%02d руб.", totalKopecks / 100, totalKopecks % 100);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Price other)) return false;
        return totalKopecks == other.totalKopecks;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(totalKopecks);
    }
}