package com.new1c.service;


import com.new1c.entity.Generation;
import com.new1c.exception.ResourceNotfoundException;
import com.new1c.payload.GenerationDto;
import com.new1c.repository.GenerationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GenerationService {

    private GenerationRepository generationRepository;

    private ModelMapper modelMapper;
    public GenerationService(GenerationRepository generationRepository, ModelMapper modelMapper) {
        this.generationRepository = generationRepository;
        this.modelMapper = modelMapper;
    }
    public List<GenerationDto> getAllGenerations() {
        List<Generation> allGenerations = generationRepository.findAll();
        List<GenerationDto>dtos=allGenerations.stream().map(r->mapToDto(r)).collect(Collectors.toList());
        return dtos;
    }

    public GenerationDto createGeneration(GenerationDto generationDto) {
        Generation gene=mapToEntity(generationDto);

        Generation savedGeneration = generationRepository.save(gene);
        return mapToDto(savedGeneration);
    }

    public void deleteGeneration(int id) {
        generationRepository.deleteById(id);
    }

    public GenerationDto updateGeneration(GenerationDto generationDto, int id) {
        Generation g = generationRepository.findById(id).get();
        g.setName(generationDto.getName());
        g.setEmail(generationDto.getEmail());
        g.setMobile(generationDto.getMobile());
        Generation updatedGeneration = generationRepository.save(g);
        return mapToDto(updatedGeneration);
    }

    public GenerationDto getGenerationById(int id) {
        Generation gen = generationRepository.findById(id).orElseThrow(()->new ResourceNotfoundException("Record not found"));
        return mapToDto(gen);
    }

    //copy dto to entity
    Generation mapToEntity(GenerationDto generationDto){
        Generation generation=modelMapper.map(generationDto,Generation.class);
        return generation;
    }

    //copy to dto
    GenerationDto mapToDto(Generation generation){
        GenerationDto generationDto=modelMapper.map(generation,GenerationDto.class);
        return generationDto;
    }


}
