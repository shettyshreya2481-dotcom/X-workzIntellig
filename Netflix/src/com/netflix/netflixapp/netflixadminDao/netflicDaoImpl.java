package com.netflix.netflixapp.netflixadminDao;

import com.netflix.netflixapp.moviedetail.MovieDetails;
import com.netflix.netflixapp.moviedetail.MovieValidation;

public class netflicDaoImpl implements netflixDao    {

    MovieDetails movies[];
    int index;

    public netflicDaoImpl(int size){
        System.out.println("netflixDaoImpl Constructor Invoked!!1");
        this.movies=new MovieDetails[size];



    }
    @Override
    public boolean addMovieDetails(MovieDetails movie) {
       boolean isAdded=false;
    if(movie!=null){
            this.movies[index++]=movie;
    isAdded=true;
}


        return isAdded;
    }

    @Override
    public void getMovieDetails() {
        System.out.println("GetMovieDetails:-");
        for(MovieDetails movie:this.movies){
            if(movie!=null){
            System.out.println(movie);
        }

    }}

    @Override
    public boolean updateMovieRatingByName(String existingMovieName, int ratings) {
        boolean isUpdated=false;
        for(MovieDetails movie:this.movies){
            if(movie!=null){
            if(movie.getMovieName().equals(existingMovieName)){
                movie.setRatings(ratings);
                isUpdated=true;
            }
        }}

        return isUpdated;
    }

    @Override
    public boolean deleteMovieById(int existingId) {
        boolean isDelete=false;
        for(int index=0;index< this.movies.length;index++){
            MovieDetails movieInfo=this.movies[index];
            if(movieInfo!=null){
                if(existingId == movieInfo.getMovieId()){
                    movies[index]=null;
                    isDelete=true;
                }
            }
        }
        return isDelete;
    }
}
