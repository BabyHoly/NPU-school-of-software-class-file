package imp;

import java.sql.Date;

public class PureMilk extends Product {
    private String countryOfOrgin;
    private String butterfat;
    private String protein;

    public PureMilk(String initcode,String initdescription,double initprice,Date initproductionDate,String initshelfLife,String initcountryOfOrgin,String initbutterfat,String initprotein) {
        super(initcode,initdescription,initprice,initproductionDate,initshelfLife);
        countryOfOrgin = initcountryOfOrgin;
        butterfat = initbutterfat;
        protein = initprotein;
    }

    public String getCountryOfOrgin() {
        return countryOfOrgin;
    }

    public String getButterfat() {
        return butterfat;
    }

    public String getProtein() {
        return protein;
    }
}
