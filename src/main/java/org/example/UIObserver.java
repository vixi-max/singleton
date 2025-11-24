package org.example;

public class UIObserver implements Observer {
    @Override
    public void update(Stock stock) {
        System.out.println("🖥️ Mise à jour UI : " + stock.getName() +
                " = " + stock.getQuantity());
    }
}

