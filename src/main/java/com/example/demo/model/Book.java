package com.example.demo.model;

public class Book {
  private int id;
  private String title;
  private String author;
  private int pages; // 演習問題1-1: 書籍のページ数を保持するフィールド

  // Constructors
  public Book() {
  }

  public Book(int id, String title, String author, int pages) {
    this.id = id;
    this.title = title;
    this.author = author;
    // 演習問題1-1:pagesフィールドを追加したコンストラクタ
    this.pages = pages;
  }

  // Getters and Setters
  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getPages() {
    return pages;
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

  // 演習問題1-1:pagesフィールドのgetterとsetterを追加
  public void setPages(int pages) {
    this.pages = pages;
  }

  public String getTitle() {
    return title;
  }
}
