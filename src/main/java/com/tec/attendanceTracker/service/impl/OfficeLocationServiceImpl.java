package com.tec.attendanceTracker.service.impl;

import com.tec.attendanceTracker.dto.OfficeLocationDTO;
import com.tec.attendanceTracker.mapper.OfficeLocationMapper;
import com.tec.attendanceTracker.models.OfficeLocation;
import com.tec.attendanceTracker.repository.OfficeLocationRepository;
import com.tec.attendanceTracker.service.OfficeLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OfficeLocationServiceImpl implements OfficeLocationService {

    private final OfficeLocationRepository repository;
    private final OfficeLocationMapper mapper;

    @Override
    public OfficeLocationDTO createLocation(OfficeLocationDTO dto) {
        final Long SINGLE_ID = 1L;

        // Check if record with id 1 exists
        OfficeLocation existing = repository.findById(SINGLE_ID).orElse(new OfficeLocation());

        // Map new values into existing entity
        mapper.updateEntity(existing, dto);

        // Ensure the ID is 1
        existing.setId(SINGLE_ID);

        // Save it
        OfficeLocation saved = repository.save(existing);

        return mapper.toDto(saved);
    }


    @Override
    public OfficeLocationDTO getLocationById(Long id) {
        OfficeLocation entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Office location not found with ID: " + id));
        return mapper.toDto(entity);
    }

    @Override
    public List<OfficeLocationDTO> getAllLocations() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OfficeLocationDTO updateLocation(Long id, OfficeLocationDTO dto) {
        OfficeLocation existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Office location not found with ID: " + id));

        mapper.updateEntity(existing, dto);
        OfficeLocation updated = repository.save(existing);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteLocation(Long id) {
        if (!repository.existsById(id)) throw new RuntimeException("Office location not found with ID: " + id);
        repository.deleteById(id);
    }
}
