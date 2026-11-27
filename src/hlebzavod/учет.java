package hlebzavod;

import java.util.Date;

public class учет {
    private int id_учета;
    private int id_продукции;
    private int id_цеха;
    private int id_расхода;
    private String качество_продукции;
    private Date дата_операции;
    private double стоимость;
    private String остаток;

    public учет(int id_ucheta, int id_продукции, int id_цеха, int id_расхода, 
                String качество_продукции, Date дата_операции, double стоимость, String остаток) {
        this.id_учета = id_ucheta;
        this.id_продукции = id_продукции;
        this.id_цеха = id_цеха;
        this.id_расхода = id_расхода;
        this.качество_продукции = качество_продукции;
        this.дата_операции = дата_операции;
        this.стоимость = стоимость;
        this.остаток = остаток;
    }

    public int getId_ucheta() { return id_учета; }
    public int getId_продукции() { return id_продукции; }
    public int getId_цеха() { return id_цеха; }
    public int getId_расхода() { return id_расхода; }
    public String getКачество_продукции() { return качество_продукции; }
    public Date getДата_операции() { return дата_операции; }
    public double getСтоимость() { return стоимость; }
    public String getОстаток() { return остаток; }
}