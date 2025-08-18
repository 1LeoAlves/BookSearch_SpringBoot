package com.alura.literAluraChallenge.Principal;

import com.alura.literAluraChallenge.Models.APISearchData;
import com.alura.literAluraChallenge.Models.Author;
import com.alura.literAluraChallenge.Models.Book;
import com.alura.literAluraChallenge.Models.BookData;
import com.alura.literAluraChallenge.Repository.AuthorRepository;
import com.alura.literAluraChallenge.Repository.BookRepository;
import com.alura.literAluraChallenge.Services.ConsumeAPI;
import com.alura.literAluraChallenge.Services.ConvertData;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {

    private final String PATH = "https://gutendex.com/books/?";
    Scanner reader = new Scanner(System.in);
    private final ConsumeAPI CONSUME_API = new ConsumeAPI();
    private final ConvertData CONVERT_DATA = new ConvertData();

    private final BookRepository BOOK_REPOSITORY;
    private final AuthorRepository AUTHOR_REPOSITORY;

    public Principal(BookRepository bookRepository, AuthorRepository authorRepository) {

        this.BOOK_REPOSITORY = bookRepository;
        this.AUTHOR_REPOSITORY = authorRepository;
    }

    public void ShowMenu(){

        String menu = """                    
                    1 - Buscar Livro pelo Titulo
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar Livros em um determinado idioma
                                    
                    0 - Sair                 
                    Digite a opção desejada:""";
        var option = -1;
        System.out.println("Bem vindo ao LiterAlura!");
        while (option != 0){
            System.out.println(menu);
            option = reader.nextInt();
            reader.nextLine();

            switch (option){
                case 1:
                    SearchBookByTitle();
                    break;
                case 2:
                    ShowRegisteredBooks();
                    break;
                case 3:
                    ShowRegisteredAuthors();
                    break;
                case 4:
                    ShowAuthorsAliveInCertainYear();
                    break;
                case 5:
                    ShowBooksByLanguage();
                    break;
                case 0:
                    break;
            }
        }
    }

    private void ShowAuthorsAliveInCertainYear() {
        System.out.println("Digite o ano:");
        String year = reader.nextLine().trim().toLowerCase();

        List<Author> authorsList = AUTHOR_REPOSITORY.findAliveAuthors(year);
        authorsList.forEach(this::DisplayAuthor);
    }

    private void ShowBooksByLanguage() {
        String languages = """
                Insira o idioma para buscar:
                es - espanhol
                en - inglês
                fr - francês
                pt - português""";

        System.out.println(languages);
        String language = reader.nextLine().trim().toLowerCase();
        List<Book> booksList = BOOK_REPOSITORY.findBooksByLanguage(language);
        booksList.forEach(this::DisplayBook);
    }

    public void ShowRegisteredAuthors(){
        List<Author> authorsList = AUTHOR_REPOSITORY.findAllWithBooks();
        if(authorsList.isEmpty())
        {
            System.out.println("Nenhum autor registrado! \n");
        }
        else{
            System.out.println("--- AUTORES REGISTRADOS ---");
            authorsList.forEach(this::DisplayAuthor);
        }
    }

    public void ShowRegisteredBooks(){
        List<Book> booksList = BOOK_REPOSITORY.findAll();
        if(booksList.isEmpty())
        {
            System.out.println("Nenhum livro registrado! \n");
        }
        else{
            System.out.println("--- LIVROS REGISTRADOS ---");
            booksList.forEach(this::DisplayBook);
        }
    }

    public void SearchBookByTitle(){
        System.out.println("Digite o titulo do livro:");
        String title = reader.nextLine();
        String endpoint = PATH + "search=" + title.replace(" ", "%20");
        var json = CONSUME_API.obterDados(endpoint);
        APISearchData searchData = CONVERT_DATA.obterDados(json, APISearchData.class);
        Optional<BookData> optionalBookData = searchData.results().stream().findFirst();

        if(optionalBookData.isPresent()){
            BookData bookData = optionalBookData.get();

            List<Author> authors = bookData.authors().stream()
                    .map(pd -> new Author(
                            pd.name(),
                            new ArrayList<>(),
                            pd.birthYear(),
                            pd.deathYear()))
                    .toList();

            Book book = new Book(
                    bookData.id(),
                    bookData.title(),
                    new ArrayList<>(),
                    bookData.languages(),
                    bookData.downloadCount());

            authors.forEach(author -> author.getBooks().add(book));
            book.setAuthors(authors);
            BOOK_REPOSITORY.save(book);
            DisplayBook(book);
        }
        else {
            System.out.println("Livro não encontrado! Tente novamente \n");
        }
    }

    public void DisplayBook(Book book){
        String displaybook = "---- LIVRO -----\n" +
                "Titulo: " + book.getTitle() + "\n" +
                "Autores: " + book.getAuthors().stream()
                .map(Author::getName)
                .collect(Collectors.joining(", ")) + "\n" +
                "Idioma: " + book.getLanguages().toString() + "\n" +
                "Nu. Downloads: " + book.getDonwloadCount() + "\n" +
                "-------------------- \n";
        System.out.println(displaybook);
    }

    public void DisplayAuthor(Author author){
        System.out.println("Autor: " + author.getName() + "\n" +
                "Ano Nasc.: " + author.getBirth_year() + "\n" +
                "Ano Mor.: " + author.getDeath_year() + "\n" +
                "Livros: " + author.getBooks().stream()
                .map(Book::getTitle)
                .collect(Collectors.joining(", ")) + "\n");
    }

}
