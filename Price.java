public class Price implements Comparable<Price> {
    private final long kopecks;

    private Price(long kopecks) {
        this.kopecks = kopecks;
    }

    public static Price of(long rubles, int kop) {
        return new Price(rubles * 100 + kop);
    }

    public static Price ofRubles(long rubles) {
        return new Price(rubles * 100);
    }

    public long totalKopecks() {
        return kopecks;
    }

    public double asDouble() {
        return kopecks / 100.0;
    }

    public Price plus(Price other) {
        return new Price(this.kopecks + other.kopecks);
    }

    public Price times(int count) {
        return new Price(this.kopecks * count);
    }

    public String shortString() {
        return String.format("%d,%02d", kopecks / 100, kopecks % 100);
    }

    @Override
    public int compareTo(Price other) {
        return Long.compare(this.kopecks, other.kopecks);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Price other)) return false;
        return kopecks == other.kopecks;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(kopecks);
    }

    @Override
    public String toString() {
        return String.format("%d,%02d руб.", kopecks / 100, kopecks % 100);
    }
}