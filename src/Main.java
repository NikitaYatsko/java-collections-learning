import entity.Book;
import utils.PrintMenu;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService();

        bookService.addBook(new Book("title", "author", 200));
        bookService.addBook(new Book("title2", "author2", 2020));
        boolean flag = true;
        Scanner sc = new Scanner(System.in);
        PrintMenu.PrintMenu();
        while (flag) {
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Enter a book fields (title, author, pages)");
                    String line = sc.nextLine();
                    String[] books = line.split(", ");
                    String title = books[0];
                    String author = books[1];
                    int pages = Integer.parseInt(books[2]);
                    bookService.addBook(new Book(title, author, pages));
                    break;
                case 2:
                    System.out.println("Enter book's ID");
                    Integer id = sc.nextInt();
                    System.out.println(bookService.getBookById(id));
                    break;
                case 5:
                    bookService.getBooks().forEach(System.out::println);
                    break;



                case 0:
                    flag = false;

            }
        }



        bookService.getBooks().forEach(System.out::println);
    }


}
