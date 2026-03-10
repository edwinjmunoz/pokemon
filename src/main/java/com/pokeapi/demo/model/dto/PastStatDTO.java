package com.pokeapi.demo.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PastStatDTO {

    @JsonProperty("generation")
    private ItemDTO generation;

    @JsonProperty("stats")
    private List<StatDTO> stats;
}
