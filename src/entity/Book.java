package entity;

import utils.IdGenerator;

public class Book {

    private Integer id;
    private String title;
    private String author;
    private Integer countOfPages;

    public Book(String title, String author, Integer countOfPages) {
        this.id = IdGenerator.generateId();
        this.title = title;
        this.author = author;
        this.countOfPages = countOfPages;
    }

    public String getTitle() {
        return title;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getCountOfPages() {
        return countOfPages;
    }

    public void setCountOfPages(Integer countOfPages) {
        this.countOfPages = countOfPages;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", countOfPages=" + countOfPages +
                '}';
    }
}
