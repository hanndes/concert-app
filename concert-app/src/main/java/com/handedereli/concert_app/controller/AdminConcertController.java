package com.handedereli.concert_app.controller;

import com.handedereli.concert_app.dto.request.CreateConcertRequest;
import com.handedereli.concert_app.dto.request.UpdateConcertRequest;
import com.handedereli.concert_app.dto.response.CreateConcertResponse;
import com.handedereli.concert_app.dto.response.UpdateConcertResponse;
import com.handedereli.concert_app.service.AdminConcertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/concerts")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminConcertController {

    private final AdminConcertService concertService;

    @PostMapping
    public ResponseEntity<CreateConcertResponse> createConcert(@RequestBody CreateConcertRequest request) {
        return ResponseEntity.ok(concertService.createConcert(request));
    }

    @DeleteMapping("/{concertId}")
    public ResponseEntity<Void> deleteConcert(@PathVariable Long concertId) {
        concertService.deleteConcert(concertId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{concertId}")
    public ResponseEntity<UpdateConcertResponse> updateConcert(@RequestBody UpdateConcertRequest request) {
        return ResponseEntity.ok(concertService.updateConcert(request));
    }

}
