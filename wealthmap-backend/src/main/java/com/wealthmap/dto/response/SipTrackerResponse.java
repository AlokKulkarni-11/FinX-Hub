package com.wealthmap.dto.response;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SipTrackerResponse {
    private Long id;
    private Long mutualFundAssetId;
    private String fundName;
    private BigDecimal plannedMonthlySip;
    private int sipDayOfMonth;
    private boolean active;
}
