package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.ClientUseCase;
import com.simplecash.dto.ClientCreateDTO;
import com.simplecash.dto.ClientDTO;
import com.simplecash.dto.ClientUpdateDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientUseCase clientUseCase;

    @GetMapping
    public List<ClientDTO> getAll() {
        return clientUseCase.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<ClientDTO> getById(@PathVariable Long id) {
        return clientUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ClientDTO> create(@RequestBody @Valid ClientCreateDTO dto) {
        ClientDTO created = clientUseCase.create(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("{id}")
    public ResponseEntity<ClientDTO> update(@PathVariable Long id,
                                            @RequestBody @Valid ClientUpdateDTO dto) {
        return clientUseCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/conseiller/{conseillerId}")
    public List<ClientDTO> getByConseiller(@PathVariable Long conseillerId) {
        return clientUseCase.getByConseiller(conseillerId);
    }
}
