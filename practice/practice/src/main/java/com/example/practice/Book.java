package com.example.practice;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue
    private Long id;

    //Entity attributes
    private String title;
    private String author;
    private int yearNum;

    protected Book(){}

    //getters
    public Long getId(){return id;}
    public String getTitle(){return title;}
    public String getAuthor(){return author;}
    public int getYearNum(){return yearNum;}

    //setters
    public Book setTitle(String title){
        this.title = title;
        return this;
    }
    public Book setAuthor(String author){
        this.author = author;
        return this;
    }
    public Book setYearNum(int yearNum){
        this.yearNum = yearNum;
        return this;
    }

    public Book setId(int id) {
        this.id = (long) id;
        return this;
    }
}