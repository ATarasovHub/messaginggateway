package com.andriitarasov.messaginggateway.api;

import com.andriitarasov.messaginggateway.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
public class StatisticsController {
    private final StatisticsService service;

    @GetMapping("/channels")
    public List<StatisticsService.ChannelStatistic> get() {
        return service.get();
    }
}
