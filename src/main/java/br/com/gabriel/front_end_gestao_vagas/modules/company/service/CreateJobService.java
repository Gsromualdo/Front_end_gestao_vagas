package br.com.gabriel.front_end_gestao_vagas.modules.company.service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.gabriel.front_end_gestao_vagas.modules.company.dto.CreateJobDTO;

@Service
public class CreateJobService {
    
    @Value("${host.api.gestao.vagas}")
    private String host;

    public String execute(CreateJobDTO jobs, String token){
        RestTemplate rt = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);
        

        HttpEntity<CreateJobDTO> request = new HttpEntity<>(jobs, headers);

        var url = host.concat("/company/job/");

        var result =rt.postForObject(url, request,String.class);
        
        System.out.println(result);
       return result;
    }
}
