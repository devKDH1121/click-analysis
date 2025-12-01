package kr.co.sp.clickclick.service;

import kr.co.sp.clickclick.entity.ClickLog;
import kr.co.sp.clickclick.entity.LinkMaster;
import kr.co.sp.clickclick.repository.ClickLogRepository;
import kr.co.sp.clickclick.repository.LinkMasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LinkService {
    private final LinkMasterRepository linkMasterRepository;
    private final ClickLogRepository clickLogRepository;

    public String logClickAndGetUrl(ClickLog log) {
        clickLogRepository.save(log);

        Optional<LinkMaster> master = linkMasterRepository.findById(log.getLinkId());

        return master
                .map(LinkMaster::getOriginalUrl)
                .orElse(null);
    }
    public Map<Long, LinkMaster> getAllLinkMastersMap() {
        // 모든 LinkMaster 데이터를 가져와 Map<linkId, LinkMaster 객체> 형태로 변환
        return linkMasterRepository.findAll().stream()
                .collect(Collectors.toMap(LinkMaster::getLinkId, Function.identity()));

    }

}
