package com.simplecash.application.port.in;

import com.simplecash.dto.ConseillerCreateDTO;
import com.simplecash.dto.ConseillerDTO;
import com.simplecash.dto.ConseillerUpdateDTO;

import java.util.List;
import java.util.Optional;

public interface ConseillerUseCase {
    List<ConseillerDTO> getAll();
    ConseillerDTO create(ConseillerCreateDTO createDTO);
    Optional<ConseillerDTO> getById(Long id);
    Optional<ConseillerDTO> update(Long id, ConseillerUpdateDTO updateDTO);
    void delete(Long id);
    List<ConseillerDTO> getByAgence(String agenceId);
}

