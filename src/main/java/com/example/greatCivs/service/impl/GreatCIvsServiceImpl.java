package com.example.greatCivs.service.impl;

import com.example.greatCivs.model.dto.GreatCivsDTO;
import com.example.greatCivs.model.entity.GreatCivs;
import com.example.greatCivs.repository.GreatCivsRepository;
import com.example.greatCivs.service.GreatCIvsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GreatCIvsServiceImpl implements GreatCIvsService {

    private final GreatCivsRepository greatCivsRepository;

    @Autowired
    public GreatCIvsServiceImpl(GreatCivsRepository greatCivsRepository){
        this.greatCivsRepository = greatCivsRepository;
    }
    @Override
    public GreatCivsDTO create(GreatCivsDTO dto) {
        GreatCivs greatCivs = GreatCivs.builder()
                .name(dto.getName())
                .region(dto.getRegion())
                .population(dto.getPopulation())
                .year(dto.getYear())
                .build();

        greatCivs = greatCivsRepository.save(greatCivs);
        return mapToDTO(greatCivs);
    }

    @Override
    public GreatCivsDTO getById(Long id) {
        return greatCivsRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("GreatCivs not found with id: " + id));
    }

    @Override
    public List<GreatCivsDTO> getAll() {
        return greatCivsRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GreatCivsDTO update(GreatCivsDTO dto) {
        GreatCivs greatCivs = GreatCivs.builder()
                .id(dto.getId())
                .name(dto.getName())
                .region(dto.getRegion())
                .population(dto.getPopulation())
                .year(dto.getYear())
                .build();

        greatCivs = greatCivsRepository.save(greatCivs);
        return mapToDTO(greatCivs);
    }

    @Override
    public void delete(Long id) {
        if (!greatCivsRepository.existsById(id)){
            throw new RuntimeException("GreatCivs is not found");
        }
        greatCivsRepository.deleteById(id);
    }

    private GreatCivsDTO mapToDTO(GreatCivs greatCivs) {
        return GreatCivsDTO.builder()
                .id(greatCivs.getId())
                .name(greatCivs.getName())
                .region(greatCivs.getRegion())
                .population(greatCivs.getPopulation())
                .year(greatCivs.getYear())
                .build();
    }
}
