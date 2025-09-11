package com.handedereli.concert_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MultiTicketResponse {
    private String message;
    private int totalTickets;
    private BigDecimal totalPrice;
}

