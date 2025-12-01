package kr.co.sp.clickclick.controller;

import kr.co.sp.clickclick.dto.AnalysisResponse;
import kr.co.sp.clickclick.service.AnalysisService;
import kr.co.sp.clickclick.service.LinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AnalysisController {

    private final AnalysisService analysisService;
    private final LinkService linkService;

    @GetMapping("/analysis/dashboard")
    public String showAnalysisDashboard(Model model) {
        // Python API 호출
        AnalysisResponse analysisResponse = analysisService.getClickAnalysis();

        if(analysisResponse != null) {
            model.addAttribute("analysis",  analysisResponse);

            model.addAttribute("linkMap", linkService.getAllLinkMastersMap());

        } else {
            model.addAttribute("errorMessage", "분석 서버(Python)에 접속할 수 없습니다.");
        }
        return "analysis/dashboard";
    }

}
