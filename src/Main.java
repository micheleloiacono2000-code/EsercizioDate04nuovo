import java.time.DayOfWeek;
import java.time.OffsetDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(giorno());
        System.out.println(mese());
        System.out.println(anno());
        System.out.println(giornoSettimana());

    }
    public static int giorno(){
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime giorno = OffsetDateTime.parse(data01);
        int day = giorno.getDayOfMonth();
        return day;
    }
    public static int mese(){
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime mese = OffsetDateTime.parse(data01);
        int month = mese.getMonthValue();
        return month;
    }
    public static int anno(){
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime anno = OffsetDateTime.parse(data01);
        int year = anno.getYear();
        return year;

    }
    public static DayOfWeek giornoSettimana(){
        String data01 = "2023-03-01T13:00:00Z";
        OffsetDateTime giornoSettimana = OffsetDateTime.parse(data01);
        DayOfWeek dayWeek = giornoSettimana.getDayOfWeek();
        return dayWeek;
    }
}