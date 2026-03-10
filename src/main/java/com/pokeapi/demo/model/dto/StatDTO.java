package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StatDTO {

    @JsonProperty("base_stat")
    private BigDecimal baseStat;

    @JsonProperty("effort")
    private BigDecimal effort;

    @JsonProperty("stat")
    private ItemDTO stat;
}
