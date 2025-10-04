package com.example.app.books;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private  List<BookModel> books = new ArrayList<>();
    public void addBook(BookModel b){
        books.add(b);
    }
    public List<BookModel> findAll(){
        return books;
    }
}
