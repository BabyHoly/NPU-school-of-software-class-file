package imp;

import java.util.*;

public class ProductCatalog {
    private ArrayList<Product> products;

    public ProductCatalog() {
        products = new ArrayList<Product>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        int i;
        for(i=0;i<products.size();i++) {
            Product p = products.get(i);
            if(p.equals(product)) {
                products.remove(product);
            }
        }
    }

    public Product getProduct(String code) {
        int i;
        for(i=0;i<products.size();i++) {
            Product p = products.get(i);
            if(p.getCode() == code) {
                return p;
            }
        }
        return null;
    }

    public Product getProduct(int index) {
        if(index<products.size()) {
            return products.get(index);
        }
        else {
            return null;
        }
    }

    public int getNumberOfProducts() {
        return products.size();
    }
}
