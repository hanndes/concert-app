package com.handedereli.concert_app.controller;


import com.handedereli.concert_app.dto.response.LineUpResponse;
import com.handedereli.concert_app.service.LineUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lineup")
@RequiredArgsConstructor
public class LineUpController {
    private final LineUpService lineUpService;

    @GetMapping
    public Page<LineUpResponse> getAllConcerts(
            @PageableDefault(size = 8, sort = "concertDate", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return lineUpService.getAllConcerts(pageable);
    }

    // ✅ ID ile tek bir konseri getir
    @GetMapping("/{id}")
    public LineUpResponse getConcertById(@PathVariable Long id) {
        return lineUpService.getConcertById(id);
    }

}
