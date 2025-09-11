package com.handedereli.concert_app.service;

import com.handedereli.concert_app.dto.response.LineUpResponse;
import com.handedereli.concert_app.entities.Concert;
import com.handedereli.concert_app.repository.ConcertRepository;
import com.handedereli.concert_app.repository.LineUpRepository;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LineUpService {

    private final LineUpRepository lineUpRepository;
    private final ConcertRepository concertRepository;
    public Page<LineUpResponse> getAllConcerts(Pageable pageable) {
        return lineUpRepository.findAll(pageable)
                .map(LineUpResponse::fromEntity); // Entity → DTO dönüşümü
    }
    @Transactional(readOnly = false)
    public LineUpResponse getConcertById(Long id) {
        Concert concert = concertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Konser bulunamadı"));

        return LineUpResponse.fromEntity(concert);
    }
}