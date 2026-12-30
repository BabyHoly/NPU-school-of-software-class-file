package imp;

public class SaleItem {
    private int quantity;
    private Product product;

    public SaleItem(int initquantity,Product initproduct) {
        quantity = initquantity;
        product = initproduct;
    }

    public int getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setQuantity(int newQuantity) {
        this.quantity = newQuantity;
    }

    public double getvalue() {
        return quantity*product.getPrice();
    }
}
