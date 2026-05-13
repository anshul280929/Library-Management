package com.LM.demo.Repository;

import com.LM.demo.Model.BorrowRecord;
import com.LM.demo.Model.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByUserId(Long userId);

    List<BorrowRecord> findByStatus(BorrowStatus status);

    @Query("""
        SELECT br
        FROM BorrowRecord br
        WHERE br.status = 'BORROWED'
          AND br.dueDate < :today
    """)
    List<BorrowRecord> findOverdueBooks(LocalDate today);

    @Query("""
        SELECT br
        FROM BorrowRecord br
        WHERE br.user.id = :userId
          AND br.book.id = :bookId
          AND br.status = 'BORROWED'
    """)
    Optional<BorrowRecord> findActiveBorrowRecord(
            Long userId,
            Long bookId
    );
}
