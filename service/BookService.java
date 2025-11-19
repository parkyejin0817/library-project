package org.example.springjdbc.library.service;

import lombok.RequiredArgsConstructor;
import org.example.springjdbc.library.domain.Book;
import org.example.springjdbc.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    // 등록
    public Book save(Book book) {
        return repository.save(book);
    }

    // 전체조회
    public List<Book> findAll() {
        return repository.findAll();
    }

    // 단건 조회
    public Optional<Book> findOne(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        // 삭제
        repository.deleteById(id);
    }

        // 수정
}


/**
 * 사용자가 입력 -> controller -> service -> repository -> DB
 * 사용자에게 출력 <- controller <- service <- repository <- DB
 */