package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.CompteUseCase;
import com.simplecash.dto.CompteCreateDTO;
import com.simplecash.dto.CompteDTO;
import com.simplecash.dto.CompteOperationDTO;
import com.simplecash.dto.CompteUpdateDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteUseCase compteUseCase;

    @PostMapping("/client/{clientId}")
    public ResponseEntity<CompteDTO> create(@PathVariable Long clientId,
                                            @RequestBody @Valid CompteCreateDTO dto) {
        CompteDTO created = compteUseCase.create(clientId, dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("{id}")
    public ResponseEntity<CompteDTO> getById(@PathVariable Long id) {
        return compteUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/client/{clientId}")
    public List<CompteDTO> getByClient(@PathVariable Long clientId) {
        return compteUseCase.getByClient(clientId);
    }

    @PatchMapping("{id}")
    public ResponseEntity<CompteDTO> update(@PathVariable Long id,
                                            @RequestBody @Valid CompteUpdateDTO dto) {
        return compteUseCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/credit")
    public ResponseEntity<CompteDTO> credit(@RequestBody @Valid CompteOperationDTO dto) {
        CompteDTO result = compteUseCase.credit(dto.compteId(), dto.montant());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/debit")
    public ResponseEntity<CompteDTO> debit(@RequestBody @Valid CompteOperationDTO dto) {
        CompteDTO result = compteUseCase.debit(dto.compteId(), dto.montant());
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        compteUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
