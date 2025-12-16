package com.simplecash.application.port.in;

import com.simplecash.dto.GerantCreateDTO;
import com.simplecash.dto.GerantDTO;
import com.simplecash.dto.GerantUpdateDTO;

import java.util.List;
import java.util.Optional;

public interface GerantUseCase {
    List<GerantDTO> getAll();
    GerantDTO create(GerantCreateDTO createDTO);
    Optional<GerantDTO> getById(Long id);
    Optional<GerantDTO> update(Long id, GerantUpdateDTO updateDTO);
    void delete(Long id);
}
