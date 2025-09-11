package com.handedereli.concert_app.controller;

import com.handedereli.concert_app.dto.request.TicketPurchaseRequest;
import com.handedereli.concert_app.dto.response.TicketResponse;
import com.handedereli.concert_app.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;


    @PatchMapping("/buy")
    public ResponseEntity<TicketResponse> buyTicket(@RequestBody TicketPurchaseRequest ticketPurchaseRequest) {
        return ResponseEntity.ok(ticketService.buyTicket(ticketPurchaseRequest));
    }
}
