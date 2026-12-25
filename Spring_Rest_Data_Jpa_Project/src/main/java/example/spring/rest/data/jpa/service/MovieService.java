package example.spring.rest.data.jpa.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.data.jpa.model.Movie;
import example.spring.rest.data.jpa.repo.MovieRepository;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepo;
    public Collection<Movie> retriveAll()
    {
       return movieRepo.findAll();

    }
    public Movie retrieveOne(Integer movieId)
    {
//        Movie foundMovie = null;
//       Optional<Movie> opMovie = movieRepo.findById(movieId);
//       if (opMovie.isPresent())
//           foundMovie = opMovie.get();
//       return null;
        return movieRepo.findById(movieId).orElse(null);
    }
    public Movie create(Movie newMovie)
    {
Movie savedMovie = movieRepo.save(newMovie);
    return savedMovie;
    }
    public Movie update(Movie existingMovie){

        return movieRepo.save(existingMovie);
    }
    public void delete(Integer movieId){

        movieRepo.deleteById(movieId);
    }

    public Collection<Movie> getMoviesByGenre(String genre){

        return movieRepo.findByGenre(genre);
    }
    public Collection<Movie> getMoviesByYearBefore(int year){
        return movieRepo.findByYear(year);
    }
    public Collection<Movie> getMoviesByYearBetween(int min,int max) {
        return movieRepo.findByYearBetween(min, max);
    }
}