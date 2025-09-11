package com.handedereli.concert_app.repository;

import com.handedereli.concert_app.entities.Concert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LineUpRepository extends JpaRepository<Concert, Integer>
{
}
