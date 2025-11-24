package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        long start1 = System.currentTimeMillis();
        DatabaseConnection c1 = DatabaseConnection.getInstance();
        long end1 = System.currentTimeMillis();

        long start2 = System.currentTimeMillis();
        DatabaseConnection c2 = DatabaseConnection.getInstance();
        long end2 = System.currentTimeMillis();

        c1.executeQuery("SELECT * FROM users");
        c2.executeQuery("INSERT INTO users VALUES ('test')");

        System.out.println("Instance 1 : " + c1);
        System.out.println("Instance 2 : " + c2);

        System.out.println("Temps création 1 : " + (end1 - start1) + " ms");
        System.out.println("Temps création 2 : " + (end2 - start2) + " ms");

        /// ////test factory
        ShapeFactory factory = new ShapeFactory();

        Shape s1 = factory.createShape("square");
        Shape s2 = factory.createShape("circle");
        s1.draw();
        s2.draw();
       /// ///// test adapter
        InternalData internal = new InternalData("Imane", 22);

        DataAdapter adapter = new DataAdapter();
        ExternalAPI api = new ExternalAPI();

        // On envoie les données au format attendu par l'API
        api.sendData(adapter.adapt(internal));



        /// ////////////observer
        // Création d’un produit
        Stock pcStock = new Stock("PC Lenovo", 20);

        // Ajout des observateurs
        pcStock.addObserver(new EmailObserver());
        pcStock.addObserver(new UIObserver());
        pcStock.addObserver(new ReportObserver());

        // Changement de stock
        System.out.println("---- Changement 1 ----");
        pcStock.setQuantity(18);  // stock normal

        System.out.println("---- Changement 2 ----");
        pcStock.setQuantity(9);   // stock bas, alerte email déclenchée

        /// //////////////////prototype:

        // 1️⃣ Créer des documents via la Factory
        Document report = DocumentFactory.createDocument("report");
        Document contract = DocumentFactory.createDocument("contract");
        Document invoice = DocumentFactory.createDocument("invoice");

        System.out.println("Documents créés via Factory :\n");
        report.display();
        contract.display();
        invoice.display();

        // 2️⃣ Clonage des documents
        Document clonedReport = report.clone();
        Document clonedContract = contract.clone();

        System.out.println("\nDocuments clonés :\n");
        clonedReport.display();
        clonedContract.display();

        // 3️⃣ Vérifier que ce sont des copies indépendantes
        // Par exemple, changer le titre du clone
        clonedReport.title = "Rapport Cloné";
        System.out.println("\nAprès modification du clone :\n");
        System.out.println("Original :");
        report.display();
        System.out.println("Clone modifié :");
        clonedReport.display();
    }
}
