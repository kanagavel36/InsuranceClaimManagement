package com.insuranceclaimmanagement.main.dao;

import java.math.BigDecimal;

public interface IPolicySummaryProjection {
    Integer getPolicyId();
    String getPolicyName();
    BigDecimal getCoverageAmount();
}
