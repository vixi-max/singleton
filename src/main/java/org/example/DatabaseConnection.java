package org.example;

public class DatabaseConnection {

    private static DatabaseConnection instance;
    private long creationTime;

    private DatabaseConnection() {
        System.out.println("Connexion à la base créée...");
        creationTime = System.currentTimeMillis();
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void executeQuery(String query) {
        System.out.println("Exécution de la requête : " + query);
    }

    public long getCreationTime() {
        return creationTime;
    }
}

