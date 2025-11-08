package com.service;

import java.sql.Connection;

import com.dao.ConnectionUtil;
import com.dao.RatingDao;
import com.model.Rating;

public class RatingService {
    private RatingDao ratingDAO;
    public RatingService(RatingDao ratingDAO) { this.ratingDAO = ratingDAO; }

    public void giveRating(Rating rating) throws Exception {
        if (rating.getStars() < 1 || rating.getStars() > 5) throw new Exception("Stars must be between 1 and 5");
        try (Connection con = ConnectionUtil.getConnection()) {
            ratingDAO.saveRating(con, rating);
        } catch (Exception e) {
            throw new Exception("Failed to save rating: " + e.getMessage(), e);
        }
    }
}
