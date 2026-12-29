package imp;

import java.sql.Date;

public class Product {
    private String code;
    private String description;
    private double price;
    private Date productionDate;
    private String shelfLife;

    public Product(String initcode,String initdescription,double initprice,Date initproductionDate,String initshelfLife) {
        code = initcode;
        description = initdescription;
        price = initprice;
        productionDate = initproductionDate;
        shelfLife = initshelfLife;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public Date getProductionDate() {
        return productionDate;
    }

    public String getShelfLife() {
        return shelfLife;
    }
}
