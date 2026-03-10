package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SpriteDTO {

    @JsonProperty("back_default")
    private String back_default;

    @JsonProperty("back_female")
    private String back_female;

    @JsonProperty("back_shiny")
    private String back_shiny;

    @JsonProperty("back_shiny_female")
    private String back_shiny_female;

    @JsonProperty("front_default")
    private String front_default;

    @JsonProperty("front_female")
    private String front_female;

    @JsonProperty("front_shiny")
    private String front_shiny;

    @JsonProperty("front_shiny_female")
    private String front_shiny_female;

    @JsonProperty("other")
    private String other;

    @JsonProperty("versions")
    private String versions;
}
