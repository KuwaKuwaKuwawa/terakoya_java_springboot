package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
  private final List<Book> books = new ArrayList<>();

  // 演習問題1-1: 書籍のページ数を保持するフィールドを追加
  public BookRepository() {
    books.add(new Book(1, "本1", "著者1", 100));
    books.add(new Book(2, "本2", "著者2", 200));
  }

  public List<Book> findAll() {
    return new ArrayList<>(books);
  }

  public Book findById(int id) {
    return books.stream()
        .filter(book -> book.getId() == id)
        .findFirst()
        .orElse(null);
  }

  public Book save(Book book) {
    books.add(book);
    return book;
  }

  public boolean deleteById(int id) {
    return books.removeIf(book -> book.getId() == id);
  }

  public int nextId() {
    return books.stream().mapToInt(Book::getId).max().orElse(0) + 1;
  }

  // 演習問題1-3：著者名で書籍を検索するメソッドを追加
  public List<Book> findByAuthor(String author) {
    List<Book> result = new ArrayList<>();
    for (Book book : books) {
      if (book.getAuthor().equalsIgnoreCase(author)) {
        result.add(book);
      }
    }
    return result;
  }
}
