package com.alura.literAluraChallenge.Models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
    private List<Book> books = new ArrayList<>();
    private String birth_year;
    private String death_year;

    public Author() {}

    public Author(String name, List<Book> books, String birthYear, String deathYear) {
        this.name = name;
        this.books = books;
        this.birth_year = birthYear;
        this.death_year = deathYear;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public String getBirth_year() {
        return birth_year;
    }

    public String getDeath_year() {
        return death_year;
    }

    public void setBirth_year(String birth_year) {
        this.birth_year = birth_year;
    }

    public void setDeath_year(String death_year) {
        this.death_year = death_year;
    }
}
