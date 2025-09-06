package com.handedereli.concert_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {
    private String concertName;
    private int quantity;
    private BigDecimal totalPrice;
    private String message;
}
