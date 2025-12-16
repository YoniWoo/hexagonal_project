package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.GerantUseCase;
import com.simplecash.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gerants")
@RequiredArgsConstructor
public class GerantController {

    private final GerantUseCase gerantUseCase;

    @GetMapping
    public List<GerantDTO> getAll() {
        return gerantUseCase.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<GerantDTO> getById(@PathVariable Long id) {
        return gerantUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<GerantDTO> create(@RequestBody @Valid GerantCreateDTO dto) {
        GerantDTO created = gerantUseCase.create(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("{id}")
    public ResponseEntity<GerantDTO> update(@PathVariable Long id,
                                            @RequestBody @Valid GerantUpdateDTO dto) {
        return gerantUseCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gerantUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
