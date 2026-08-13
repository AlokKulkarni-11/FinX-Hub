package com.wealthmap.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "sip_trackers")
@Data
@NoArgsConstructor
public class SipTracker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long mutualFundAssetId;

    @Column(nullable = false)
    private String fundName;

    @Column(nullable = false)
    private BigDecimal plannedMonthlySip;

    private int sipDayOfMonth = 10;

    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
