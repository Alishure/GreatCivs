package com.example.greatCivs.controller;

import com.example.greatCivs.model.dto.GreatCivsDTO;
import com.example.greatCivs.service.GreatCIvsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class GreatCivsController {

    private final GreatCIvsService greatCIvsService;

    @Autowired
    public GreatCivsController(GreatCIvsService greatCIvsService){
        this.greatCIvsService = greatCIvsService;
    }

    @PostMapping
    public ResponseEntity<GreatCivsDTO> create(@RequestBody GreatCivsDTO dto) {
        return ResponseEntity.ok(greatCIvsService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GreatCivsDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(greatCIvsService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<GreatCivsDTO>> getAll() {
        return ResponseEntity.ok(greatCIvsService.getAll());
    }

    @PutMapping
    public ResponseEntity<GreatCivsDTO> update(@RequestBody GreatCivsDTO dto) {
        return ResponseEntity.ok(greatCIvsService.update(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        greatCIvsService.delete(id);
        return ResponseEntity.ok("Civilization deleted succsessfully!");
    }
}
