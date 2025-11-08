package com.model;

public class Settings {
    private int id;
    private String upiId;
    private String qrCodeLink;

    public Settings() {}
    public Settings(int id, String upiId, String qrCodeLink) {
        this.id = id; this.upiId = upiId; this.qrCodeLink = qrCodeLink;
    }

    // getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUpiId() { return upiId; }
    public void setUpiId(String upiId) { this.upiId = upiId; }

    public String getQrCodeLink() { return qrCodeLink; }
    public void setQrCodeLink(String qrCodeLink) { this.qrCodeLink = qrCodeLink; }
}
