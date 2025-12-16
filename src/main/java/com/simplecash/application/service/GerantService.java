package com.simplecash.application.service;

import com.simplecash.application.port.in.GerantUseCase;
import com.simplecash.application.port.out.GerantPersistencePort;
import com.simplecash.domain.model.Gerant;
import com.simplecash.dto.GerantCreateDTO;
import com.simplecash.dto.GerantDTO;
import com.simplecash.dto.GerantUpdateDTO;
import com.simplecash.mapper.GerantMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GerantService implements GerantUseCase {

    private final GerantPersistencePort gerantPersistence;
    private final GerantMapper gerantMapper;

    @Override
    public List<GerantDTO> getAll() {
        return gerantPersistence.findAll()
                .stream()
                .map(gerantMapper::toDto)
                .toList();
    }

    @Override
    public GerantDTO create(GerantCreateDTO createDto) {
        Gerant gerant = gerantMapper.toEntity(createDto);
        Gerant saved = gerantPersistence.save(gerant);
        return gerantMapper.toDto(saved);
    }

    @Override
    public Optional<GerantDTO> getById(Long id) {
        return gerantPersistence.findById(id)
                .map(gerantMapper::toDto);
    }

    @Override
    public Optional<GerantDTO> update(Long id, GerantUpdateDTO updateDto) {
        return gerantPersistence.findById(id)
                .map(existing -> {
                    gerantMapper.updateEntity(existing, updateDto);
                    Gerant updated = gerantPersistence.save(existing);
                    return gerantMapper.toDto(updated);
                });
    }

    @Override
    public void delete(Long id) {
        gerantPersistence.delete(id);
    }
}
