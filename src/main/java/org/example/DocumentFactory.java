package org.example;
public class DocumentFactory {

    public static Document createDocument(String type) {
        switch (type.toLowerCase()) {
            case "report":
                return new Report("Rapport Technique", "Alice", "Contenu du rapport", 10);
            case "contract":
                return new Contract("Contrat Client", "Bob", "Contenu du contrat", "Client XYZ");
            case "invoice":
                return new Invoice("Facture Avril", "Charlie", "Contenu de la facture", 500.0);
            default:
                return null;
        }
    }
}
