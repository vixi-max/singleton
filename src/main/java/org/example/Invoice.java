package org.example;

public class Invoice extends Document {

    private double amount;

    public Invoice(String title, String author, String content, double amount) {
        super(title, author, content);
        this.amount = amount;
    }

    @Override
    public Document clone() {
        return new Invoice(this.title, this.author, this.content, this.amount);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Montant: " + amount);
        System.out.println("-------------------------");
    }
}
