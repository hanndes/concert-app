package com.handedereli.concert_app.service;


import com.handedereli.concert_app.dto.request.CreateConcertRequest;
import com.handedereli.concert_app.dto.request.UpdateConcertRequest;
import com.handedereli.concert_app.dto.response.CreateConcertResponse;
import com.handedereli.concert_app.dto.response.UpdateConcertResponse;
import com.handedereli.concert_app.entities.Concert;
import com.handedereli.concert_app.entities.Ticket;
import com.handedereli.concert_app.repository.ConcertRepository;
import com.handedereli.concert_app.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.IntStream;


@Service
@RequiredArgsConstructor
public class AdminConcertService {

    private final ConcertRepository concertRepository;
    private final TicketRepository ticketRepository;

    @Transactional
    public CreateConcertResponse createConcert(CreateConcertRequest request) {
        Concert concert = new Concert();
        concert.setTitle(request.getTitle());
        concert.setConcertDate(request.getDate());
        concert.setPrice(request.getPrice());
        concert.setCapacity(request.getCapacity());
        concert.setRemaining(request.getCapacity());
        concert.setImageUrl(request.getImageUrl());
        concert.setSold(0);

        concertRepository.save(concert);

        // Biletleri oluştur
        List<Ticket> tickets = IntStream.range(0, request.getTicketCount())
                .mapToObj(i -> {
                    Ticket ticket = new Ticket();
                    ticket.setConcert(concert);
                    ticket.setSold(false);
                    return ticket;
                })
                .toList();

        ticketRepository.saveAll(tickets);

        // DTO dönüşü
        CreateConcertResponse response = new CreateConcertResponse();
        response.setTitle(concert.getTitle());
        response.setPrice(concert.getPrice());
        response.setCapacity(concert.getCapacity());
        response.setImageUrl(concert.getImageUrl());

        return response;
    }

    @Transactional
    public void deleteConcert(Long concertId) {
        Concert concert = concertRepository.findById(concertId)
                .orElseThrow(() -> new RuntimeException("Konser bulunamadı"));

        concertRepository.delete(concert);
    }

    @Transactional
    public UpdateConcertResponse updateConcert(UpdateConcertRequest request) {
        Concert concert = concertRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Konser bulunamadı"));

        int oldCapacity = concert.getCapacity();
        int newCapacity = request.getCapacity();

        concert.setTitle(request.getTitle());
        concert.setConcertDate(request.getDate());
        concert.setCapacity(newCapacity);

        // Kapasite artmışsa yeni bilet üret
        if (newCapacity > oldCapacity) {
            int ticketsToAdd = newCapacity - oldCapacity;
            for (int i = 0; i < ticketsToAdd; i++) {
                Ticket ticket = new Ticket();
                ticket.setConcert(concert);
                ticket.setSold(false);
                ticket.setUsed(false);
                concert.getTickets().add(ticket);
            }

            // remaining alanını da güncelle
            concert.setRemaining(concert.getRemaining() + ticketsToAdd);
        }

        concertRepository.save(concert);

        return new UpdateConcertResponse(
                concert.getId(),
                concert.getTitle(),
                concert.getConcertDate(),
                concert.getCapacity()
        );

    }
    }
