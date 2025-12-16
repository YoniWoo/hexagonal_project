package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.AgenceUseCase;
import com.simplecash.dto.AgenceCreateDTO;
import com.simplecash.dto.AgenceDTO;
import com.simplecash.dto.AgenceUpdateDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceUseCase agenceUseCase;

    @GetMapping
    public List<AgenceDTO> getAll() {
        return agenceUseCase.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<AgenceDTO> getById(@PathVariable String id) {
        return agenceUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AgenceDTO> create(@RequestBody @Valid AgenceCreateDTO dto) {
        AgenceDTO created = agenceUseCase.create(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("{id}")
    public ResponseEntity<AgenceDTO> update(@PathVariable String id,
                                            @RequestBody @Valid AgenceUpdateDTO dto) {
        return agenceUseCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        agenceUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
