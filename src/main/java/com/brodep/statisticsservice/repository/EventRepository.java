package com.brodep.statisticsservice.repository;

import com.brodep.statisticsservice.dto.EventStat;
import com.brodep.statisticsservice.entity.Event;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EventRepository extends CrudRepository<Event, Long> {

    @Transactional(readOnly = true)
    @Query(value =
            "SELECT et.topic_name event_type, sum(ev.affected_recourses_amount) affected_recourses_amount " +
            "FROM events ev " +
            "LEFT JOIN event_types et ON et.id = ev.event_type_id " +
            "WHERE created_at >= :earliest " +
            "GROUP BY et.topic_name",
            nativeQuery = true)
    List<EventStat> computeStatistics(@Param("earliest") long earliest);

}
