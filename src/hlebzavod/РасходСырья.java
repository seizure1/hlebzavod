package hlebzavod;

public class РасходСырья {
    private int id;
    private String rawName;
    private int norm;
    private int quantity;
    private int brak;

    public РасходСырья(int id, String rawName, int norm, int quantity, int brak) {
        this.id = id;
        this.rawName = rawName;
        this.norm = norm;
        this.quantity = quantity;
        this.brak = brak;
    }
    public int getId() { return id; }
    public String getRawName() { return rawName; }
    public int getNorm() { return norm; }
    public int getQuantity() { return quantity; }
    public int getBrak() { return brak; }
}