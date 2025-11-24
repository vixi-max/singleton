package org.example;
public class Report extends Document {

    private int pages;

    public Report(String title, String author, String content, int pages) {
        super(title, author, content);
        this.pages = pages;
    }

    @Override
    public Document clone() {
        return new Report(this.title, this.author, this.content, this.pages);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Nombre de pages: " + pages);
        System.out.println("-------------------------");
    }
}
