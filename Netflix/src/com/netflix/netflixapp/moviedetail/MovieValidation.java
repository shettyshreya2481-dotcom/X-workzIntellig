package com.netflix.netflixapp.moviedetail;

import com.netflix.netflixapp.netflixadminDao.netflicDaoImpl;
import com.netflix.netflixapp.netflixadminDao.netflixDao;

public class MovieValidation {

    public     netflixDao  netflicDaoImpl;
    public netflicDaoImpl netflix;


    public MovieValidation( int size) {
        System.out.println("Movie Validation Constructor Invoked");
        this.netflix = new netflicDaoImpl(size);
this.netflicDaoImpl=new netflicDaoImpl(size);


    }


    public boolean addMovieDetails(MovieDetails movie) {
        boolean isAdded = false;
        boolean isMovieIdAdded = false;
        boolean isMovieNameAdded = false;
        boolean isMovieProductionNameAdded = false;
        boolean isTicketPriceAdded = false;
        boolean isActorNameAdded = false;
        boolean isActressNameAdded = false;
        boolean isRatingsAdded = false;
        boolean isCategoryAdded = false;

        if (movie.getMovieId() > 0) {
            isMovieIdAdded = true;
        }

        if (movie.getMovieName() != null && !movie.getMovieName().isEmpty()) {
            isMovieNameAdded = true;
        }
        if (movie.getActorName() != null && !movie.getActorName().isEmpty()) {
            isActorNameAdded = true;
        }
        if (movie.getActressName() != null && !movie.getActressName().isEmpty()) {
            isActressNameAdded = true;
        }
        if (movie.getProductionName() != null && !movie.getProductionName().isEmpty()) {
            isMovieProductionNameAdded = true;
        }
        if (movie.getTicketPrice() > 0) {
            isTicketPriceAdded = true;
        }
        if (movie.getRatings() > 0) {
            isRatingsAdded = true;
        }

        if (movie.getCategory() != null) {
            isCategoryAdded = true;
        }

        if(isCategoryAdded &&isActorNameAdded &&isActressNameAdded &&
    isMovieIdAdded &&isMovieNameAdded &&isRatingsAdded &&
    isMovieProductionNameAdded &&isTicketPriceAdded) {
           this. netflix.addMovieDetails(movie);
           isAdded=true;
        }
return isAdded;
}

    public void getMovieDetails(){
        this.netflix.getMovieDetails();
    }

    public boolean updateMovieRatingByName(String existingMovieName, int ratings){
        return this.netflix.updateMovieRatingByName(existingMovieName,ratings);
    }

    public boolean deleteMovieById(int existingId){
        return  this.netflix.deleteMovieById(existingId);
    }



}