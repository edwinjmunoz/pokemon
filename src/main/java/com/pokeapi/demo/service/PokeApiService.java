package com.pokeapi.demo.service;

import com.pokeapi.demo.model.dto.DetailDTO;
import com.pokeapi.demo.model.dto.ItemDTO;

import java.util.List;

public interface PokeApiService {

    List<ItemDTO> getAll();
    DetailDTO getById(int id);

    DetailDTO getByName(String name);

}
