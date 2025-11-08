package com.Service;



import com.dao.RatingDao;
import com.model.Rating;

public class RatingService {
    private RatingDao ratingDAO;

    public RatingService(RatingDao ratingDAO) {
        this.ratingDAO = ratingDAO;
    }

    public void giveRating(Rating rating) throws Exception {
        if (rating.getStars() < 1 || rating.getStars() > 5) {
            throw new Exception("Stars must be between 1 and 5");
        }
        ratingDAO.saveRating(rating);
    }
}
