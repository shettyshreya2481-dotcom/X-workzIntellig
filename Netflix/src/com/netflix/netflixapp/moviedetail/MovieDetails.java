package com.netflix.netflixapp.moviedetail;

import com.netflix.netflixapp.constants.Category;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Locale;

@Getter
@Setter
@ToString
@EqualsAndHashCode

public class MovieDetails {

    private int movieId;
    private String movieName;
    private String ProductionName;
    private double ticketPrice;
    private String actorName;
    private String actressName;
    private int ratings;
    private Category category;


}
