package fit.iuh.se.ontapgk.controller;

import fit.iuh.se.ontapgk.model.Book;
import fit.iuh.se.ontapgk.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    private final BookService service;

    public BookController(BookService service){
        this.service=service;
    }

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("books",service.getAll());
        return "index";
    }

    @GetMapping("/add")
    public String addPage(Model model){
        model.addAttribute("book",new Book());
        return "add-book";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Book book){
        service.create(book);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id,Model model){
        model.addAttribute("book",service.getById(id));
        return "edit-book";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Book book){
        service.update(book);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,Model model){
        model.addAttribute("books",service.search(keyword));
        return "index";
    }
}

