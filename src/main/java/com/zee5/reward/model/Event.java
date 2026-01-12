package com.zee5.reward.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Event {
    private String jobId;
    private String jobType;
    private String status;
    private int attempts;
    private int maxAttempts;
    private Map<String, Object> payload;
}
