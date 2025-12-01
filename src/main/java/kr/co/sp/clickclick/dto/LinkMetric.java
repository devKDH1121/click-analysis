package kr.co.sp.clickclick.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LinkMetric {

    private int linkId;
    private int clicks;

    @JsonProperty("percentages")
    private double percentages;

}
