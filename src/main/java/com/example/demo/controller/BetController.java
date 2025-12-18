package com.example.demo.controller;

import com.example.demo.model.BetStatus;
import com.example.demo.modeldto.BetDTO;
import com.example.demo.service.BetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bets")
@RequiredArgsConstructor
@Tag(name = "Ставки", description = "API для управления ставками")
@SecurityRequirement(name = "bearerAuth")
public class BetController {
    private final BetService betService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    @Operation(summary = "Получить все ставки", description = "Только для администраторов и модераторов")
    public ResponseEntity<List<BetDTO>> getAllBets() {
        return ResponseEntity.ok(betService.getAllBets());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить ставку по ID")
    public ResponseEntity<BetDTO> getBetById(@PathVariable Long id) {
        return betService.getBetById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR') or authentication.principal.idUser == #userId")
    @Operation(summary = "Получить ставки пользователя")
    public ResponseEntity<List<BetDTO>> getBetsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(betService.getBetsByUser(userId));
    }

    @PostMapping
    @Operation(summary = "Создать ставку")
    public ResponseEntity<BetDTO> createBet(@Valid @RequestBody BetDTO betDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(betService.createBet(betDTO));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    @Operation(summary = "Обновить статус ставки", description = "Только для администраторов и модераторов")
    public ResponseEntity<BetDTO> updateBetStatus(@PathVariable Long id, @RequestParam BetStatus status) {
        return ResponseEntity.ok(betService.updateBetStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить ставку", description = "Только для администраторов")
    public ResponseEntity<Void> deleteBet(@PathVariable Long id) {
        betService.deleteBet(id);
        return ResponseEntity.noContent().build();
    }
}


