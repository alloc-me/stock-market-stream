package ru.korobkov.server.services;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;
import ru.korobkov.server.infrastructure.OutboxRepository;
import ru.korobkov.server.models.OutboxMessage;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OutboxService {
    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafka;
    private final ObjectMapper objectMapper;

    @Transactional
    @Scheduled(fixedDelayString = "${outbox.relay.delay-ms:2000}")
    public void send() {
        List<OutboxMessage> messages = outboxRepository.findByPublishedFalse();

        for(OutboxMessage message : messages) {
            kafka.send(message.getTopic(), message.getPayload());
            message.setPublished(true);
        }
    }

    @Transactional
    public void save(String topic, Object payload) {
        String json = objectMapper.writeValueAsString(payload);
        OutboxMessage message = new OutboxMessage(topic, json, false);
        outboxRepository.save(message);
    }


}
