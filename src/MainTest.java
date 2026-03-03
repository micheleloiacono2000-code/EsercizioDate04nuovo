import org.junit.Assert;
import org.junit.Test;

import java.time.DayOfWeek;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class MainTest {

    @Test
    public void giorno() {
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime giorno = OffsetDateTime.parse(data01);
        int day = giorno.getDayOfMonth();
        assertEquals(giorno.getDayOfMonth(),day);
    }

    @Test
    public void mese() {
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime mese = OffsetDateTime.parse(data01);
        int month = mese.getMonthValue();
        assertEquals(mese.getMonthValue(),month);
    }

    @Test
    public void anno() {
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime anno = OffsetDateTime.parse(data01);
        int year = anno.getYear();
        assertEquals(anno.getYear(),year);
    }

    @Test
    public void giornoSettimana() {
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime giornoSettimana = OffsetDateTime.parse(data01);
        DayOfWeek dayWeek = giornoSettimana.getDayOfWeek();
        assertEquals(giornoSettimana.getDayOfWeek(),dayWeek);
    }
}