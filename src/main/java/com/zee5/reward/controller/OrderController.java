package com.zee5.reward.controller;

import com.zee5.reward.model.Event;
import com.zee5.reward.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/orders/{jobId}")
    public ResponseEntity<String> orderRequest(@PathVariable("jobId") String jobId, @RequestBody Event orderEvent) {

        orderService.addOrder(jobId, orderEvent);
        return ResponseEntity
                .accepted()
                .body("Job Submitted");
    }


}
