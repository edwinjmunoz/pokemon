package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AbilityDTO {

    @JsonProperty("ability")
    private ItemDTO ability;

    @JsonProperty("is_hidden")
    private Boolean isHidden;

    @JsonProperty("slot")
    private Long slot;
}
