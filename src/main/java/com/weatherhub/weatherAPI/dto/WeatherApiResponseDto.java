package com.weatherhub.weatherAPI.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherApiResponseDto {
    private String resolvedAddress;
    private String timezone;
    private String description;
    @JsonProperty("days")
    private List<Day> daysList;

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Day{
        private LocalDate datetime;
        private Double tempmax;
        private Double tempmin;
        private String description;
        private LocalTime sunrise;
        private LocalTime sunset;
        private String conditions;
        private String icon;
        @JsonProperty("hours")
        private List<Hour> hoursList;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Hour{
        private LocalTime datetime;
        private Double temp;
        private String conditions;
        private String icon;
    }
}
