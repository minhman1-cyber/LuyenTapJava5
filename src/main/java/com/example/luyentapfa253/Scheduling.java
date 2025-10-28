package com.example.luyentapfa253;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class Scheduling {
    private final Instant startTime = Instant.now();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    @Scheduled(fixedRate = 5000)
    private void getCurrentTime(){
        Instant now = Instant.now();

        LocalTime localTime = LocalTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        System.out.println("Gio hien tai" + localTime.format(formatter));

        Duration upTime = Duration.between(startTime, now);
        long hours = upTime.toHours();
        long minutes = upTime.toMinutesPart();
        long seconds = upTime.toSecondsPart();

        System.out.printf("Ung dung chay duoc %02d, %02d, %02d", hours, minutes, seconds);
    }

}
