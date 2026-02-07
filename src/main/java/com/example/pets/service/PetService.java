package com.example.pets.service;

import com.example.pets.model.dto.PetDTO;

import java.util.List;

public interface PetService {

    PetDTO create(PetDTO dto);

    PetDTO getById(Long id);

    List<PetDTO> getAll();

    PetDTO update(Long id, PetDTO dto);

    void delete(Long id);

}