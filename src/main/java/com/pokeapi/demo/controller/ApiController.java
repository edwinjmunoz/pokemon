package com.pokeapi.demo.controller;


import com.pokeapi.demo.model.dto.DetailDTO;
import com.pokeapi.demo.model.dto.ItemDTO;
import com.pokeapi.demo.service.PokeApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/pokemon")
@RequiredArgsConstructor
public class ApiController {

    private final PokeApiService pokeApiService;

    @GetMapping(value = "/all",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ItemDTO>> getAll() throws Exception{
        try {
            List<ItemDTO> result = pokeApiService.getAll();

            return ResponseEntity.ok(result);
        }catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            throw new Exception(ex.getMessage(),ex);
        }
    }

    @GetMapping(value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DetailDTO> getById(@PathVariable int id) throws Exception{
        try {
            DetailDTO result = pokeApiService.getById(id);

            return ResponseEntity.ok(result);
        }catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            throw new Exception(ex.getMessage(),ex);
        }
    }

    @GetMapping(value = "/name/{name}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DetailDTO> getByName(@PathVariable String name) throws Exception{
        try {
            DetailDTO result = pokeApiService.getByName(name);

            return ResponseEntity.ok(result);
        }catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            throw new Exception(ex.getMessage(),ex);
        }
    }

}
