package com.simplecash.application.port.in;

import com.simplecash.dto.CompteCreateDTO;
import com.simplecash.dto.CompteDTO;
import com.simplecash.dto.CompteUpdateDTO;
import com.simplecash.dto.CompteOperationDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CompteUseCase {
    CompteDTO create(Long clientId, CompteCreateDTO dto);
    Optional<CompteDTO> getById(Long id);
    List<CompteDTO> getByClient(Long clientId);
    Optional<CompteDTO> update(Long id, CompteUpdateDTO dto);
    void delete(Long id);
    CompteDTO credit(Long compteId, BigDecimal montant);
    CompteDTO debit(Long compteId, BigDecimal montant);
    List<CompteOperationDTO> getOperations(Long compteId);
}
