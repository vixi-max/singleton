package org.example;

public class Contract extends Document {

    private String client;

    public Contract(String title, String author, String content, String client) {
        super(title, author, content);
        this.client = client;
    }

    @Override
    public Document clone() {
        return new Contract(this.title, this.author, this.content, this.client);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Client: " + client);
        System.out.println("-------------------------");
    }
}
