package imp;

import java.sql.Date;

public class Jelly extends Product {
    private String flavor;

    public Jelly(String initcode,String initdescription,double initprice,Date initproductionDate,String initshelfLife,String initflavor) {
        super(initcode,initdescription,initprice,initproductionDate,initshelfLife);
        flavor = initflavor;
    }

    public String getFlavor() {
        return flavor;
    }
}
