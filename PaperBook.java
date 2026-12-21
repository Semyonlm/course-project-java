public class PaperBook extends BaseProduct implements Sellable {
    private int stock;

    public PaperBook(String title, Author author, Genre genre, Price price, int stock) {
        super(title, author, genre, price);
        this.stock = stock;
    }

    public PaperBook(PaperBook other) {
        super(other.getTitle(),
              new Author(other.author.getName()),
              new Genre(other.genre.getName()),
              other.getPrice());
        this.stock = other.stock;
    }

    public int getStock() {
        return stock;
    }

    public void changeStock(int newStock) {
        this.stock = Math.max(0, newStock);
    }

    @Override
    public String getFormat() {
        return "Печатная";
    }

    @Override
    public String describe() {
        return "Товар #" + getId()
                + ": \"" + getTitle() + "\""
                + " | Автор: " + author.getName()
                + " | Жанр: " + genre.getName()
                + " | Формат: " + getFormat()
                + " | Цена: " + getPrice()
                + " | На складе: " + stock;
    }

    @Override
    public BaseProduct cloneProduct() {
        return new PaperBook(this);
    }

    @Override
    public void sell(int quantity) {
        if (!super.isAvailable() || stock < quantity) {
            throw new OutOfStockException(getTitle());
        }
        stock -= quantity;
    }

    @Override
    public boolean isAvailable() {
        return super.isAvailable() && stock > 0;
    }
}