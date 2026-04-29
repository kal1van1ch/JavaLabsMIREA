package Lab11;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.util.Date;
import java.util.Calendar;


public class TimeForFour {
    private int year = 1425;
    private int month = 11;
    private int day = 13;
    private int hour = 16;
    private int minute = 20;

    public TimeForFour(int year){
        this.year = year;
    }

    public TimeForFour(int year, int month){
        this.year = year;
        this.month = month;
    }
    public TimeForFour(int year, int month, int day){
        this.year = year;
        this.month = month;
        this.day = day;
    }
    public TimeForFour(int year, int month, int day, int hour){
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
    }
    public TimeForFour(int year, int month, int day, int hour, int minute){
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.minute = minute;
    }

    public String date(){
        Date fullDate = new Date(year - 1900, month, day, hour, minute);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        String answer = sdf.format(fullDate);
        return answer + '\n';
    }

    public String calendar(){
        Calendar fullDate = Calendar.getInstance();
        fullDate.set(year, month, day, hour, minute);
        return String.format("%tc%n", fullDate);
    }

}
