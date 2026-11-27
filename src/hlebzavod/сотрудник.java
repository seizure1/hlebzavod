package hlebzavod;

public class сотрудник {
    private int id_сотрудника;
    private int id_должности;
    private int id_цеха;
    private String фамилия, имя, отчество, телефон;

    public сотрудник(int id_сотрудника, int id_должности, int id_цеха,
                     String фамилия, String имя, String отчество, String телефон) {
        this.id_сотрудника = id_сотрудника;
        this.id_должности = id_должности;
        this.id_цеха = id_цеха;
        this.фамилия = фамилия;
        this.имя = имя;
        this.отчество = отчество;
        this.телефон = телефон;
    }
    public int getId_сотрудника() { return id_сотрудника; }
    public int getId_должности() { return id_должности; }
    public int getId_цеха() { return id_цеха; }
    public String getФамилия() { return фамилия; }
    public String getИмя() { return имя; }
    public String getОтчество() { return отчество; }
    public String getТелефон() { return телефон; }
}