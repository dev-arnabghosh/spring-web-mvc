package com.app.arnab.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.arnab.bean.Book;

@Controller
@RequestMapping("/book")
public class BookController {

	// 1. display book object and book collection
	@GetMapping("/show")
	public String showData(Model model) {
		Book b1 = new Book(101, "Core Java", "Arnab", 200.00);
		model.addAttribute("bob", b1);
		return "BookData";
	}
	
	@GetMapping("/list")
	public String showCollection(Model model) {
		List<Book> list = Arrays.asList(
				new Book(10, "AA", "XYZ", 200.00),
				new Book(10, "BB", "PQR", 300.00),
				new Book(10, "CC", "MNO", 400.00),
				new Book(10, "DD", "IJK", 500.00)
		);
		model.addAttribute("list", list);
		return "BookList";
	}
}
