package org.example.springjdbc.library.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springjdbc.library.domain.Book;
import org.example.springjdbc.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    //전체 조회
    @GetMapping
    public String bookList(Model model) {
        List<Book> books = service.findAll();
        model.addAttribute("books", books);

        return "books/list";
    }

    //추가
    // 사용자가 url을 입력하는 것
    @GetMapping("/add")
    public String bookForm() {
        return "books/bookForm";
    }

    @PostMapping("/add")
    public String addBook(@RequestParam("title") String title,
                          @RequestParam("author") String author) {

        Book book = new Book(title, author);
        Book savedBook = service.save(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}")
    public String bookDetail(@PathVariable Long id, Model model) {
        Book book = service.findOne(id).get();
        model.addAttribute("book", book);

        return "books/book";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.delete(id);
        log.info("Book id {} deleted", id);
        return "redirect:/books/add";
    }
}
