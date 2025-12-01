package kr.co.sp.clickclick.service;

import kr.co.sp.clickclick.dto.AnalysisResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AnalysisService {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${python.api.url}")
    private String pythonApiUrl;

    public AnalysisResponse getClickAnalysis() {
        String apiUrl = pythonApiUrl + "/api/analysis/clicks";

        try {
            AnalysisResponse response = restTemplate.getForObject(apiUrl, AnalysisResponse.class);
            return response;
        } catch (Exception e) {
            System.out.println("Error calling Python API : " + e.getMessage());
            return null;
        }

    }
}
