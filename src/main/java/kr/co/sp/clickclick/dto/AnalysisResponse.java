package kr.co.sp.clickclick.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AnalysisResponse {
    @JsonProperty("total_clicks")
    private int totalClicks;

    @JsonProperty("link_metrics")
    private List<LinkMetric> linkMetrics;

    @JsonProperty("pie_chart_base64")
    private String pieChartBase64;
}
