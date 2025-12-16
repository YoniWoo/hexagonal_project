package com.simplecash.application.port.in;

import com.simplecash.dto.AgenceCreateDTO;
import com.simplecash.dto.AgenceDTO;
import com.simplecash.dto.AgenceUpdateDTO;

import java.util.List;
import java.util.Optional;

public interface AgenceUseCase {
    List<AgenceDTO> getAll();
    AgenceDTO create(AgenceCreateDTO createDTO);
    Optional<AgenceDTO> getById(String id);
    Optional<AgenceDTO> update(String id, AgenceUpdateDTO updateDTO);
    void delete(String id);
}

