package com.handedereli.concert_app.service;

import com.handedereli.concert_app.dto.request.TicketPurchaseRequest;
import com.handedereli.concert_app.dto.request.TicketItem;
import com.handedereli.concert_app.dto.response.TicketResponse;
import com.handedereli.concert_app.entities.Concert;
import com.handedereli.concert_app.entities.Ticket;
import com.handedereli.concert_app.entities.User;
import com.handedereli.concert_app.exceptions.InsufficientBalanceException;
import com.handedereli.concert_app.exceptions.NoAvailableTicketsException;
import com.handedereli.concert_app.jwt.JwtService;
import com.handedereli.concert_app.repository.ConcertRepository;
import com.handedereli.concert_app.repository.TicketRepository;
import com.handedereli.concert_app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService {

    private final ConcertRepository concertRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Transactional
    public TicketResponse buyTicket(TicketPurchaseRequest request, String token) {
        String username = jwtService.getUsernameByToken(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı: " + username));

        log.info("🎟️ Satın alma işlemi başlatıldı - Kullanıcı: {}", username);

        BigDecimal totalCost = BigDecimal.ZERO;
        List<Ticket> ticketsToAssign = new ArrayList<>();
        List<String> concertNames = new ArrayList<>();

        for (TicketItem item : request.getTickets()) {
            Concert concert = concertRepository.findById(item.getConcertId())
                    .orElseThrow(() -> new RuntimeException("Konser bulunamadı: ID=" + item.getConcertId()));

            if (concert.getRemaining() < item.getQuantity()) {
                throw new NoAvailableTicketsException("Yeterli bilet yok: " + concert.getTitle());
            }

            List<Ticket> available = ticketRepository.findByConcertAndSoldFalse(
                    concert.getId(),
                    PageRequest.of(0, item.getQuantity())
            );

            BigDecimal cost = concert.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            totalCost = totalCost.add(cost);

            for (Ticket ticket : available) {
                ticket.setOwner(user);
                ticket.setSold(true);
                ticket.setSoldAt(LocalDateTime.now());
                ticketsToAssign.add(ticket);
            }

            concert.setSold(concert.getSold() + item.getQuantity());
            concert.setRemaining(concert.getRemaining() - item.getQuantity());
            concertRepository.save(concert);

            concertNames.add(concert.getTitle());
            log.debug("🎫 {} konserinden {} adet bilet ayrıldı", concert.getTitle(), item.getQuantity());
        }

        if (user.getBudget().compareTo(totalCost) < 0) {
            throw new InsufficientBalanceException("Yetersiz bütçe: " + totalCost + " TL gerekiyor.");
        }

        ticketRepository.saveAll(ticketsToAssign);
        user.setBudget(user.getBudget().subtract(totalCost));
        userRepository.save(user);

        log.info("✅ Satın alma tamamlandı - Toplam: {} TL, Kullanıcı: {}", totalCost, username);

        return TicketResponse.builder()
                .concertName(String.join(", ", concertNames))
                .quantity(ticketsToAssign.size())
                .totalPrice(totalCost)
                .message("Satın alma başarılı")
                .build();
    }
}