package imp;

import java.util.*;

public class StoreSales {
    private ArrayList<Order> orders;

    public StoreSales() {
        orders = new ArrayList<Order>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void removeOrder(Order order) {
        int i;
        for(i=0;i<orders.size();i++) {
            Order o = orders.get(i);
            if(o.equals(order)) {
                orders.remove(order);
            }
        }
    }

    public Order getOrder(int index) {
        if(index<orders.size()) {
            return orders.get(index);
        }
        else {
            return null;
        }
    }

    public int getNumberOfOrders() {
        return orders.size();
    }
}
