package org.example;

public class ReportObserver implements Observer {
    @Override
    public void update(Stock stock) {
        System.out.println("🗒️ Rapport : changement sur " + stock.getName() +
                " nouvelle quantité : " + stock.getQuantity());
    }
}
