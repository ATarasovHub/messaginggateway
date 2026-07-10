package com.andriitarasov.messaginggateway.service;

import com.andriitarasov.messaginggateway.domain.Channel;
import com.andriitarasov.messaginggateway.domain.MessageStatus;
import com.andriitarasov.messaginggateway.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsService {
    private final MessageRepository repository;

    @Transactional(readOnly = true)
    public List<ChannelStatistic> get() {
        return repository.channelStatistics().stream()
                .map(row -> new ChannelStatistic((Channel) row[0], (MessageStatus) row[1], (Long) row[2]))
                .toList();
    }

    public record ChannelStatistic(Channel channel, MessageStatus status, long count) {
    }
}
