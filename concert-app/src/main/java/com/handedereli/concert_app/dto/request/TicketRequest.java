package com.handedereli.concert_app.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketRequest {
    private Long userId;

    private Long concertId;   // path’ten set edilecek

    private int quantity;    // kaç adet bilet alınacağı
}
