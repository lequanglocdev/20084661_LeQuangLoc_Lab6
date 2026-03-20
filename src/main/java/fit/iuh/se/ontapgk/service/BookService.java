package fit.iuh.se.ontapgk.service;

import fit.iuh.se.ontapgk.model.Book;
import fit.iuh.se.ontapgk.responsitory.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo){
        this.repo=repo;
    }

    public List<Book> getAll(){
        return repo.findAll();
    }

    public Book getById(int id){
        return repo.findById(id);
    }

    public void create(Book b){
        repo.save(b);
    }

    public void update(Book b){
        repo.update(b);
    }

    public void delete(int id){
        repo.delete(id);
    }

    public List<Book> search(String keyword){
        return repo.search(keyword);
    }
}
