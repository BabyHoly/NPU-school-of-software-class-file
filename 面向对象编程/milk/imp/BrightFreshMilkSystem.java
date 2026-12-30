package imp;

public class BrightFreshMilkSystem {
    private StoreSales storeSales;
    private ProductCatalog productCatalog;
    private Order currentOrder;
    
    public BrightFreshMilkSystem(StoreSales initstoreSales, ProductCatalog initproductCatalog, Order initcurrentOrder) {
        storeSales = initstoreSales;
        productCatalog = initproductCatalog;
        currentOrder = initcurrentOrder;
    }

    public void displayCatalog() {
        System.out.println(productCatalog.toString());
    }

    public void displayProduct() {
        int i;
        for(i=0;i<productCatalog.getNumberOfProducts();i++) {
            System.out.println(productCatalog.getProduct(i).toString());
        }
    }

    public void displayOrder() {
        System.out.println(currentOrder.toString());
    }

    public void addProduct(Product product) {
        productCatalog.addProduct(product);
    }

    public void removeProduct(Product product) {
        productCatalog.removeProduct(product);
    }

    public void addOrder(Order order) {
        storeSales.addOrder(order);
    }

    public void displaySales() {
        System.out.println(storeSales.toString());
    }
}
