package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import com.example.demo.model.BookRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public List<Book> getBooks() {
    return bookRepository.findAll();
  }

  public Book addBook(BookRequest request) {
    Book newBook = new Book(
        bookRepository.nextId(),
        request.getTitle(),
        request.getAuthor(),
        // 演習問題1-1: 書籍のページ数を保持するフィールドを追加
        request.getPages());
    return bookRepository.save(newBook);
  }

  // 書籍の編集
  public Book updateBook(int id, BookRequest request) {
    Book existingBook = bookRepository.findById(id);
    if (existingBook == null) {
      return null;
    }
    existingBook.setTitle(request.getTitle());
    existingBook.setAuthor(request.getAuthor());
    // 演習問題1-1: 書籍のページ数を保持するフィールドを追加
    existingBook.setPages(request.getPages());
    return existingBook;
  }

  // 書籍の削除
  public void deleteBook(int id) {
    bookRepository.deleteById(id);
  }

  // 演習問題1-2：書籍の詳細情報を取得
  public Book getBook(int id) {
    return bookRepository.findById(id);
  }

  // 演習問題1-3：著者名で書籍を検索
  public List<Book> searchBook(String author) {
    return bookRepository.findByAuthor(author);
  }
}
