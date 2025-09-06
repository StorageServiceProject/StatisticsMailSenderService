package com.brodep.statisticsservice.repository;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;

public interface MailSender {

    @Scheduled(cron = "@daily")
    @Async
    void sendComputedStatisticsToAllSubscribers();

}
