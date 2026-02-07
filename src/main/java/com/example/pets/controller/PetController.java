package com.example.pets.controller;

import com.example.pets.model.dto.PetDTO;
import com.example.pets.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    private final PetService petService;

    @Autowired
    public PetController(PetService petService){
        this.petService= petService;
    }

    @PostMapping
    public ResponseEntity<PetDTO> create(@RequestBody PetDTO dto){
        return ResponseEntity.ok(petService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(petService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<PetDTO>> getAll(){
        return ResponseEntity.ok(petService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetDTO> update(@PathVariable Long id, @RequestBody PetDTO dto){
     return  ResponseEntity.ok(petService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
