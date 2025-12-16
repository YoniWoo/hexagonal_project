package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.ConseillerUseCase;
import com.simplecash.dto.ConseillerCreateDTO;
import com.simplecash.dto.ConseillerDTO;
import com.simplecash.dto.ConseillerUpdateDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conseillers")
@RequiredArgsConstructor
public class ConseillerController {

    private final ConseillerUseCase conseillerUseCase;

    @GetMapping
    public List<ConseillerDTO> getAll() {
        return conseillerUseCase.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<ConseillerDTO> getById(@PathVariable Long id) {
        return conseillerUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ConseillerDTO> create(@RequestBody @Valid ConseillerCreateDTO dto) {
        ConseillerDTO created = conseillerUseCase.create(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("{id}")
    public ResponseEntity<ConseillerDTO> update(@PathVariable Long id,
                                                @RequestBody @Valid ConseillerUpdateDTO dto) {
        return conseillerUseCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        conseillerUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/agence/{agenceId}")
    public List<ConseillerDTO> getByAgence(@PathVariable String agenceId) {
        return conseillerUseCase.getByAgence(agenceId);
    }
}
