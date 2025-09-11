package com.handedereli.concert_app.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateConcertRequest {

    private String title;

    private BigDecimal price;

    private int capacity;

    private int ticketCount;

    private String imageUrl;

    private LocalDateTime date;
}

