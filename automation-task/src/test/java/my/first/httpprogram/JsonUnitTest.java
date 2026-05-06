package my.first.httpprogram;

import com.fasterxml.jackson.databind.ObjectMapper;
import my.first.httpprogram.dto.ValCurs;
import my.first.httpprogram.dto.Valute;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonUnitTest {

    @Test
    void testJsonSerialization() throws Exception {

        Valute valute = new Valute();
        valute.setID(1);
        valute.setNumCode("978");
        valute.setCharCode("EUR");
        valute.setNominal(1);
        valute.setName("Euro");
        valute.setValue(19.4390);

        ValCurs valCurs = new ValCurs();
        valCurs.setDate("19.09.2024");
        valCurs.setName("Official exchange rate");
        valCurs.setValute(List.of(valute));

        ObjectMapper mapper = new ObjectMapper();

        String json = mapper.writeValueAsString(valCurs);

        assertNotNull(json);
        assertTrue(json.contains("EUR"));
        assertTrue(json.contains("Euro"));
    }

    @Test
    void testJsonDeserialization() throws Exception {

        String json = "{\"date\":\"19.09.2024\",\"name\":\"Official exchange rate\"}";

        ObjectMapper mapper = new ObjectMapper();

        assertDoesNotThrow(() -> mapper.readTree(json));
    }
}
