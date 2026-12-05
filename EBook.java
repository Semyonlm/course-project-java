
public final class EBook extends BaseProduct implements Sellable, Comparable<EBook> {
    private double fileSizeMb;

    public EBook(String title, Author author, double price, double size) {
        super(title, author, price);
        this.fileSizeMb = size;

    }

    @Override
    public String getFormat() { return "Электронная"; }

    @Override
    public String describe() {
        return "Электронная книга \"" + getTitle() + "\" | Размер: " + fileSizeMb + " МБ";
    }

    @Override
    public BaseProduct cloneProduct() {
        return new EBook(this.getTitle(), this.author, this.getPrice(), this.fileSizeMb);
    }

    @Override
    public void sell(int quantity) {
        System.out.println("Успешно продан электронный ключ к книге \"" + getTitle() + "\" (кол-во: " + quantity + ")");
    }

    @Override
    public boolean isAvailable() { return true; }

    @Override
    public int compareTo(EBook other) {
        return this.getTitle().compareTo(other.getTitle());
    }
}

