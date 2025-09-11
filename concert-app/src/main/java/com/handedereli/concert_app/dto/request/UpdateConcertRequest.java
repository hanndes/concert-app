package com.handedereli.concert_app.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateConcertRequest {
    private Long id;
    private String title;
    private LocalDateTime date;
    private String location;
    private Integer capacity;
}

