package hlebzavod;

public class продукция {
    private int id_продукции;
    private String вес;
    private String название;
    private double цена;

    public продукция(int id_продукции, String вес, String название, double цена) {
        this.id_продукции = id_продукции;
        this.вес = вес;
        this.название = название;
        this.цена = цена;
    }
    public int getId_продукции() { return id_продукции; }
    public String getВес() { return вес; }
    public String getНазвание() { return название; }
    public double getЦена() { return цена; }
}