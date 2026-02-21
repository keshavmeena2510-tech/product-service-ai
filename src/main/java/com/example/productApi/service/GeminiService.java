package com.example.productApi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


// @Value("${gemini.api.key}")
@Service
public class GeminiService {

  @Value("${gemini.api.key}")
    private String apiKey;

  private final RestTemplate restTemplate=new RestTemplate();

  public String generateContent(String prompt)
  {
      String url = "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=" + apiKey;
      Map<String,Object> textParts=new HashMap<>();
      textParts.put("text",prompt);

      Map<String,Object> parts=new HashMap<>();
      parts.put("parts", List.of(textParts));

      Map<String,Object> requestBody=new HashMap<>();
      requestBody.put("contents",List.of(parts));

      HttpHeaders headers=new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      HttpEntity<Map<String,Object>> entity=new HttpEntity<>(requestBody,headers);
      ResponseEntity<Map> response=restTemplate.exchange(
            url,
            HttpMethod.POST,
            entity,
            Map.class
        );

      Map body=response.getBody();
      List candidates=(List) body.get("candidates");
      Map firstCandidate=(Map) candidates.get(0);
      Map content=(Map) firstCandidate.get("content");
      List partsList=(List) content.get("parts");
      Map textResponse=(Map) partsList.get(0);

      return textResponse.get("text").toString();
  }
}
