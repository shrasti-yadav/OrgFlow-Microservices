package com.orgflow.aiservice.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchResponse {
    private String bestEmployeeName;
    private Long employeeId;
    private String matchPercentage;
    private String reasoning;
}
