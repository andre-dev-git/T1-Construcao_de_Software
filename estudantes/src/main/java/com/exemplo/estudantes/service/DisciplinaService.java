package com.exemplo.estudantes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class DisciplinaService {

    @Autowired
    public RestTemplate restTemplate;

    @Value("${disciplinas.service.url:http://localhost:8080}")
    private String disciplinasServiceUrl;

    private String getDisciplinasServiceUrl() {
        return disciplinasServiceUrl + "/api/disciplinas";
    }

    // Verificar se disciplina existe por código e horário
    public boolean disciplinaExiste(String codigoDisciplina, String horario) {
        try {
            String url = getDisciplinasServiceUrl() + "/codigo/" + codigoDisciplina + "/horario/" + horario;
            ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                null, 
                new ParameterizedTypeReference<Map<String, Object>>() {}
            );
            return response.getStatusCode() == HttpStatus.OK;
        } catch (Exception e) {
            // Se não conseguir conectar com o serviço de disciplinas, retorna false
            return false;
        }
    }

    // Buscar disciplina por código e horário
    public Map<String, Object> buscarDisciplina(String codigoDisciplina, String horario) {
        try {
            String url = getDisciplinasServiceUrl() + "/codigo/" + codigoDisciplina + "/horario/" + horario;
            ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                null, 
                new ParameterizedTypeReference<Map<String, Object>>() {}
            );
            if (response.getStatusCode() == HttpStatus.OK) {
                return response.getBody();
            }
        } catch (Exception e) {
            // Log do erro se necessário
        }
        return null;
    }

    // Buscar todas as disciplinas por código
    public List<Map<String, Object>> buscarDisciplinasPorCodigo(String codigoDisciplina) {
        try {
            String url = getDisciplinasServiceUrl() + "/codigo/" + codigoDisciplina;
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                null, 
                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
            );
            if (response.getStatusCode() == HttpStatus.OK) {
                return response.getBody();
            }
        } catch (Exception e) {
            // Log do erro se necessário
        }
        return null;
    }
}
