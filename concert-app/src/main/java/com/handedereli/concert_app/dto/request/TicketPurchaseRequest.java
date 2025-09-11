package com.handedereli.concert_app.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketPurchaseRequest {
    private Long userId;
    private List<TicketItem> tickets;

}
