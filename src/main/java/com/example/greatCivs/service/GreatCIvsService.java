package com.example.greatCivs.service;

import com.example.greatCivs.model.dto.GreatCivsDTO;
import java.util.List;

public interface GreatCIvsService {
    GreatCivsDTO create(GreatCivsDTO dto);
    GreatCivsDTO getById(Long id);
    List<GreatCivsDTO> getAll();
    GreatCivsDTO update(GreatCivsDTO dto);
    void delete(Long id);
}
