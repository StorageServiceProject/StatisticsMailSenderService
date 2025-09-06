package com.brodep.statisticsservice.service;

import com.brodep.statisticsservice.dto.EventStat;
import com.brodep.statisticsservice.repository.MailSender;
import com.mailjet.client.ClientOptions;
import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.resource.Contact;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailJetMailSenderService implements MailSender {

    @Value(value = "${mail-jet.MJ_APIKEY_PUBLIC}")
    private String MJ_APIKEY_PUBLIC;

    @Value(value = "${mail-jet.MJ_APIKEY_PRIVATE}")
    private String MJ_APIKEY_PRIVATE;

    @Value(value = "${mail-jet.CONTACT_LIST}")
    private String contactList;

    private MailjetClient client;

    private final EventService eventService;


    @PostConstruct
    void init() {
        ClientOptions options = ClientOptions.builder()
                .apiKey(MJ_APIKEY_PUBLIC)
                .apiSecretKey(MJ_APIKEY_PRIVATE)
                .build();
        client = new MailjetClient(options);
        log.info("Connected to MailJetSMTPServer");
    }

    @Scheduled(cron = "@daily")
    @Async
    @Override
    public void sendComputedStatisticsToAllSubscribers() {
        List<EventStat> events = eventService.computeStatisticsForLastHours(Duration.ofHours(24));
        HashMap<String, Object> message = new HashMap<>();
        events.forEach((eventStat) -> {
            message.put(eventStat.eventType(), eventStat.affectedResourcesAmount());
        });
        var request = new MailjetRequest(Contact.resource)
                .setBody(message)
                .property(Contact.CONTACTSLIST, contactList);
        try {
            var response = client.post(request);
            log.info("Message successfully sent: {}", response);
        } catch (MailjetException e) {
            log.error("Could not send message");
            throw new RuntimeException("Could not send message");
        }
    }

}
