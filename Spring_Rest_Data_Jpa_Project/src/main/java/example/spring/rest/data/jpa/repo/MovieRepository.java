package example.spring.rest.data.jpa.repo;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import example.spring.rest.data.jpa.model.Movie;


//@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Collection<Movie> findByGenre(String genre);
    @Query("from Movie m  where m.year < :yearOfRelease")
    Collection<Movie> findByYear(@Param("yearOfRelease")int year);

    @Query("from Movie m  where m.year between :min and :max")
    Collection<Movie> findByYearBetween(int min,int max);

}