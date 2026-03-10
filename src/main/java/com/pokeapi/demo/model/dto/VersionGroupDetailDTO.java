package com.pokeapi.demo.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VersionGroupDetailDTO {

    @JsonProperty("level_learned_at")
    private Long levelLearnedAt;

    @JsonProperty("move_learn_method")
    private ItemDTO moveLearnMethod;

    @JsonProperty("order")
    private String order;

    @JsonProperty("version_group")
    private ItemDTO versionGroup;

}
