package com.brodep.statisticsservice.service;

import com.brodep.statisticsservice.entity.EventType;
import com.brodep.statisticsservice.repository.EventTypeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventTypeService {

    private final EventTypeRepository eventTypeRepository;

    @Transactional(readOnly = true)
    public EventType getEventTypeByTopic(String topic) {
        return eventTypeRepository.findByTopicName(topic)
                .orElseThrow(()-> {
                    log.error("Could not find topic {} in database. Event might be not saved", topic);
                    return new RuntimeException("Could not find topic %s in database. Event might be not saved".formatted(topic));
                });
    }

}
