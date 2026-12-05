public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String title) {
        super("Нет в наличии: " + title);
    }
}