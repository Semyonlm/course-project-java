public abstract class BaseProduct {
    private static int nextId = 1;
    private final int id;
    private String title;
    protected Author author;
    private double price;

    protected BaseProduct(String title, Author author, double price) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.price = price;
        System.out.println("BaseProduct конструктор: " + title);

    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }

    public final String getKind() { return "Базовый товар"; }

    public abstract String getFormat();
    public abstract String describe();
    public abstract BaseProduct cloneProduct();
}

