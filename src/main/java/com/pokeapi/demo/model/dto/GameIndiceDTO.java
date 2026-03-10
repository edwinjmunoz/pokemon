package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GameIndiceDTO {

    @JsonProperty("game_index")
    private Long gameIndex;

    @JsonProperty("version")
    private ItemDTO version;

}
