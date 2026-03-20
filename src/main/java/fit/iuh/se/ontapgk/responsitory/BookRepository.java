package fit.iuh.se.ontapgk.responsitory;


import fit.iuh.se.ontapgk.model.Book;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> findAll(){
        String sql="SELECT * FROM book";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Book.class));
    }

    public Book findById(int id){
        String sql="SELECT * FROM book WHERE id=?";
        return jdbcTemplate.queryForObject(sql,new BeanPropertyRowMapper<>(Book.class),id);
    }

    public void save(Book book){
        String sql="INSERT INTO book(title,author) VALUES(?,?)";
        jdbcTemplate.update(sql,book.getTitle(),book.getAuthor());
    }

    public void update(Book book){
        String sql="UPDATE book SET title=?,author=? WHERE id=?";
        jdbcTemplate.update(sql,book.getTitle(),book.getAuthor(),book.getId());
    }

    public void delete(int id){
        String sql="DELETE FROM book WHERE id=?";
        jdbcTemplate.update(sql,id);
    }

    public List<Book> search(String keyword){
        String sql="SELECT * FROM book WHERE title LIKE ? OR author LIKE ?";
        String like="%"+keyword+"%";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Book.class),like,like);
    }
}

