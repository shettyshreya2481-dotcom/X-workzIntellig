package com.netflix.netflixapp.netflixadminDao;

import com.netflix.netflixapp.moviedetail.MovieDetails;

public interface netflixDao {

    public boolean addMovieDetails(MovieDetails movie);
    public void getMovieDetails();
    public boolean updateMovieRatingByName(String existingMovieName,int ratings);
    public boolean deleteMovieById(int existingId);


}
