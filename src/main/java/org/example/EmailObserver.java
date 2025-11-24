package org.example;
public class EmailObserver implements Observer {
    @Override
    public void update(Stock stock) {
        if (stock.getQuantity() < 10) { // seuil stock bas
            System.out.println("📧 Alerte Email : Stock bas pour " + stock.getName());
        }
    }
}

