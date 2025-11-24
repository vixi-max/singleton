package org.example;

import java.util.ArrayList;
import java.util.List;

public class Stock {

    private String name;
    private int quantity;
    private List<Observer> observers = new ArrayList<>(); // liste des observateurs

    public Stock(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    // Ajouter un observateur
    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    // Changer la quantité
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        notifyObservers(); // notifier tous les observateurs
    }

    // Notifier tous les observateurs
    private void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(this);
        }
    }

    // Getters
    public int getQuantity() { return quantity; }
    public String getName() { return name; }
}
