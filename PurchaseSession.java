public class PurchaseSession implements AutoCloseable {
    private final String readerName;

    public PurchaseSession(String readerName) {
        this.readerName = readerName;
        System.out.println("[+] Сессия покупки открыта: " + readerName);
    }

    @Override
    public void close() {
        System.out.println("[-] Сессия покупки закрыта: " + readerName);
    }
}