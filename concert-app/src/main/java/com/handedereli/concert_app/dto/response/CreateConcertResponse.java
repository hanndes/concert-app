package com.handedereli.concert_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateConcertResponse {
    private String title;
    private BigDecimal price;
    private int capacity;
    private String imageUrl;
}
