package com.handedereli.concert_app.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity(name = "tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Concert concert;

    @ManyToOne
    private User owner; // satın alan kullanıcı

    private boolean sold = false;

    private boolean used = false; // konser girişinde kullanıldı mı

    private LocalDateTime soldAt;



}
