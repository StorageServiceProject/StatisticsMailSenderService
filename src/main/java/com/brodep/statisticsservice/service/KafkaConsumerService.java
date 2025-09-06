package com.brodep.statisticsservice.service;

import com.brodep.statisticsservice.dto.MinioEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private final EventService eventService;
    private final EventTypeService eventTypeService;

    @KafkaListener(
            topics = {
                    "events-resource-info-requested",
                    "events-directory-resources-info-requested",
                    "events-resource-uploaded",
                    "events-resource-deleted",
                    "events-resource-downloaded"
            },
            groupId =
                    "minioEventsListeners")
    public void listenMinioEventsSaveToDB(ConsumerRecord<String, MinioEvent> record) {
        log.info("Event={} received from topic {}, key={}", record.value(), record.topic(), record.key());
        eventService.save(
                record.value(),
                eventTypeService.getEventTypeByTopic(record.topic()),
                record.timestamp()
        );
    }

}
