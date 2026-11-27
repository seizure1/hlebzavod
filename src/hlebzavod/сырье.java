package hlebzavod;

public class сырье {
    private int id_сырья;
    private String название;
    private double вес;
    private double цена;

    public сырье(int id_сырья, String название, double вес, double цена) {
        this.id_сырья = id_сырья;
        this.название = название;
        this.вес = вес;
        this.цена = цена;
    }
    public int getId_сырья() { return id_сырья; }
    public String getНазвание() { return название; }
    public double getВес() { return вес; }
    public double getЦена() { return цена; }
}