package com.handedereli.concert_app.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "concerts")
public class Concert {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(name = "concert_date", nullable = false)
    private LocalDateTime concertDate;   // DTO.startsAt ile doldurulacak

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private int remaining;        // capacity ile başlatılmalı

    @Column(nullable = false)
    private int sold = 0;

    @OneToMany(mappedBy = "concert", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets = new ArrayList<>();

    @Column(nullable = false)
    private String imageUrl;

    /** DB’ye insert’ten önce güvenli ilk değerler */
    @PrePersist
    void prePersist() {
        if (this.remaining == 0) {
            this.remaining = this.capacity;
        }
        if (this.sold < 0) this.sold = 0;
    }

}
