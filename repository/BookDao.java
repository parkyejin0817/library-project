package org.example.springjdbc.library.repository;

import lombok.RequiredArgsConstructor;
import org.example.springjdbc.library.domain.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


//@Repository
@RequiredArgsConstructor
public class BookDao {

    private final JdbcTemplate jdbcTemplate;

    //save
    public void save(Book book) {
        String sql = "insert into books (title, author) values (?, ?)";
        jdbcTemplate.update(sql, book.getTitle(), book.getAuthor());
    }

    //crud
}
