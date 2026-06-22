package com.netflix.netflixapp.user;

import com.netflix.netflixapp.constants.Category;
import com.netflix.netflixapp.moviedetail.MovieDetails;
import com.netflix.netflixapp.moviedetail.MovieValidation;
import com.netflix.netflixapp.netflixadminDao.netflicDaoImpl;

import java.util.Scanner;

public class runner {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size ");
        int size = sc.nextInt();
        MovieValidation netflix = new MovieValidation(size);


        for (int index = 0; index < size; index++) {
            MovieDetails movie = new MovieDetails();

            System.out.println("Enter the Movie Id");
            int id = sc.nextInt();
            movie.setMovieId(id);

            System.out.println("Enter the Movie Name");
            sc.nextLine();
            String movieName = sc.nextLine();
            movie.setMovieName(movieName);

            System.out.println("Enter the Production Name:");
            String productionName = sc.nextLine();
            movie.setProductionName(productionName);


            System.out.println("Enter Actor Name:");
            String actorName = sc.nextLine();
            movie.setActorName(actorName);

            System.out.println("Enter Actress Name:");
            String actressName = sc.nextLine();
            movie.setActressName(actressName);

            System.out.println("Enter the Category:");
            String stringCategory=sc.nextLine();
            Category category=Category.valueOf(stringCategory.toUpperCase());
            movie.setCategory(category);

            System.out.println("Ratings:");
            int ratings=sc.nextInt();
            movie.setRatings(ratings);


            System.out.println("Enter Ticket Price:");
            double ticketPrice = sc.nextDouble();
            movie.setTicketPrice(ticketPrice);


          boolean isAdded=  netflix.addMovieDetails(movie);
            System.out.println(isAdded);

        }


        String yesOrNo = null;

        do {
            System.out.println("Press 1 to getInfoAbout Movies:");
            System.out.println("Press 2 to update rating");
            System.out.println("Press 3 Delete Movie");

            System.out.println("Enter the Option:");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Info About The Movie");
                    netflix.getMovieDetails();
                    break;


                case 2:
                    System.out.println("Existing Name Of Movie:");
                    sc.nextLine();
                    String movieName = sc.nextLine();
                    System.out.println("Update Rating:");
                    int rating = sc.nextInt();

                    netflix.updateMovieRatingByName(movieName, rating);

                    break;

                case 3:
                    System.out.println("Delete Movie By Id");
                    System.out.println("Enter Movie Id:");
                    int id = sc.nextInt();
                    netflix.deleteMovieById(id);
                    break;

                default:
                    System.out.println("Please Provide Proper Input..");
                    break;
            }
            System.out.println("Enter YesOrNo:");
sc.nextLine();
            yesOrNo=sc.nextLine();
        }    while (yesOrNo.equalsIgnoreCase("yes")) ;

sc.close();
    }
}