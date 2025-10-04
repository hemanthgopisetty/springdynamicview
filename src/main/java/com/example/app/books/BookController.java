package com.example.app.books;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService=bookService;
    }
//    @RequestMapping(value = "/product",method = RequestMethod.POST)
    @PostMapping("/books")
    public String addProduct(@RequestParam String name,@RequestParam double price){
       if(name==null || price==0.0)return "home.html" ;
       BookModel book = new BookModel();
       book.setName(name);
       book.setPrice(price);
       bookService.addBook(book);
       return  "redirect:/books";
    }
    @RequestMapping("/books")//this is by default
    public String viewProducts(Model model){
        var books = this.bookService.findAll();
        model.addAttribute("books",books);
        return "book.html";
    }
}
