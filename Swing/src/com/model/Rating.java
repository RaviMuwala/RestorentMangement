package com.model;

public class Rating {
    private int ratingId;
    private int orderId;
    private int stars;
    private String feedback;

    public Rating() {}
    public Rating(int ratingId, int orderId, int stars, String feedback) {
        this.ratingId = ratingId;
        this.orderId = orderId;
        this.stars = stars;
        this.feedback = feedback;
    }

    // getters/setters
    public int getRatingId() { return ratingId; }
    public void setRatingId(int ratingId) { this.ratingId = ratingId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getStars() { return stars; }
    public void setStars(int stars) { this.stars = stars; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    @Override
    public String toString() {
        return "Rating [ratingId=" + ratingId + ", orderId=" + orderId + ", stars=" + stars + ", feedback=" + feedback + "]";
    }
}
