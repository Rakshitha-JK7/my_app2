package com.sotpn.db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTables() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // USERS
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id SERIAL PRIMARY KEY,
                    username VARCHAR(100) UNIQUE,
                    public_key TEXT NOT NULL,
                    pin_hash TEXT,
                    status VARCHAR(20) DEFAULT 'ACTIVE'
                );
            """);

            // DEVICES 🔥
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS devices (
                    id SERIAL PRIMARY KEY,
                    user_id INT,
                    device_id VARCHAR(255) UNIQUE,
                    device_public_key TEXT NOT NULL,
                    is_active BOOLEAN DEFAULT TRUE,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
            """);

            // TOKENS
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS tokens (
                    token_id VARCHAR(255) PRIMARY KEY,
                    value DOUBLE PRECISION,
                    owner_public_key TEXT,
                    status VARCHAR(20),
                    expiry_time TIMESTAMP,
                    nonce BIGINT
                );
            """);

            // TRANSACTIONS 🔥
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS transactions (
                    id SERIAL,
                    tx_id VARCHAR(255) PRIMARY KEY,
                    token_id VARCHAR(255),
                    sender VARCHAR(100),
                    receiver VARCHAR(100),
                    amount DOUBLE PRECISION,

                    user_signature TEXT,
                    device_signature TEXT,

                    device_id VARCHAR(255),

                    nonce BIGINT,
                    timestamp TIMESTAMP,
                    status VARCHAR(20)
                );
            """);

            System.out.println("✅ Tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
