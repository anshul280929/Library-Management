package com.LM.demo.Repository;

import com.LM.demo.Model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface  ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserId(Long userId);
    List<Reservation> findByBookIdAndStatusOrderByReservationDateAsc(
            Long bookId,
            ReservationStatus status
    );
}
