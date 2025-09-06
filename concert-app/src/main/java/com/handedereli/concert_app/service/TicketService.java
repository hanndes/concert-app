package com.handedereli.concert_app.service;

import com.handedereli.concert_app.dto.request.TicketRequest;
import com.handedereli.concert_app.dto.response.TicketResponse;
import com.handedereli.concert_app.entities.Concert;
import com.handedereli.concert_app.entities.User;
import com.handedereli.concert_app.repository.ConcertRepository;
import com.handedereli.concert_app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TicketService {
private final ConcertRepository concertRepository;
private final UserRepository userRepository;

@Transactional
public TicketResponse buyTicket(TicketRequest request) {
    Concert concert = concertRepository.findById(request.getConcertId())
            .orElseThrow(() -> new RuntimeException("Konser bulunamadı"));

    int quantity = request.getQuantity();
    BigDecimal totalPrice = concert.getPrice().multiply(BigDecimal.valueOf(quantity));

    // Kullanıcıyı al (örnek olarak)
    User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

    // Stok kontrolü
    if (concert.getRemaining() < quantity) {
        throw new RuntimeException("Yeterli bilet yok");
    }

    // Bütçe kontrolü
    if (user.getBudget().compareTo(totalPrice) < 0) {
        throw new RuntimeException("Yetersiz bütçe");
    }

    // Güncellemeler
    concert.setSold(concert.getSold() + quantity);
    concert.setRemaining(concert.getRemaining() - quantity);
    concertRepository.save(concert);

    user.setBudget(user.getBudget().subtract(totalPrice));
    userRepository.save(user);

    // Yanıt oluştur
    TicketResponse response = new TicketResponse();
    response.setConcertName(concert.getTitle());
    response.setQuantity(quantity);
    response.setTotalPrice(totalPrice);
    response.setMessage("Satın alma başarılı");

    return response;

}
}
