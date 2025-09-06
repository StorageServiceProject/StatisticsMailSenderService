package com.brodep.statisticsservice.service;

import com.brodep.statisticsservice.dto.EventStat;
import com.brodep.statisticsservice.dto.MinioEvent;
import com.brodep.statisticsservice.entity.Event;
import com.brodep.statisticsservice.entity.EventType;
import com.brodep.statisticsservice.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {


    private final EventRepository eventRepository;

    @Transactional
    public void save(MinioEvent minioEvent, EventType eventType, long created_at) {
        var event = Event.builder()
                .affectedRecoursesAmount(minioEvent.resourcesAmount())
                .eventType(eventType)
                .createdAt(created_at)
                .build();
        eventRepository.save(event);
    }

    public List<EventStat> computeStatisticsForLastHours(Duration timeInterval) {
        long earliest = System.currentTimeMillis() - timeInterval.toMillis();
        var result = eventRepository.computeStatistics(earliest);
        log.info("Statistics computed:");
        result.forEach((eventStat -> log.info("{}", eventStat)));
        return result;
    }
}
