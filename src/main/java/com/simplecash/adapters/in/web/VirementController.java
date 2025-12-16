package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.VirementUseCase;
import com.simplecash.dto.VirementDTO;
import com.simplecash.dto.VirementResultDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementUseCase virementUseCase;

    @PostMapping
    public ResponseEntity<VirementResultDTO> virement(@RequestBody @Valid VirementDTO dto) {
        VirementResultDTO result = virementUseCase.virement(dto);
        return ResponseEntity.ok(result);
    }
}
