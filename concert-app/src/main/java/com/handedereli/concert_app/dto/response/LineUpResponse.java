package com.handedereli.concert_app.dto.response;


import com.handedereli.concert_app.entities.Concert;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LineUpResponse(
        Long id,
        String title,
        LocalDateTime concertDate,
        BigDecimal price,
        int capacity,
        int remaining,
        int sold,
        String imageUrl
) {
    public static LineUpResponse fromEntity(Concert c) {
        return new LineUpResponse(
                c.getId(),
                c.getTitle(),
                c.getConcertDate(),        // Entity’de alanın adı "date"
                c.getPrice(),
                c.getCapacity(),
                c.getRemaining(),
                c.getSold(),
                c.getImageUrl()
        );
    }
}
