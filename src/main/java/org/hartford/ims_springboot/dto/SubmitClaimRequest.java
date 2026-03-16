package org.hartford.ims_springboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmitClaimRequest {

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Claim date is required")
    private LocalDate claimDate;

    @NotNull(message = "Policy ID is required")
    private Long policyId;
}
