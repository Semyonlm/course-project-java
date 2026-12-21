public final class EBook extends BaseProduct implements Sellable {
    private final double fileSizeMb;

    public EBook(String title, Author author, Genre genre, Price price, double fileSizeMb) {
        super(title, author, genre, price);
        this.fileSizeMb = fileSizeMb;
    }

    public EBook(EBook other) {
        super(other.getTitle(),
              new Author(other.author.getName()),
              new Genre(other.genre.getName()),
              other.getPrice());
        this.fileSizeMb = other.fileSizeMb;
    }

    @Override
    public String getFormat() {
        return "Электронная";
    }

    @Override
    public String describe() {
        return "Электронная книга \"" + getTitle() + "\""
                + " | Автор: " + author.getName()
                + " | Жанр: " + genre.getName()
                + " | Размер: " + fileSizeMb + " МБ"
                + " | Цена: " + getPrice();
    }

    @Override
    public BaseProduct cloneProduct() {
        return new EBook(this);
    }

    @Override
    public void sell(int quantity) {
        if (!super.isAvailable()) {
            throw new OutOfStockException(getTitle());
        }
    }

    @Override
    public boolean isAvailable() {
        return super.isAvailable();
    }
}