package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.beans.BeanInfo;
import java.math.BigDecimal;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DetailDTO {

    @JsonProperty("name")
    private String name;

    @JsonProperty("types")
    private List<String> types;

    @JsonProperty("weight")
    private BigDecimal weight;

    @JsonProperty("height")
    private Long height;

    @JsonProperty("abilities")
    private List<String> abilities;



}
