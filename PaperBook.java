public class PaperBook extends BaseProduct implements Sellable, Comparable<PaperBook> {
    private int stock;

    public PaperBook(String title, Author author, double price, int stock) {
        super(title, author, price);
        this.stock = stock;
    }

    public PaperBook(PaperBook other) {
        super(other.getTitle(), new Author(other.author.name), other.getPrice());
        this.stock = other.stock;

    }

    @Override
    public String getFormat() { return "Печатная"; }

    @Override
    public String describe() {
        return "Товар #" + getId() + ": \"" + getTitle() + "\" | Формат: " + getFormat() + " | Наличие: " + stock + " шт.";

    }

    @Override
    public BaseProduct cloneProduct() {
        return new PaperBook(this);
    }
    @Override
    public void sell(int quantity) {
        if (stock < quantity) {
            throw new OutOfStockException(getTitle());
        }
        stock -= quantity;
        System.out.println("Успешно продано " + quantity + " шт. книги \"" + getTitle() + "\"");
    }

    @Override
    public boolean isAvailable() { return stock > 0; }

    @Override
    public int compareTo(PaperBook other) {
        return this.getTitle().compareTo(other.getTitle());
    }
}

