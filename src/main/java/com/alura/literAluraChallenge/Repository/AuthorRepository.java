package com.alura.literAluraChallenge.Repository;

import com.alura.literAluraChallenge.Models.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
    @Query("SELECT a FROM Author a JOIN FETCH a.books")
    List<Author> findAllWithBooks();

    @Query("SELECT a FROM Author a WHERE a.birth_year IS NOT NULL AND (a.death_year IS NULL OR a.death_year >= :year)")
    List<Author> findAliveAuthors(@Param("year") String currentYear);
}