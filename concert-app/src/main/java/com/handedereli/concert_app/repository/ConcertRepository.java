package com.handedereli.concert_app.repository;

import com.handedereli.concert_app.entities.Concert;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface ConcertRepository extends JpaRepository<Concert, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Concert> findById(Long id);
}

