package com.alura.literAluraChallenge.Repository;

import com.alura.literAluraChallenge.Models.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

    @Query(value = "SELECT * FROM books b WHERE :language = ANY(b.languages)", nativeQuery = true)
    List<Book> findBooksByLanguage(@Param("language") String language);
}
