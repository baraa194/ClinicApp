package com.netpoint.session2.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillAnalyticsSummary {
    public Long totalBills;
    public Long totalUnpaidBills;
    public Long totalPaidBills;
    public BigDecimal totalRevenue;


}
