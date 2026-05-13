package com.LM.demo.Repository;

import com.LM.demo.Model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    @Query("""
        SELECT DISTINCT b
        FROM Book b
        LEFT JOIN FETCH b.authors
        LEFT JOIN FETCH b.category
        WHERE b.id = :id
    """)
    Optional<Book> findDetailedBookById(@Param("id") Long id);

    @Query("""
        SELECT DISTINCT b
        FROM Book b
        LEFT JOIN b.authors a
        LEFT JOIN b.category c
        WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(a.name) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(c.name) LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    Page<Book> searchBooks(
            @Param("query") String query,
            Pageable pageable
    );

    Page<Book> findByAvailableCopiesGreaterThan(
            Integer count,
            Pageable pageable
    );
}
