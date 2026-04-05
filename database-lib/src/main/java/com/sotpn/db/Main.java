package com.sotpn.db;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing SOTPN Database...");
        DatabaseSetup.createTables();
        System.out.println("Database initialization complete.");
    }
}
