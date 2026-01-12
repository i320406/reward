package com.zee5.reward.service;

import com.zee5.reward.model.Event;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "jobs";
    public void addOrder(String jobId, Event orderEvent) {

        String payload = new ObjectMapper().writeValueAsString(orderEvent);

        kafkaTemplate.send(TOPIC, jobId, payload)
                .whenComplete((result, ex) -> {
                    if(ex != null) {
                        log.error("Failed to publish jobId={}", jobId, ex);
                    } else {
                        log.info(
                                "Published jobId={} to partition={} offset={}",
                                jobId,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    }

                });
    }
}
