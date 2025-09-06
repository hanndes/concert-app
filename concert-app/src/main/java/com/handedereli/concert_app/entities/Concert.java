package com.handedereli.concert_app.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity(name = "concerts")
public class Concert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;        // konser adı

    @Column(nullable = false)
    private LocalDateTime startsAt; // tarih-saat

    @Column(nullable = false)
    private BigDecimal price;    // tekil bilet fiyatı

    @Column(nullable = false)
    private int capacity;        // toplam bilet

    @Column(nullable = false)
    private int remaining;        // toplam bilet

    @Column(nullable = false)
    private int sold = 0;        // satılan bilet

    @OneToMany(mappedBy = "concert", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets = new ArrayList<>();


}
