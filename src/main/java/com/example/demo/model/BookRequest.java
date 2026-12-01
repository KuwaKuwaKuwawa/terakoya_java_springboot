package com.example.demo.model;

public class BookRequest {
  private String title;
  private String author;
  // 演習問題1-1: 書籍のページ数を保持するフィールド
  private int pages;

  public BookRequest() {
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  // 演習問題1-1: pagesフィールドのgetterとsetterを追加
  public int getPages() {
    return pages;
  }

  public void setPages(int pages) {
    this.pages = pages;
  }
}
