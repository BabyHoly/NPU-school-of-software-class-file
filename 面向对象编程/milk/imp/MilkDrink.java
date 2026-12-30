package imp;

import java.sql.Date;

public class MilkDrink extends Product {
    private String flavor;
    private String sugar;
    
    public MilkDrink(String initcode, String initdescription, double initprice, Date initproductionDate,String initshelfLife, String initflavor, String initsugar) {
        super(initcode, initdescription, initprice, initproductionDate, initshelfLife);
        flavor = initflavor;
        sugar = initsugar;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSugar() {
        return sugar;
    }
}
