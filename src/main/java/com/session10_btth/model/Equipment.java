package com.session10_btth.model;

public class Equipment {
    private Long id;
    private String name;
    private String imageUrl;
    private int availableQuantity;
    private String type; // "LAB" or "EQUIPMENT"

    public Equipment() {}

    public Equipment(Long id, String name, String imageUrl, int availableQuantity, String type) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.availableQuantity = availableQuantity;
        this.type = type;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public int getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(int availableQuantity) { this.availableQuantity = availableQuantity; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
