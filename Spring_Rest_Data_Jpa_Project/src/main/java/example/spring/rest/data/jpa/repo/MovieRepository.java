package example.spring.rest.data.jpa.repo;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import example.spring.rest.data.jpa.model.Movie;


//@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Collection<Movie> findByGenre(String genre);

}