package com.brodep.statisticsservice.dto;

public record EventStat(
        String eventType,
        Long affectedResourcesAmount
) {
}
