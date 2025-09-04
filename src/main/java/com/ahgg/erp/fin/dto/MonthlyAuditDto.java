package com.ahgg.erp.fin.dto;

import com.ahgg.erp.fin.model.AuditSchedule;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.YearMonth;
import java.util.List;

@Data
@AllArgsConstructor
public class MonthlyAuditDto {
    private YearMonth month;
    private List<AuditSchedule> audits;
}
