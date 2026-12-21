public class AudioBook extends BaseProduct implements Sellable {
    private final int durationMinutes;
    private final String narrator;

    public AudioBook(String title, Author author, Genre genre, Price price,
                     int durationMinutes, String narrator) {
        super(title, author, genre, price);
        this.durationMinutes = durationMinutes;
        this.narrator = narrator;
    }

    public AudioBook(AudioBook other) {
        super(other.getTitle(),
              new Author(other.author.getName()),
              new Genre(other.genre.getName()),
              other.getPrice());
        this.durationMinutes = other.durationMinutes;
        this.narrator = other.narrator;
    }

    @Override
    public String getFormat() {
        return "Аудио";
    }

    @Override
    public String describe() {
        return "Аудиокнига \"" + getTitle() + "\""
                + " | Автор: " + author.getName()
                + " | Жанр: " + genre.getName()
                + " | Длительность: " + durationMinutes + " мин."
                + " | Чтец: " + narrator
                + " | Цена: " + getPrice();
    }

    @Override
    public BaseProduct cloneProduct() {
        return new AudioBook(this);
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