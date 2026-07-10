package com.andriitarasov.messaginggateway.repository;

import com.andriitarasov.messaginggateway.domain.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {
    @Query("select m.channel, m.status, count(m) from Message m group by m.channel, m.status")
    List<Object[]> channelStatistics();
}
