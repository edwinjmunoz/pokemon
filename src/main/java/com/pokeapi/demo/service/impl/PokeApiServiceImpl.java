package com.pokeapi.demo.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pokeapi.demo.model.dto.*;
import com.pokeapi.demo.service.PokeApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PokeApiServiceImpl implements PokeApiService {

    private String  apiUrl= "https://pokeapi.co/api/v2/pokemon/?offset=0&limit=400";

    private String  apiUrlDetail= "https://pokeapi.co/api/v2/pokemon/";

    private final ObjectMapper objectMapper;
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<ItemDTO> getAll() {
        List<ItemDTO> result = new ArrayList<>();
        try{
            ResponseEntity<QueryResponseDTO> response;
            QueryResponseDTO body;
            boolean hasData =true;

            while(hasData) {
                response = restTemplate.getForEntity(apiUrl, QueryResponseDTO.class);
                if(response.getStatusCode().is2xxSuccessful()){
                    body = response.getBody();
                    if(body != null && body.getResults() != null) {
                        result.addAll(body.getResults());
                        apiUrl = body.getNext();

                    }
                    hasData = (body!=null && body.getNext()!=null);
                } else {
                    hasData = false;
                }
                Thread.sleep(2000);
           }
            log.info("getAll result: {}", result);

        }catch(Exception ex){
            log.error(ex.getMessage(),ex);
        }
        return result;
    }

    @Override
    public DetailDTO getById(int id) {
        DetailDTO result =null;
        try{
            ResponseEntity<QueryDetailResponse> response;
            response = restTemplate.getForEntity(apiUrlDetail+id, QueryDetailResponse.class);

            if(response.getStatusCode().is2xxSuccessful()){
                QueryDetailResponse data = response.getBody();
                result = new DetailDTO();
                result.setName(data.getName());
                List<String> types = new ArrayList<>();
                for(TypeDTO type : data.getTypes()){
                    if(type.getType()!=null ) {
                        types.add(type.getType().getName());
                    }
                }
                result.setTypes(types);
                result.setWeight(data.getWeight());
                result.setHeight(data.getHeight());
                List<String> abilities = new ArrayList<>();
                for(AbilityDTO abilityDTO : data.getAbilities()){
                    if(abilityDTO.getAbility()!=null ) {
                        abilities.add(abilityDTO.getAbility().getName());
                    }
                }
                result.setAbilities(abilities);
            }
        }catch(Exception ex){
            log.error(ex.getMessage(),ex);
        }
        return result;
    }

    @Override
    public DetailDTO getByName(String name) {
        DetailDTO result =null;
        try{
            ResponseEntity<QueryDetailResponse> response;
            response = restTemplate.getForEntity(apiUrlDetail+name, QueryDetailResponse.class);

            if(response.getStatusCode().is2xxSuccessful()){
                QueryDetailResponse data = response.getBody();
                result = new DetailDTO();
                result.setName(data.getName());
                List<String> types = new ArrayList<>();
                for(TypeDTO type : data.getTypes()){
                    if(type.getType()!=null ) {
                        types.add(type.getType().getName());
                    }
                }
                result.setTypes(types);
                result.setWeight(data.getWeight());
                result.setHeight(data.getHeight());
                List<String> abilities = new ArrayList<>();
                for(AbilityDTO abilityDTO : data.getAbilities()){
                    if(abilityDTO.getAbility()!=null ) {
                        abilities.add(abilityDTO.getAbility().getName());
                    }
                }
                result.setAbilities(abilities);
            }
        }catch(Exception ex){
            log.error(ex.getMessage(),ex);
        }
        return result;
    }

}
