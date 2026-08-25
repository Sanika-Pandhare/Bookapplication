package Bookapplication.demo.Services;

import Bookapplication.demo.Entity.Book;
import Bookapplication.demo.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    public Book updateBook(Integer id, Book book) {

        Book existingBook = bookRepository.findById(id).orElseThrow();

        existingBook.setName(book.getName());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setGenre(book.getGenre());

        return bookRepository.save(existingBook);
    }
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

}