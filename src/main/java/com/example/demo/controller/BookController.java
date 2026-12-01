package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.model.BookRequest;
import com.example.demo.service.BookService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
//演習問題1-3：著者名で書籍を検索するために@RequestParamをインポート
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class BookController {
  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping("books")
  public List<Book> getBooks() {
    return bookService.getBooks();
  }

  // 書籍の追加
  @PostMapping("/books")
  public Book addBook(@RequestBody BookRequest request) {
    return bookService.addBook(request);
  }

  // 書籍の編集
  @PutMapping("/books/{id}")
  public Book updateBook(@PathVariable int id, @RequestBody BookRequest request) {
    return bookService.updateBook(id, request);
  }

  // 書籍の削除
  @DeleteMapping("/books/{id}")
  public void deleteBook(@PathVariable int id) {
    bookService.deleteBook(id);
  }

  // 演習問題1-2：書籍の詳細情報を取得
  @GetMapping("/books/{id}")
  public Book getBook(@PathVariable int id) {
    return bookService.getBook(id);
  }

  // 演習問題1-3：著者名で書籍を検索
  @GetMapping("/books/search")
  public List<Book> searchBook(@RequestParam String author) {
    return bookService.searchBook(author);
  }
}
