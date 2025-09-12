package com.handedereli.concert_app.controller;

import com.handedereli.concert_app.dto.request.TicketPurchaseRequest;
import com.handedereli.concert_app.dto.response.TicketResponse;
import com.handedereli.concert_app.service.TicketService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;


    @PatchMapping("/buy")
    public ResponseEntity<TicketResponse> buyTicket(
            @RequestBody TicketPurchaseRequest ticketPurchaseRequest,
            HttpServletRequest request
    ) {
        String token = request.getHeader("Authorization").substring(7);
        return ResponseEntity.ok(ticketService.buyTicket(ticketPurchaseRequest, token));
    }
}
