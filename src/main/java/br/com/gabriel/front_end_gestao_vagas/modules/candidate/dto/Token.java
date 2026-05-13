package br.com.gabriel.front_end_gestao_vagas.modules.candidate.dto;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class Token {

    @JsonProperty("access_token")
    private String access_token;
    @JsonProperty("roles")
    private List<String> roles;
    @JsonProperty("expires_in")
    private Long expires_in;

}
