package com.alura.literAluraChallenge.Models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

    @Id
    private Long gutendexId;
    private java.lang.String title;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors = new ArrayList<>();
    private List<String> languages = new ArrayList<>();
    private Integer donwloadCount;

    public Book() {}

    public Book(Long gutendexId, java.lang.String title, List<Author> authors, List<String> languages, Integer donwloadCount) {
        this.gutendexId = gutendexId;
        this.title = title;
        this.authors = authors;
        this.languages = languages;
        this.donwloadCount = donwloadCount;
    }
    public Long getGutendexId() {
        return gutendexId;
    }

    public java.lang.String getTitle() {
        return title;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public Integer getDonwloadCount(){
        return donwloadCount;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }
}
