package com.new1c.controller;


import com.new1c.entity.Generation;
import com.new1c.payload.GenerationDto;
import com.new1c.service.GenerationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/generation")
public class GenerationController {

    private GenerationService generationService;


    public GenerationController(GenerationService generationService) {
        this.generationService = generationService;
    }

    @GetMapping
    public ResponseEntity<List<GenerationDto>>getAllGeneration(){
        List<GenerationDto> dtos = generationService.getAllGenerations();
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?>createGenerations(@Valid @RequestBody GenerationDto generationDto, BindingResult result){
        if(result.hasErrors()){
            return new ResponseEntity<>(result.getFieldError().getDefaultMessage(),HttpStatus.CREATED);
        }
        GenerationDto savedGeneration = generationService.createGeneration(generationDto);
        return new ResponseEntity<>(savedGeneration, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<String>deleteGeneration(@RequestParam int id){
        generationService.deleteGeneration(id);
        return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenerationDto>updateGeneration(@RequestBody GenerationDto generationDto,@PathVariable int id){
        GenerationDto updatedGeneration = generationService.updateGeneration(generationDto, id);
        return new ResponseEntity<>(updatedGeneration,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenerationDto>getGenerationById(@PathVariable int id){
        GenerationDto generationById = generationService.getGenerationById(id);
        return new ResponseEntity<>(generationById,HttpStatus.OK);
    }

}
