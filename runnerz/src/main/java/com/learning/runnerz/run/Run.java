package com.learning.runnerz.run;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import java.time.LocalDateTime;


public record Run(
                  @Id
                  Integer id,
                  @NotEmpty
                  String title,
                  LocalDateTime startTime,
                  LocalDateTime endTime,
                  @Positive
                  Integer kiloMeters,
                  Location location,
                  @Version
                  Integer version) {
//    public Run {
//        if(!startTime.isBefore(endTime)) {
//            throw new IllegalArgumentException("End time should be greater than Start time");
//        }
//    }
}
