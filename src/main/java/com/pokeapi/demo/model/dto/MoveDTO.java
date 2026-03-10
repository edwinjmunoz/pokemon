package com.pokeapi.demo.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MoveDTO {

    @JsonProperty("move")
    private ItemDTO move;

    @JsonProperty("version_group_details")
    private List<VersionGroupDetailDTO> versionGroupDetails;
}
