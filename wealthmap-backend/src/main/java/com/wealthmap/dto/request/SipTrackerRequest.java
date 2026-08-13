package com.wealthmap.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SipTrackerRequest {
    private Long mutualFundAssetId;
    private String fundName;
    private BigDecimal plannedMonthlySip;
    private int sipDayOfMonth;
    private boolean active = true;
}
