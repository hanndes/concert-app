package com.handedereli.concert_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UpdateConcertResponse {
    private Long id;
    private String title;
    private LocalDateTime date;
    private Integer capacity;
}
