package BTDG.controller;

import BTDG.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class BookController {

    private List<Book> books = Arrays.asList(
            new Book(1, "Java Core", "Author A", 250000),
            new Book(2, "Spring MVC", "Author B", 350000),
            new Book(3, "Spring Boot", "Author C", 450000),
            new Book(4, "Hibernate", "Author D", 200000)
    );

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách sách");
        return "books";
    }

    @GetMapping("/books/{id}")

    public String bookDetail(@PathVariable("id") int id, Model model) {
        Book found = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}
