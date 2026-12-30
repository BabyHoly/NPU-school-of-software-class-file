package imp;

import java.sql.Date;

public class Yogurt extends Product {
    private String type;
    private String diluteConcentration;
    
    public Yogurt(String initcode, String initdescription, double initprice, Date initproductionDate,String initshelfLife, String inittype, String initdiluteConcentration) {
        super(initcode, initdescription, initprice, initproductionDate, initshelfLife);
        type = inittype;
        diluteConcentration = initdiluteConcentration;
    }

    public String getType() {
        return type;
    }

    public String getDiluteConcentration() {
        return diluteConcentration;
    }
}
