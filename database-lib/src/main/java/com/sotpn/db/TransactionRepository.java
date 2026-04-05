package com.sotpn.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    public void saveTransaction(Transaction tx) {
        String sql = """
            INSERT INTO transactions 
            (tx_id, token_id, sender, receiver, amount, user_signature, device_signature, device_id, nonce, timestamp, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tx.getTxId());
            ps.setString(2, tx.getTokenId());
            ps.setString(3, tx.getSender());
            ps.setString(4, tx.getReceiver());
            ps.setDouble(5, tx.getAmount());
            ps.setString(6, tx.getUserSignature());
            ps.setString(7, tx.getDeviceSignature());
            ps.setString(8, tx.getDeviceId());
            ps.setLong(9, tx.getNonce());
            ps.setTimestamp(10, new java.sql.Timestamp(tx.getTimestamp()));
            ps.setString(11, tx.getStatus() != null ? tx.getStatus() : "PENDING");

            ps.executeUpdate();
            System.out.println("✅ Transaction saved: " + tx.getTxId());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Transaction> getAllTransactions() {
        return getTransactionsFromIndex(0);
    }

    public List<Transaction> getTransactionsFromIndex(int index) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE id > ? ORDER BY id ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, index);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaction tx = new Transaction();
                    tx.setTxId(rs.getString("tx_id"));
                    tx.setTokenId(rs.getString("token_id"));
                    tx.setSender(rs.getString("sender"));
                    tx.setReceiver(rs.getString("receiver"));
                    tx.setAmount(rs.getDouble("amount"));
                    tx.setUserSignature(rs.getString("user_signature"));
                    tx.setDeviceSignature(rs.getString("device_signature"));
                    tx.setDeviceId(rs.getString("device_id"));
                    tx.setNonce(rs.getLong("nonce"));
                    tx.setTimestamp(rs.getTimestamp("timestamp").getTime());
                    tx.setStatus(rs.getString("status"));
                    transactions.add(tx);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
