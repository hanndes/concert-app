package com.handedereli.concert_app.repository;

import com.handedereli.concert_app.entities.Ticket;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM tickets t WHERE t.concert.id = :concertId AND t.sold = false")
    List<Ticket> findByConcertAndSoldFalse(@Param("concertId") Long concertId, Pageable pageable);

}
