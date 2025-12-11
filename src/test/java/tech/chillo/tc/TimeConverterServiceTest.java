package tech.chillo.tc;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TimeConverterServiceTest {

    private final TimeConverterService service = new TimeConverterService();

    @Test
    void testConvertTimestampToLocalDateTime() {
        Map<String, String> params = Map.of("timestamp", "1735978482");
        Map<String, String> response = service.convert(params);
        assertEquals("1970-01-21T02:12:58.482", response.get("datetime"));
    }

    @Test
    void testConvertLocalDateTimeToTimestamp() {
        Map<String, String> params = Map.of("datetime", "1970-01-21T02:12:58.482");
        Map<String, String> response = service.convert(params);
        assertEquals("1735978482", response.get("timestamp"));
    }

}
