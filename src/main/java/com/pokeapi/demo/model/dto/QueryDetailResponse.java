package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryDetailResponse {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("abilities")
    private List<AbilityDTO> abilities;

    @JsonProperty("base_experience")
    private BigDecimal baseExperience;

    @JsonProperty("crie")
    private CrieDTO crie;

    @JsonProperty("forms")
    private List<ItemDTO> forms;

    @JsonProperty("game_indices")
    private List<GameIndiceDTO> gameIndices;

    @JsonProperty("height")
    private Long height;

    @JsonProperty("held_items")
    private List<Object> heldItems;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("location_area_encounters")
    private String locationAreaEncounters;

    @JsonProperty("moves")
    private List<MoveDTO> moves;

    @JsonProperty("name")
    private String name;

    @JsonProperty("order")
    private Long order;

    @JsonProperty("past_abilities")
    private List<PastAbilityDTO> pastAbilities;

    @JsonProperty("past_stats")
    private List<PastStatDTO> pastStats;

    @JsonProperty("past_types")
    private List<String> pastTypes;

    @JsonProperty("species")
    private ItemDTO species;

    @JsonProperty("stats")
    private List<StatDTO> stats;

    @JsonProperty("types")
    private List<TypeDTO> types;

    @JsonProperty("weight")
    private BigDecimal weight;

}
