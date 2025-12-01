package kr.co.sp.clickclick.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "CLICK_LOG", indexes = {
        @Index(name = "idx_link_time", columnList = "link_id, click_time") // 분석 속도 향상을 위한 인덱스 추가
})
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClickLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @Column(name = "link_id", nullable = false)
    private Long linkId;

    @Column(name = "click_time", nullable = false)
    private LocalDateTime clickTime = LocalDateTime.now();

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", length = 2050)
    private String userAgent;
}
