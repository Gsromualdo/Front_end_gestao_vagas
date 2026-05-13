package br.com.gabriel.front_end_gestao_vagas.modules.candidate.service;

import java.util.Map;
import java.util.HashMap;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.gabriel.front_end_gestao_vagas.modules.candidate.dto.Token;
import lombok.var;

import org.springframework.beans.factory.annotation.Value;
@Service
public class CandidateService {

    @Value("${host.api.gestao.vagas}")
    private String host;

    public Token login(String username, String password) {
        RestTemplate rt = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);


        Map<String, String> data = new HashMap<>();
        data.put("username", username);
        data.put("password", password);
        

        HttpEntity<Map<String, String>> request = new HttpEntity<>(data, headers);
        
        var url = host.concat("/candidate/auth");

        
        var result =rt.postForObject(url, request, Token.class);
          

        System.out.println(result);
       return result;
    
    }
}