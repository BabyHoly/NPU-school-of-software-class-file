package imp;

import java.util.ArrayList;

public class Order {
    private ArrayList<SaleItem> saleItems;

    public Order() {
        saleItems = new ArrayList<SaleItem>();
    }

    public void addSaleItem(SaleItem saleItem) {
        saleItems.add(saleItem);
    }

    public void removeSaleItem(SaleItem saleItem) {
        int i;
        for(i=0;i<saleItems.size();i++) {
            SaleItem s = saleItems.get(i);
            if(s.equals(saleItem)) {
                saleItems.remove(saleItem);
            }
        }
    }

    public SaleItem getSaleItem(Product product) {
        int i;
        for(i=0;i<saleItems.size();i++) {
            SaleItem s = saleItems.get(i);
            if(s.getProduct().equals(product)) {
                return s;
            }
        }
        return null;
    }

    public SaleItem getSaleItem(int index) {
        if(index<saleItems.size()) {
            return saleItems.get(index);
        }
        else {
            return null;
        }
    }

    public int getNumberOfItems() {
        return saleItems.size();
    }

    public double getTocalCost() {
        double cost = 0;
        int i;
        for(i=0;i<saleItems.size();i++) {
            cost = cost + saleItems.get(i).getvalue();
        }
        return cost;
    }
}
