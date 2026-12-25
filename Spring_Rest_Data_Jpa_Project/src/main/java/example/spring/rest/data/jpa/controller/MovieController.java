package example.spring.rest.data.jpa.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import example.spring.rest.data.jpa.exception.MovieNotFound;
import example.spring.rest.data.jpa.model.Movie;
import example.spring.rest.data.jpa.service.MovieService;


@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping
    public Collection<Movie> retriveAll()
    {
        return movieService.retriveAll();
    }

    //@GetMapping("{movieID}")
//public Movie retrieveOne(@PathVariable("movieID") Integer movieId)
//{
//	Movie foundMovie= movieService.retrieveOne(movieId);
//	if(foundMovie==null)
//	throw new MovieNotFoundException("Unable to find the movie...");
//	return foundMovie;
//}
    @GetMapping("{movieID}")
    public ResponseEntity<Movie> retrieveOne(@PathVariable("movieID") Integer movieId)
    {
        ResponseEntity<Movie> responseEntity=
                ResponseEntity.notFound().build();

        Movie foundMovie= movieService.retrieveOne(movieId);
        if(foundMovie!=null)
        {
            responseEntity=ResponseEntity.ok(foundMovie);
        }
        return responseEntity;
    }
    @GetMapping("/with-genre/{genre}")
    public Collection<Movie> getMoviesByGenre(@PathVariable String genre)
    {
        return movieService.getMoviesByGenre(genre);
    }
    @GetMapping("/with-year-before/{year}")
    public Collection<Movie> getMoviesByYear(@PathVariable int year){
        return movieService.getMoviesByYearBefore(year);
    }
    @GetMapping("/with-year-between/{min}/and/{max}")
    public Collection<Movie> getMoviesByYearBetween(@PathVariable int min,@PathVariable int max) {
        return movieService.getMoviesByYearBetween(min,max);
    }
    @PostMapping
    public Movie create(@RequestBody Movie newMovie)
    {
        System.out.println("Movie Received for creation :"+newMovie);
        return movieService.create(newMovie);
    }
    @PutMapping
    public Movie update(@RequestBody Movie existingModifiedMovie)
    {
        System.out.println("Movie Received for updation:"+existingModifiedMovie);
        return movieService.update(existingModifiedMovie);
    }
    @DeleteMapping("/{movieId}")
    public void delete(@PathVariable Integer movieId)
    {
        movieService.delete(movieId);
    }
}