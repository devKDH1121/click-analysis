package kr.co.sp.clickclick.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "LINK_MASTER")
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LinkMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long linkId;

    @Column(name = "original_url", nullable = false, length = 255)
    private String originalUrl;

    @Column(length = 100)
    private String description;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public String getDescription() {
        return description;
    }


}
