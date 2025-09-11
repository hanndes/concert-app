package com.handedereli.concert_app.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketItem {
    private Long userId;

    private Long concertId;

    private int quantity;

}
