package org.hartford.ims_springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyDTO {
    private Long id;
    private String policyNumber;
    private String type;
    private BigDecimal premiumAmount;
    private BigDecimal coverageAmount;
    private Long customerId;
}
