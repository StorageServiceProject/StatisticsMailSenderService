package com.brodep.statisticsservice.repository;

import com.brodep.statisticsservice.entity.EventType;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface EventTypeRepository extends CrudRepository<EventType, Long> {
    Optional<EventType> findByTopicName(String topicName);
}
