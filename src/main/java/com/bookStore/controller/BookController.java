package com.bookStore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.bookStore.entity.Book;
import com.bookStore.entity.MyBookList;
import com.bookStore.service.BookService;
import com.bookStore.service.EmailService;
// import com.bookStore.service.GeminiService;
import com.bookStore.service.MyBookListService;

import lombok.RequiredArgsConstructor;

// 
import java.util.*;

@Controller
// @RequiredArgsConstructor
public class BookController {
	
	@Autowired
	private BookService service;
	
	@Autowired
	private MyBookListService myBookService;
	@Autowired
	private EmailService emailService;

	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/book_register")
	public String bookRegister() {
		
		return "bookRegister";
	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBook() {
		List<Book>list=service.getAllBook();
//		ModelAndView m=new ModelAndView();
//		m.setViewName("bookList");
//		m.addObject("book",list);
		return new ModelAndView("bookList","book",list);
	}
	
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book b) {
		service.save(b);
		emailService.sendEmail("singhanmoldeep485@gmail.com", "Book Add Succeesfully", "Hi Admin \n Book Name is :"+b.getName()+"\n Book Author is :"+b.getAuthor()+" \n Book Price is :"+b.getPrice());
		return "redirect:/available_books";
	}
	@GetMapping("/my_books")
	public String getMyBooks(Model model)
	{
		List<MyBookList>list=myBookService.getAllMyBooks();
		model.addAttribute("book",list);
		return "myBooks";
	}
	@RequestMapping("/mylist/{id}")
	public String getMyList(@PathVariable("id") int id) {
		Book b=service.getBookById(id);
		MyBookList mb=new MyBookList(b.getId(),b.getName(),b.getAuthor(),b.getPrice());
		myBookService.saveMyBooks(mb);
		return "redirect:/my_books";
	}
	
	@RequestMapping("/editBook/{id}")
	public String editBook(@PathVariable("id") int id,Model model) {
		Book b=service.getBookById(id);
		model.addAttribute("book",b);
		return "bookEdit";
	}
	@RequestMapping("/deleteBook/{id}")
	public String deleteBook(@PathVariable("id")int id) {
		service.deleteById(id);
		return "redirect:/available_books";
	}
	// search feature
	@GetMapping("/search")
public ModelAndView searchBooks(@RequestParam("keyword") String keyword) {
    List<Book> list = service.searchBooks(keyword);
    return new ModelAndView("bookList", "book", list);
}

// to get the my books and send the email

// for spring security
@GetMapping("/error-page")
public String errorPage() {
    return "error-page"; // maps to error-page.html
}

@GetMapping("/logout-page")
public String logoutPage() {
    return "logout-page"; // maps to logout-page.html
}

// private final GeminiService geminiService;

// @PostMapping("/gemini")
// public String askGeminiAPI(@RequestBody String prompt){
// 		return geminiService.askGemini(prompt);
// }


}
