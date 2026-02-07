package com.example.pets.service.impl;

import com.example.pets.model.dto.PetDTO;
import com.example.pets.model.entity.Pet;
import com.example.pets.repository.PetRepository;
import com.example.pets.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;

    @Autowired
    public PetServiceImpl(PetRepository petRepository){
        this.petRepository = petRepository;
    }

    @Override
    public PetDTO create(PetDTO dto){
        Pet pet = Pet.builder()
                .name(dto.getName())
                .type(dto.getType())
                .age(dto.getAge())
                .weight(dto.getWeight())
                .price(dto.getPrice())
                .build();

        pet = petRepository.save(pet);
        return mapToDTO(pet);
    }

    @Override
    public PetDTO getById(Long id){
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("pet not found"));
        return mapToDTO(pet);
    }

    @Override
    public List<PetDTO> getAll(){
        return petRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PetDTO update(Long id, PetDTO dto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    private PetDTO mapToDTO(Pet pet){
        return PetDTO.builder()
                .id(pet.getId())
                .name(pet.getName())
                .type(pet.getType())
                .age(pet.getAge())
                .weight(pet.getWeight())
                .price(pet.getPrice())
                .build();

    }
}
