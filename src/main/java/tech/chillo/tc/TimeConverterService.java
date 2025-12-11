package tech.chillo.tc;

import org.springframework.stereotype.Service;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Service
public class TimeConverterService {
    private final static ZoneId DEFAULT_ZONE = ZoneId.systemDefault();
    private final static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

    public Map<String, String> convert(Map<String, String> params) {
        if (params.containsKey("timestamp")) {
            long timestamp = Long.parseLong(params.get("timestamp"));
            LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), DEFAULT_ZONE);
            return Map.of("datetime", localDateTime.format(FORMATTER));
        } else if (params.containsKey("datetime")) {
            LocalDateTime datetime = LocalDateTime.parse(params.get("datetime"), FORMATTER);
            long epochMilli = datetime.atZone(DEFAULT_ZONE).toInstant().toEpochMilli();
            return Map.of("timestamp", String.valueOf(epochMilli));
        } else {
            throw new RuntimeException("L'opération ne peut être traitée");
        }
    }
}
