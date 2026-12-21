public class Administrator {
    private final String name;
    private final Shop shop;

    public Administrator(String name, Shop shop) {
        this.name = name;
        this.shop = shop;
    }

    public String getName() {
        return name;
    }

    public void addBook(BaseProduct book) {
        if (book == null) return;
        shop.addProduct(book);
        System.out.println("Администратор " + name + " добавил книгу");
    }

    public void changeStock(BaseProduct book, int newStock) {
        if (book instanceof PaperBook paper) {
            paper.changeStock(newStock);
            System.out.println("Администратор " + name
                    + " изменил наличие \"" + book.getTitle()
                    + "\" на " + newStock + " шт.");
        } else {
            System.out.println("Изменять наличие можно только у печатной книги");
        }
    }

    public void withdrawFromSale(BaseProduct book) {
        if (book == null) return;
        book.withdrawFromSale();
        System.out.println("Администратор " + name
                + " снял с продажи \"" + book.getTitle() + "\"");
    }
}