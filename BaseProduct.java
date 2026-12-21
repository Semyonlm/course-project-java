public abstract class BaseProduct implements Comparable<BaseProduct> {
    private static int nextId = 1;

    private final int id;
    private final String title;
    private final Price price;
    private boolean available = true;
    protected final Author author;
    protected final Genre genre;

    protected BaseProduct(String title, Author author, Genre genre, Price price) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Price getPrice() {
        return price;
    }

    public Author getAuthor() {
        return author;
    }

    public Genre getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public void withdrawFromSale() {
        this.available = false;
    }

    public abstract String getFormat();

    public abstract String describe();

    public abstract BaseProduct cloneProduct();

    @Override
    public int compareTo(BaseProduct other) {
        int cmp = this.price.compareTo(other.price);
        if (cmp != 0) return cmp;
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return describe();
    }
}