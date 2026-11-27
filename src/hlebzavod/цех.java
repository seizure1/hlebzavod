package hlebzavod;

public class цех {
    private int id_цеха;
    private String название;
    private String тип_продукции;

    public цех(int id_цеха, String название, String тип_продукции) {
        this.id_цеха = id_цеха;
        this.название = название;
        this.тип_продукции = тип_продукции;
    }
    public int getId_цеха() { return id_цеха; }
    public String getНазвание() { return название; }
    public String getТип_продукции() { return тип_продукции; }
}