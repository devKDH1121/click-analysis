package kr.co.sp.clickclick.controller;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.sp.clickclick.entity.ClickLog;
import kr.co.sp.clickclick.service.LinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ClickController {
    private final LinkService linkService;

    @GetMapping("/track/{linkId}")
    public String trackClick(@PathVariable Long linkId, HttpServletRequest request) {
        // 요청 정보 추출 (IP & user_agent)
        String ipAddress = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");

        // ClickLog 객체 생성
        ClickLog log = new ClickLog();
        log.setLinkId(linkId);
        log.setIpAddress(ipAddress);
        log.setUserAgent(userAgent);

        // 로그 기록 및 원본 URL 조회
        String originalUrl = linkService.logClickAndGetUrl(log);

        if(originalUrl == null) {
            return "redirect:/error/404";
        } else {
            return "redirect:" + originalUrl;
        }
    }
}
