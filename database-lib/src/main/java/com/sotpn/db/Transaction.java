package com.sotpn.db;

public class Transaction {
    private String txId;
    private String tokenId;
    private String sender;
    private String receiver;
    private double amount;
    private String userSignature;
    private String deviceSignature;
    private String deviceId;
    private long nonce;
    private long timestamp;
    private String status;

    public Transaction() {}

    public Transaction(String txId, String tokenId, String sender, String receiver, double amount, String userSignature, String deviceSignature, String deviceId, long nonce, long timestamp) {
        this.txId = txId;
        this.tokenId = tokenId;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.userSignature = userSignature;
        this.deviceSignature = deviceSignature;
        this.deviceId = deviceId;
        this.nonce = nonce;
        this.timestamp = timestamp;
        this.status = "PENDING";
    }

    public String getTxId() { return txId; }
    public void setTxId(String txId) { this.txId = txId; }

    public String getTokenId() { return tokenId; }
    public void setTokenId(String tokenId) { this.tokenId = tokenId; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getUserSignature() { return userSignature; }
    public void setUserSignature(String userSignature) { this.userSignature = userSignature; }

    public String getDeviceSignature() { return deviceSignature; }
    public void setDeviceSignature(String deviceSignature) { this.deviceSignature = deviceSignature; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public long getNonce() { return nonce; }
    public void setNonce(long nonce) { this.nonce = nonce; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
