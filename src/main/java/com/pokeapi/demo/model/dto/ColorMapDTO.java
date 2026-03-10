package com.pokeapi.demo.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ColorMapDTO {

    @JsonProperty("generation")
    private Map<String, String> generation;
}
